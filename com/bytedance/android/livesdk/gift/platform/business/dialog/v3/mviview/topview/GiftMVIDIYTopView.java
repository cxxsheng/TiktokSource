package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.AbstractC21117617dj;
import X.C05F3;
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
import X.C658270Pl8;
import X.InterfaceC1479650oUy;
import X.InterfaceC1639050se4;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC824070WEg;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCustomDIYPage;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIDIYTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftDIYViewState, GiftAction> {
    public final Lazy LJIIL;
    public C17MI LJIILIIL;
    public final Lazy LJIILJJIL;
    public TextView LJIILL;
    public View LJIILLIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41bf;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        ViewGroup viewGroup = (ViewGroup) this.LJIILJJIL.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.LJIILIIL = null;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jzl);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.jzh);
        this.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 326)));
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(62);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowCustomDIYPage) {
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(this.LJII, ((ShowCustomDIYPage) e).getSchemaUrl());
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GiftDIYViewState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(63);
        ALambdaS969S0100000_32 aLambdaS969S0100000_32 = new ALambdaS969S0100000_32(this, 34);
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS969S0100000_32, (RecyclerView) value, new ALambdaS927S0100000_43((BaseMVIView) this, 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIDIYTopView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(this, context, 25));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17NE<?> c17neM8;
        GiftDIYViewState state = (GiftDIYViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftDIYViewState, Boolean> buttonVisibility = state.getButtonVisibility();
        Object objLIZ = c21111217ch.LIZJ.LIZ(buttonVisibility);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(buttonVisibility);
            if (((Boolean) objLIZ).booleanValue()) {
                TextView textView = this.LJIILL;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                View view = this.LJIILLIIL;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                TextView textView2 = this.LJIILL;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                View view2 = this.LJIILLIIL;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
        InterfaceC21118517ds<GiftDIYViewState, String> schema = state.getSchema();
        if (c21111217ch.LIZJ.LIZ(schema) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(schema);
        }
        InterfaceC21118517ds<GiftDIYViewState, IText> buttonText = state.getButtonText();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(buttonText);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(buttonText);
            IText iText = (IText) objLIZ2;
            TextView textView3 = this.LJIILL;
            if (textView3 != null) {
                textView3.setText(((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iText, null));
            }
        }
        InterfaceC21117017dd selectedPosition = state.getSelectedPosition();
        InterfaceC21117017dd giftMarketingInfo = state.getGiftMarketingInfo();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(selectedPosition);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(selectedPosition);
        } else {
            objLIZ3 = null;
        }
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(giftMarketingInfo);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftMarketingInfo);
        } else {
            objLIZ4 = null;
        }
        if (objLIZ3 == null) {
            if (objLIZ4 != null) {
                objLIZ3 = ((AbstractC21117617dj) selectedPosition).LIZJ();
            } else {
                return;
            }
        }
        if (objLIZ4 == null) {
            objLIZ4 = ((AbstractC21117617dj) giftMarketingInfo).LIZJ();
        }
        Map<String, ? extends Object> map = (Map) objLIZ4;
        int iIntValue = ((Number) objLIZ3).intValue();
        if (!map.isEmpty() && C1651550syE.LIZLLL()) {
            View view3 = (View) this.LJIILJJIL.getValue();
            if (view3 != null) {
                view3.setVisibility(0);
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
                    ViewGroup viewGroup = (ViewGroup) this.LJIILJJIL.getValue();
                    if (viewGroup != null) {
                        viewGroup.addView((View) c21142717hmBD.b);
                    }
                    C17NE<?> c17neM82 = c21142717hmBD.m8();
                    if (c17neM82 != null) {
                        c17neM82.load(null, map);
                    }
                }
            }
        } else {
            View view4 = (View) this.LJIILJJIL.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
            C17MI c17mi2 = this.LJIILIIL;
            if (c17mi2 != null) {
                c17mi2.dispose();
            }
            ViewGroup viewGroup2 = (ViewGroup) this.LJIILJJIL.getValue();
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
            this.LJIILIIL = null;
        }
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((RecyclerView) value).scrollToPosition(iIntValue);
    }
}
