package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TAL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TAL extends C0TAJ {
    public static boolean LIZIZ(BaseShortVideoContext shortVideoContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if ((C2268221DjV.LIZ().getAccountService().getCurUser().allowShare != null && !C0G0D.LIZLLL(C2268221DjV.LIZ().getAccountService().getCurUser().allowShare)) || (C0TAJ.LIZ(shortVideoContext) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled())) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static final void LIZJ(BaseShortVideoContext baseShortVideoContext, Function0<Unit> function0, C0TFA c0tfa) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tfa.LIZ);
        sb.append("");
        baseShortVideoContext.getEditPermissionModel().setShareToDailyType(StringBuilderCache.release(sb));
        function0.invoke();
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret() && PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            C748050TFw c748050TFw = C748050TFw.LIZ;
            String shareToDailyType = baseShortVideoContext.getEditPermissionModel().getShareToDailyType();
            Intrinsics.checkNotNull(shareToDailyType);
            c748050TFw.LIZLLL(shareToDailyType);
        }
    }
}
