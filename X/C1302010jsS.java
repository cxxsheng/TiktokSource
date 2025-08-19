package X;

import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302010jsS {
    public static final boolean LIZ(Uri uri) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (UriUtil.isLocalResourceUri(uri)) {
            if (!uri.isAbsolute() || !StringUtilKt.isNotNullOrEmpty(uri.getPath())) {
                return false;
            }
            try {
                String path = uri.getPath();
                if (path != null) {
                    String strSubstring = path.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer.parseInt(strSubstring);
                    return true;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.res2.res32", "isval1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }
}
