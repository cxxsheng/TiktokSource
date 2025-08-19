package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.0nut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457280nut implements InterfaceC1457310nuw {
    public String LIZ = "";

    @Override // X.InterfaceC1457310nuw
    public final WebResourceResponse LIZ(Uri uri) throws IOException {
        String canonicalPath;
        if (!TextUtils.equals(uri.getScheme(), "liveresource") || !TextUtils.equals(uri.getHost(), "file") || TextUtils.isEmpty(this.LIZ)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        File file = new File(queryParameter);
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.off.fil32", "int", "java/io/IOException", ProfileManager.VERSION);
            canonicalPath = null;
        }
        if (TextUtils.isEmpty(canonicalPath) || !canonicalPath.startsWith(this.LIZ) || !file.exists()) {
            return null;
        }
        try {
            return new WebResourceResponse("", "", new FileInputStream(file));
        } catch (FileNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.off.fil32", "int", "java/io/FileNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }
}
