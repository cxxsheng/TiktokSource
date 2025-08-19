package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.external.IRoomBinderService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728200uxr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, SessionInfo sessionInfo, boolean z, RipsChatRoomFragment ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (z) {
            if (sessionInfo.isFormatChat()) {
                C1754270vdu.LJ().bindRootUI(context, ripsJoin, ripsContext, R.id.v_k_res_0x7f0a920e, true);
                return;
            }
            ServiceManager.get();
            Set<IRoomBinderService> setCom_ss_android_ugc_aweme_im_external_IRoomBinderService = MonsterSingleTon.com_ss_android_ugc_aweme_im_external_IRoomBinderService(false);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_external_IRoomBinderService, "getServices(...)");
            for (IRoomBinderService iRoomBinderService : setCom_ss_android_ugc_aweme_im_external_IRoomBinderService) {
                if (iRoomBinderService.LIZIZ(sessionInfo)) {
                    iRoomBinderService.LIZ(context, sessionInfo, ripsJoin, ripsContext);
                }
            }
            return;
        }
        if (sessionInfo.isFormatChat()) {
            C1754270vdu.LJ().bindRootUI(context, ripsJoin, ripsContext, R.id.v_k_res_0x7f0a920e, false);
            return;
        }
        ServiceManager.get();
        Set<IRoomBinderService> setCom_ss_android_ugc_aweme_im_external_IRoomBinderService2 = MonsterSingleTon.com_ss_android_ugc_aweme_im_external_IRoomBinderService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_external_IRoomBinderService2, "getServices(...)");
        for (IRoomBinderService iRoomBinderService2 : setCom_ss_android_ugc_aweme_im_external_IRoomBinderService2) {
            if (iRoomBinderService2.LIZIZ(sessionInfo)) {
                iRoomBinderService2.LIZ(context, sessionInfo, ripsJoin, ripsContext);
            }
        }
    }
}
