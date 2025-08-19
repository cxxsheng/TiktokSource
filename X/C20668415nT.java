package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20668415nT {
    public static Pair<String, String> LIZ = TuplesKt.to("", "");

    public static String LIZ() {
        boolean z;
        Object objCreateFailure;
        C20668515nU c20668515nU = SocialShareExt.Companion;
        User curUser = AccountProxyService.userService().getCurUser();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (LIZ.getSecond().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || !Intrinsics.areEqual(curUserId, LIZ.getFirst())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user_");
            sb.append("qr_detail");
            LIZ = TuplesKt.to(curUserId, C785020Uk5.LIZ(StringBuilderCache.release(sb)));
        }
        String second = LIZ.getSecond();
        c20668515nU.getClass();
        try {
            objCreateFailure = Uri.encode(FormatExtensionKtKt.toJSONString(C20668515nU.LIZ(curUser, second).toParamMap()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.dat.myq", "gmet1p", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }
}
