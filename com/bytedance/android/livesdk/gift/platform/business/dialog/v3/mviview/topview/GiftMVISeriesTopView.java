package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1486800ogV;
import X.C1646450sq0;
import X.C1646740sqT;
import X.C1646760sqV;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C671060QDt;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopSeriesViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVISeriesTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopSeriesViewState, GiftAction> {
    public ViewGroup LJIIL;
    public C17MI LJIILIIL;
    public final C1646740sqT LJIILJJIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41c3;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ViewGroup viewGroup = this.LJIIL;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(76);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVISeriesTopView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIILJJIL = (C1646740sqT) C1646450sq0.LJJ.getValue(null, C1646450sq0.LIZ[22]);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17MI c17miBD;
        GiftTopSeriesViewState state = (GiftTopSeriesViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopSeriesViewState, Map<String, Object>> seriesGiftMap = state.getSeriesGiftMap();
        Object objLIZ = c21111217ch.LIZJ.LIZ(seriesGiftMap);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(seriesGiftMap);
            Map<String, ? extends Object> map = (Map) objLIZ;
            if (!map.isEmpty()) {
                C17MI c17mi = this.LJIILIIL;
                if (c17mi != null) {
                    C17NE<?> c17neM8 = c17mi.m8();
                    if (c17neM8 != null) {
                        c17neM8.updateData(map);
                        return;
                    }
                    return;
                }
                if (C671060QDt.LIZ().LJ()) {
                    C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context = this.LJII;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LJIILJJIL.LIZIZ());
                    sb.append("&enable_canvas=1&enable_canvas_optmize=1");
                    c17miBD = c17ai.IC0(context, Uri.parse(StringBuilderCache.release(sb)), null);
                } else {
                    C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context2 = this.LJII;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LJIILJJIL.LIZIZ());
                    sb2.append("&enable_canvas=1&enable_canvas_optmize=1");
                    c17miBD = c17ai2.bD(context2, Uri.parse(StringBuilderCache.release(sb2)), null);
                }
                this.LJIILIIL = c17miBD;
                if (c17miBD == null) {
                    return;
                }
                ViewGroup viewGroup = this.LJIIL;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup = null;
                }
                viewGroup.addView(c17miBD.Md());
                Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(map);
                mutableMap.put("panel_new_architecture", Integer.valueOf(C1646760sqV.LIZLLL() ? 1 : 0));
                C17NE<?> c17neM82 = c17miBD.m8();
                if (c17neM82 == null) {
                    return;
                }
                c17neM82.load(null, mutableMap);
            }
        }
    }
}
