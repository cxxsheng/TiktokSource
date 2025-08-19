package X;

import com.bytedance.android.ec.common.api.IPromotionListEventAction;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344781Gjh implements IPromotionListEventAction {
    public final InterfaceC2344821Gjl LIZ;
    public final InterfaceC2344811Gjk LIZIZ;
    public final IPromotionListEventAction LIZJ;
    public final C0OV6 LIZLLL;

    @Override // com.bytedance.android.ec.common.api.IPromotionListEventAction
    public final void doShowProductEventAction(final C0OP6 promotion, final String str) {
        String strLJJIIZI;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
        C0OTT c0ottLIZ = C0OOI.LIZ();
        String roomId = this.LIZ.getRoomId();
        C0OV6 c0ov6 = this.LIZLLL;
        if (c0ov6 != null) {
            strLJJIIZI = c0ov6.LJJIIZI();
        } else {
            strLJJIIZI = null;
        }
        c0ottLIZ.sendEvent("product_show", new C0OT7(roomId, strLJJIIZI, promotion, 1));
        this.LIZIZ.ia(new Runnable() { // from class: X.1Gji
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPromotionListEventAction iPromotionListEventAction = this.a.LIZJ;
                if (iPromotionListEventAction != null) {
                    iPromotionListEventAction.doShowProductEventAction(promotion, str);
                }
            }
        });
    }

    public C2344781Gjh(C2344801Gjj paramContext, InterfaceC2344811Gjk pendingHandler, C0OV6 c0ov6) {
        Intrinsics.checkNotNullParameter(paramContext, "paramContext");
        Intrinsics.checkNotNullParameter(pendingHandler, "pendingHandler");
        this.LIZ = paramContext;
        this.LIZIZ = pendingHandler;
        this.LIZJ = null;
        this.LIZLLL = c0ov6;
    }
}
