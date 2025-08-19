package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0AyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284250AyK {
    public final int LIZ;
    public final int LIZIZ;

    public static int LIZ(String str) throws NumberFormatException {
        int iIndexOf$default;
        if (str == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, Constants.COLON_SEPARATOR, 0, false, 6, (Object) null)) < 0) {
            return -1;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i = Integer.parseInt(strSubstring);
        String strSubstring2 = str.substring(iIndexOf$default + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return (i * 100) + Integer.parseInt(strSubstring2);
    }

    public C284250AyK(String str, String str2) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        try {
            this.LIZ = LIZ(str);
            this.LIZIZ = LIZ(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.pre1.dpp2", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
