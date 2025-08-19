package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC1650750sww;
import X.C1486800ogV;
import X.C1646440spz;
import X.C1650950sxG;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17NL;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1650740swv;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDynamicPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIDynamicPanel extends BaseGiftMVIViewChildNode<GiftPanelState, GiftDynamicPanelState, GiftAction> {
    public C17MI LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public C17NL LJIILLIIL;
    public final Lazy LJIIZILJ;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3c27;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) value);
        C17MI c17mi = this.LJIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        C17NL c17nl = this.LJIILLIIL;
        if (c17nl != null) {
            c17nl.LIZJ();
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(30);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public final void LJIJI(Map<String, ? extends Object> map) {
        C17MI c17miBD;
        C17NE<?> c17neM8;
        Object obj;
        String strLIZ = C1646440spz.LJIIJ().LIZ();
        if (C1646440spz.LJIIJ().LIZJ()) {
            HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map2 = GiftPreloadManager.LIZ;
            C1650950sxG c1650950sxG = (C1650950sxG) GiftPreloadManager.LIZ(new AbstractC1650750sww() { // from class: X.0swx
                {
                    GiftPreloadResType giftPreloadResType = GiftPreloadResType.ANNIE_LYNX_MODEL;
                }
            });
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = this.LJII;
            Uri uri = Uri.parse(strLIZ);
            if (c1650950sxG != null) {
                obj = c1650950sxG.LIZ;
            } else {
                obj = null;
            }
            c17miBD = c17ai.W40(context, uri, obj, new ALambdaS916S0100000_32(this, 315));
        } else {
            c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(strLIZ), null);
        }
        this.LJIIL = c17miBD;
        if (c17miBD != null) {
            Object value = this.LJIIZILJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ViewGroup) value).addView(c17miBD.Md());
            this.LJIILJJIL = System.currentTimeMillis();
            C17NE<?> c17neM82 = c17miBD.m8();
            if (c17neM82 != null) {
                c17neM82.load(null, map);
            }
        }
        C17MI c17mi = this.LJIIL;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.registerMethod("revenue.requestStickerEffectStatus", new BaseStatefulMethod.Provider() { // from class: X.0mvP
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1419180mvR();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIDynamicPanel(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 136));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftDynamicPanelState state = (GiftDynamicPanelState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftDynamicPanelState, Map<String, Object>> showParams = state.getShowParams();
        Object objLIZ = c21111217ch.LIZJ.LIZ(showParams);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showParams);
            Map map = (Map) objLIZ;
            if (!map.isEmpty()) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, C1646440spz.LJIIJ().LJFF(), C1646440spz.LJIIJ().LIZLLL(), new ALambdaS557S0200000_32(this, (GiftMVIDynamicPanel) map, (Map<String, ? extends Object>) 21));
            }
        }
    }
}
