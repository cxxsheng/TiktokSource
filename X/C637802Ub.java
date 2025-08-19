package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C637802Ub implements InterfaceC638302Ug {
    public final String LIZ;
    public final HashMap<String, File> LIZIZ = new HashMap<>();

    public C637802Ub(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC638302Ug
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
            } catch (IOException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to resolve canonical path for ");
                sb.append(file2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unable to find configured root for ");
        sb2.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC638302Ug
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
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Uri.encode(entry.getKey()));
                sb.append('/');
                sb.append(Uri.encode(strSubstring, "/"));
                return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(this.LIZ).encodedPath(StringBuilderCache.release(sb)).build();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to find configured root that contains ");
            sb2.append(canonicalPath);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        } catch (IOException unused) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Failed to resolve canonical path for ");
            sb3.append(file);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
    }
}
