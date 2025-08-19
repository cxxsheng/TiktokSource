package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C637902Uc implements InterfaceC640202Uz {
    public final String LIZ;
    public final HashMap<String, File> LIZIZ = new HashMap<>();

    public C637902Uc(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC640202Uz
    public final File LIZ(Uri uri) throws IOException {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        File file = this.LIZIZ.get(strDecode);
        if (file != null) {
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.dyg1", "gfifouri", "java/io/IOException", ProfileManager.VERSION);
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }
        throw new IllegalArgumentException("Unable to find configured root for " + uri);
    }

    @Override // X.InterfaceC640202Uz
    public final Uri LIZIZ(File file) throws IOException {
        String strSubstring;
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry<String, File> entry = null;
            for (Map.Entry<String, File> entry2 : this.LIZIZ.entrySet()) {
                String path = entry2.getValue().getPath();
                if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry != null) {
                String path2 = entry.getValue().getPath();
                if (path2.endsWith("/")) {
                    strSubstring = canonicalPath.substring(path2.length());
                } else {
                    strSubstring = canonicalPath.substring(path2.length() + 1);
                }
                return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(this.LIZ).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(strSubstring, "/")).build();
            }
            throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.dyg1", "gurifofi", "java/io/IOException", ProfileManager.VERSION);
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }
}
