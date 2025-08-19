package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.qrcode.data.AvatarInfo;
import com.ss.android.ugc.aweme.qrcode.data.MyQRCodeInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LXU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXU {
    public static String LIZ = "";

    public static C0LXS LIZJ() {
        C0LXS c0lxs = new C0LXS();
        MyQRCodeInfo myQRCodeInfoLIZIZ = LIZIZ();
        if (myQRCodeInfoLIZIZ != null) {
            c0lxs.LIZ = myQRCodeInfoLIZIZ.getAigcCode();
            c0lxs.LIZJ = myQRCodeInfoLIZIZ.getOriginCodeUrl();
        }
        c0lxs.LIZLLL = LIZ();
        return c0lxs;
    }

    public static Keva LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("qr_code_user_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static String LJ() {
        String string = LIZLLL().getString("select_qr_template", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static AvatarInfo LIZ() {
        Object objCreateFailure;
        String string = LIZLLL().getString("avatar_info", "");
        Object obj = null;
        if (string == null || !(!StringsKt__StringsKt.isBlank(string))) {
            return null;
        }
        try {
            objCreateFailure = (AvatarInfo) GsonUtil.fromJson(string, AvatarInfo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.dat.qru", "geav", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (AvatarInfo) obj;
    }

    public static MyQRCodeInfo LIZIZ() {
        Object objCreateFailure;
        String string = LIZLLL().getString("my_qr_model", "");
        Object obj = null;
        if (string == null || !(!StringsKt__StringsKt.isBlank(string))) {
            return null;
        }
        try {
            objCreateFailure = (MyQRCodeInfo) GsonUtil.fromJson(string, MyQRCodeInfo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.dat.qru", "gmyqrca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (MyQRCodeInfo) obj;
    }
}
