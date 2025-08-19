package X;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345371Gke extends AbstractC2345681Gl9 {
    public final Function0<C0OV6> c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // X.AbstractC2345681Gl9
    public final void LIZ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2345371Gke(Function0<C0OV6> roomContextController) {
        super(0);
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.c = roomContextController;
    }

    public final void LJIIIIZZ(String roomId) {
        ECLivePerformanceMonitor value;
        String str;
        String str2;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (!this.d && this.b) {
            C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null) {
                value = interfaceC1702306eoEl1.getValue();
            } else {
                value = null;
            }
            PromotionListController promotionListController = C2344151Gig.LIZJ(this.c.invoke(), roomId).LJJIIJ().LJJIJL();
            if (value != null) {
                boolean z = this.f;
                boolean z2 = this.e;
                Intrinsics.checkNotNullParameter(promotionListController, "promotionListController");
                value.LJIJ(null, "ec_perf_duration_promotion_list", "render_end");
                String str3 = ProfileManager.VERSION;
                if (!z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                value.LIZ("ec_perf_duration_promotion_list", "use_cache", str);
                if (!z2) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                value.LIZ("ec_perf_duration_promotion_list", "use_layout_cache", str2);
                value.LIZ("ec_perf_duration_promotion_list", Scene.SCENE_SERVICE, value.LIZJ);
                PromotionListController promotionListControllerLIZIZ = C2344151Gig.LIZIZ(promotionListController, roomId);
                value.LIZ("ec_perf_duration_promotion_list", "enter_room_to_list_show_duration", String.valueOf(promotionListControllerLIZIZ.LJJLIIIJILLIZJL()));
                if (promotionListControllerLIZIZ.LJLJJI() != 2) {
                    str3 = "0";
                }
                value.LIZ("ec_perf_duration_promotion_list", "is_instant_room", str3);
                value.LIZ("ec_perf_duration_promotion_list", "instant_type", String.valueOf(promotionListController.LJJIIJ().LJJIIJZLJL().LJJLIIIIJ()));
                value.LIZ("ec_perf_duration_promotion_list", "first_page_promotion_count", String.valueOf(promotionListControllerLIZIZ.LJJJJLL()));
                value.LIZ("ec_perf_duration_promotion_list", "total_promotion_count", String.valueOf(promotionListControllerLIZIZ.LJLL()));
                value.LIZ("ec_perf_duration_promotion_list", "routine_optimize", String.valueOf(EComABUtils.enableServerRoutineOpt()));
                value.LIZ("ec_perf_duration_promotion_list", "routine_optimize_reverse_step", String.valueOf(EComABUtils.serverRoutineReverseStep()));
                value.LJIJJ("ec_perf_duration_promotion_list");
            }
            promotionListController.LJJLIIIJ().put("list_load_end", Long.valueOf(System.currentTimeMillis()));
            promotionListController.LJJLIIIJ().put("use_cache", Boolean.valueOf(this.f));
            C2219541BnB<?> c2219541BnBLJJLI = promotionListController.LJJLI();
            if (c2219541BnBLJJLI != null) {
                c2219541BnBLJJLI.putGlobalProperty("live_list_perf_data", (String) KtSafeMethodExtensionKt.safeToJson(promotionListController.LJJLIIIJ()), "live_commerce");
            }
            CommerceMonitorManager.INSTANCE.onFirstFrameRender(new ALambdaS324S0300000_51(value, this, promotionListController, 17));
            this.d = true;
        }
    }
}
