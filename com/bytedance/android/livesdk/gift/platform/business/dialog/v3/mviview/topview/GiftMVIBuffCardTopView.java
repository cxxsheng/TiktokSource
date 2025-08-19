package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.AbstractC21117617dj;
import X.C1486800ogV;
import X.C1646450sq0;
import X.C1651550syE;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21109117cM;
import X.C21111217ch;
import X.C21142717hm;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIBuffCardTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftBuffCardViewState, GiftAction> {
    public final Lazy LJIIL;
    public C17MI LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41bb;
    }

    public final ViewGroup LJIJI() {
        return (ViewGroup) this.LJIILJJIL.getValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        ViewGroup viewGroupLJIJI = LJIJI();
        if (viewGroupLJIJI != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLJIJI);
        }
        this.LJIILIIL = null;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(56);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GiftBuffCardViewState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(57);
        ALambdaS969S0100000_32 aLambdaS969S0100000_32 = new ALambdaS969S0100000_32(this, 33);
        RecyclerView recyclerView = (RecyclerView) this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "<get-mBuffRecyclerView>(...)");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS969S0100000_32, recyclerView, new ALambdaS927S0100000_43(this, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17NE<?> c17neM8;
        GiftBuffCardViewState state = (GiftBuffCardViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118117do<GiftBuffCardViewState, GiftBuffCardItem> buffCardList = state.getBuffCardList();
        if (c21111217ch.LIZJ.LIZ(buffCardList) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(buffCardList);
            TuplesKt.to(0, 0);
            ((View) this.LJIIL.getValue()).setVisibility(0);
        }
        InterfaceC21117017dd selectedPosition = state.getSelectedPosition();
        InterfaceC21117017dd giftMarketingInfo = state.getGiftMarketingInfo();
        Object objLIZ = c21111217ch.LIZJ.LIZ(selectedPosition);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(selectedPosition);
        } else {
            objLIZ = null;
        }
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(giftMarketingInfo);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftMarketingInfo);
        } else {
            objLIZ2 = null;
        }
        if (objLIZ == null) {
            if (objLIZ2 != null) {
                objLIZ = ((AbstractC21117617dj) selectedPosition).LIZJ();
            } else {
                return;
            }
        }
        if (objLIZ2 == null) {
            objLIZ2 = ((AbstractC21117617dj) giftMarketingInfo).LIZJ();
        }
        Map<String, ? extends Object> map = (Map) objLIZ2;
        int iIntValue = ((Number) objLIZ).intValue();
        if (!map.isEmpty() && C1651550syE.LIZLLL()) {
            ViewGroup viewGroupLJIJI = LJIJI();
            if (viewGroupLJIJI != null) {
                viewGroupLJIJI.setVisibility(0);
            }
            if (this.LJIILIIL != null) {
                HashMap map2 = new HashMap();
                map2.put("eventName", "gift_marketing_data_update");
                map2.put("eventParams", map);
                C17MI c17mi = this.LJIILIIL;
                if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                    c17neM8.sendJsEvent("H5_webcastNotification", map2);
                }
            } else {
                C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(C1646450sq0.LJIIJJI().LIZIZ()), null);
                this.LJIILIIL = c21142717hmBD;
                if (c21142717hmBD != null) {
                    ViewGroup viewGroupLJIJI2 = LJIJI();
                    if (viewGroupLJIJI2 != null) {
                        viewGroupLJIJI2.addView((View) c21142717hmBD.b);
                    }
                    C17NE<?> c17neM82 = c21142717hmBD.m8();
                    if (c17neM82 != null) {
                        c17neM82.load(null, map);
                    }
                }
            }
        } else {
            ViewGroup viewGroupLJIJI3 = LJIJI();
            if (viewGroupLJIJI3 != null && viewGroupLJIJI3.getVisibility() == 0) {
                ViewGroup viewGroupLJIJI4 = LJIJI();
                if (viewGroupLJIJI4 != null) {
                    viewGroupLJIJI4.setVisibility(8);
                }
                C17MI c17mi2 = this.LJIILIIL;
                if (c17mi2 != null) {
                    c17mi2.dispose();
                }
                ViewGroup viewGroupLJIJI5 = LJIJI();
                if (viewGroupLJIJI5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLJIJI5);
                }
                this.LJIILIIL = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) this.LJIIL.getValue();
        if (recyclerView != null) {
            recyclerView.scrollToPosition(iIntValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIBuffCardTopView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        TuplesKt.to(0, 0);
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, context, 23));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 6));
    }
}
