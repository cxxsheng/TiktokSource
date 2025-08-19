package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;

/* renamed from: X.0OQ9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQ9 extends AbstractC623640ORj {
    public boolean c;
    public float d = 4.0f;
    public float e = 4.0f;

    public final boolean U() {
        ExplainCardViewModel explainCardViewModel;
        if (!this.c || (explainCardViewModel = this.b) == null || !explainCardViewModel.q || explainCardViewModel.r) {
            return false;
        }
        ECUIPromotion value = explainCardViewModel.j.getValue();
        if (value != null && value.reservationInfo != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // X.AbstractC623640ORj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.InterfaceC623680ORn r5) {
        /*
            r4 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.adapter.api.IAdapterService> r0 = com.bytedance.android.ec.adapter.api.IAdapterService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.adapter.api.IAdapterService r0 = (com.bytedance.android.ec.adapter.api.IAdapterService) r0
            r3 = 1
            if (r0 == 0) goto L63
            com.bytedance.android.ec.adapter.api.strategy.IStrategyService r2 = r0.getStrategyService()
            if (r2 == 0) goto L63
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "ecom_disable_explain_card_anim"
            androidx.lifecycle.LiveData r0 = r2.getDecision(r0, r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L63
            int r0 = r0.intValue()
            if (r0 != r3) goto L63
        L33:
            r3 = 0
        L34:
            r4.c = r3
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = r4.b
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.model.promotion.ECUIPromotion> r3 = r0.j
            if (r3 == 0) goto L4c
            androidx.lifecycle.LifecycleOwner r2 = r5.getLifecycleOwner()
            Y.AObjectS152S0100000_14 r1 = new Y.AObjectS152S0100000_14
            r0 = 15
            r1.<init>(r4, r0)
            r3.observe(r2, r1)
        L4c:
            com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = r4.b
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0ORT<kotlin.Unit>> r3 = r0.x
            if (r3 == 0) goto L62
            androidx.lifecycle.LifecycleOwner r2 = r5.getLifecycleOwner()
            Y.AObjectS152S0100000_14 r1 = new Y.AObjectS152S0100000_14
            r0 = 16
            r1.<init>(r4, r0)
            r3.observe(r2, r1)
        L62:
            return
        L63:
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
            r0.getClass()
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
            java.lang.Integer r1 = r0.getEnableShoppingCardBottomAnimDegrade()
            java.lang.String r0 = "shopping_card_bottom_anim_degrade"
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
            if (r0 != 0) goto L33
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OQ9.T(X.0ORn):void");
    }
}
