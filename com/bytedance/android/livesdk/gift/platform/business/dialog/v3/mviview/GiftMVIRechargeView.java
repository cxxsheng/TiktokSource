package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1621630sBy;
import X.C1646470sq2;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C633220Olp;
import X.C658270Pl8;
import X.InterfaceC1615550s2A;
import X.InterfaceC1639050se4;
import X.InterfaceC1648280ssx;
import X.InterfaceC21118517ds;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeIconParams;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeViewParams;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.text.RevRenderConfig;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIRechargeView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftRechargeViewState, GiftAction> {
    public final DataCenter LJIIL;
    public View LJIILIIL;
    public TextView LJIILJJIL;
    public HSImageView LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public TextView LJIJ;
    public TextView LJIJI;
    public InterfaceC1648280ssx LJIJJ;
    public HSImageView LJIJJLI;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        InterfaceC1648280ssx interfaceC1648280ssx = this.LJIJJ;
        if (interfaceC1648280ssx != null) {
            interfaceC1648280ssx.onUnload();
        }
        this.LJIJJ = null;
    }

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d381f;
        }
        return R.layout.__res_0x7f0d381e;
    }

    public final boolean LJIJJ() {
        Boolean bool = (Boolean) this.LJIIL.get("data_is_portrait", (String) Boolean.TRUE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LJIJI() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextView textView = this.LJIILJJIL;
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (GiftUtilsKt.LJIILIIL(LJIJJ(), null)) {
            View view = this.LJIIZILJ;
            if (view != null) {
                view.setVisibility(8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(8.0f);
            }
            TextView textView2 = this.LJIILJJIL;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                return;
            }
            return;
        }
        View view2 = this.LJIIZILJ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = C1621630sBy.LIZJ(20.0f);
        }
        TextView textView3 = this.LJIILJJIL;
        if (textView3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        int i = 0;
        LJIILL(0);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.b5m);
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vkm);
        this.LJIILL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.d3u);
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.deq);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vj1);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.lp5);
        this.LJIJ = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119959, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        this.LJIJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.lp6);
        this.LJIJJLI = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.am0);
        View view = this.LJIILIIL;
        if (view != null) {
            if (!LJIJJ() || GiftUtilsKt.LJIILLIIL()) {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.LJIILLIIL;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 259));
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(34);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        Object layoutParams;
        TextView textView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AFLambdaS390S0000000_32 aLambdaS916S0100000_32;
        CharSequence text;
        String string;
        CharSequence text2;
        GiftRechargeViewState state = (GiftRechargeViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftRechargeViewState, RechargeViewParams> rechargeViewParams = state.getRechargeViewParams();
        Object objLIZ = c21111217ch.LIZJ.LIZ(rechargeViewParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(rechargeViewParams);
            final RechargeViewParams rechargeViewParams2 = (RechargeViewParams) objLIZ;
            if (rechargeViewParams2.getEnableAnchorPanelEntrance()) {
                View view = this.LJIILLIIL;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
                TextView textView2 = this.LJIJ;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView2);
                }
                TextView textView3 = this.LJIJI;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView3);
                }
                HSImageView hSImageView = this.LJIJJLI;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                }
                HSImageView hSImageView2 = this.LJIJJLI;
                if (hSImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView2, new ACListenerS43S0100000_6(this, 258));
                }
            } else {
                if (rechargeViewParams2.getTouchText() != null) {
                    ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).Oy0(rechargeViewParams2.getTouchText(), RevRenderConfig.SyncDecodeContext, new InterfaceC1615550s2A() { // from class: X.0sxt
                        @Override // X.InterfaceC1615550s2A
                        public final void LIZ(IImageModel image) {
                            Intrinsics.checkNotNullParameter(image, "image");
                        }

                        @Override // X.InterfaceC1615550s2A
                        public final void LIZIZ(Spannable spannable, C1615560s2B info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            TextView textView4 = this.LIZ.LJIILJJIL;
                            if (textView4 != null) {
                                textView4.setText(spannable);
                            }
                            TextView textView5 = this.LIZ.LJIILJJIL;
                            if (textView5 != null) {
                                textView5.setTextSize(1, rechargeViewParams2.getTextSize());
                            }
                            HSImageView hSImageView3 = this.LIZ.LJIILL;
                            if (hSImageView3 != null) {
                                hSImageView3.setVisibility(8);
                            }
                        }
                    });
                } else {
                    TextView textView4 = this.LJIILJJIL;
                    if (textView4 != null) {
                        textView4.setText(rechargeViewParams2.getText());
                    }
                    View view2 = this.LJIILLIIL;
                    if (view2 != null) {
                        Object[] objArr = new Object[3];
                        TextView textView5 = this.LJIILJJIL;
                        if (textView5 != null) {
                            text2 = textView5.getText();
                        } else {
                            text2 = null;
                        }
                        objArr[0] = text2;
                        objArr[1] = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
                        objArr[2] = C633220Olp.LIZ();
                        view2.setContentDescription(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a42f, objArr));
                    }
                    TextView textView6 = this.LJIILJJIL;
                    if (textView6 != null) {
                        textView6.setTextSize(1, rechargeViewParams2.getTextSize());
                    }
                    TextView textView7 = this.LJIILJJIL;
                    if (textView7 != null) {
                        textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), rechargeViewParams2.getTextColorRes()));
                    }
                    String strLIZ = C633220Olp.LIZ();
                    TextView textView8 = this.LJIILJJIL;
                    if (textView8 == null || (text = textView8.getText()) == null || (string = text.toString()) == null || !string.equals(strLIZ)) {
                        LiveAccessibilityHelper.LIZIZ(this.LJIILLIIL, this.LJII.getString(R.string.__res_0x7f119967, rechargeViewParams2.getText(), C633220Olp.LIZ()), true);
                    }
                }
                LJIJI();
            }
        }
        InterfaceC21118517ds<GiftRechargeViewState, RechargeIconParams> iconViewParams = state.getIconViewParams();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(iconViewParams);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(iconViewParams);
            RechargeIconParams rechargeIconParams = (RechargeIconParams) objLIZ2;
            HSImageView hSImageView3 = this.LJIILL;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(rechargeIconParams.getVisibility());
            }
            IImageModel imageModel = rechargeIconParams.getImageModel();
            if (imageModel.isValid()) {
                ImageUtil.LJ(this.LJIILL, imageModel, 0);
            }
        }
        InterfaceC21118517ds<GiftRechargeViewState, Boolean> showIncomeToCoins = state.getShowIncomeToCoins();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(showIncomeToCoins);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showIncomeToCoins);
            boolean zBooleanValue = ((Boolean) objLIZ3).booleanValue();
            View view3 = this.LJIILLIIL;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (zBooleanValue) {
                if (this.LJIJ != null && this.LJIJI != null) {
                    ArrayList arrayList = new ArrayList(2);
                    TextView textView9 = this.LJIJ;
                    if (textView9 != null) {
                        arrayList.add(textView9);
                    }
                    TextView textView10 = this.LJIJI;
                    if (textView10 != null) {
                        arrayList.add(textView10);
                    }
                    IRechargeService iRechargeService = (IRechargeService) ServiceManager.LJIIJ(IRechargeService.class);
                    TextView textView11 = this.LJIJ;
                    TextView textView12 = this.LJIJI;
                    if (((Boolean) C1646470sq2.LJI.getValue(null, C1646470sq2.LIZ[5])).booleanValue()) {
                        aLambdaS916S0100000_32 = AFLambdaS390S0000000_32.get$arr$(139);
                    } else if (this.LJIILIIL == null) {
                        aLambdaS916S0100000_32 = null;
                    } else {
                        aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 316);
                    }
                    this.LJIJJ = iRechargeService.getCashExchangeDelegate(textView11, arrayList, textView12, aLambdaS916S0100000_32, 2, this.LJII);
                    if (marginLayoutParams != null) {
                        marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
                    }
                }
            } else {
                TextView textView13 = this.LJIJ;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                TextView textView14 = this.LJIJI;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = C1621630sBy.LIZJ(16.0f);
                }
            }
            View view4 = this.LJIILLIIL;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
            LJIJI();
        }
        InterfaceC21118517ds<GiftRechargeViewState, Boolean> showExchangeDouyinDiamond = state.getShowExchangeDouyinDiamond();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(showExchangeDouyinDiamond);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showExchangeDouyinDiamond);
            boolean zBooleanValue2 = ((Boolean) objLIZ4).booleanValue();
            View view5 = this.LJIILLIIL;
            if (view5 != null) {
                layoutParams = view5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (zBooleanValue2) {
                if (this.LJIJ != null && (textView = this.LJIJI) != null) {
                    textView.setVisibility(8);
                    TextView textView15 = this.LJIJ;
                    if (textView15 != null) {
                        textView15.setVisibility(0);
                    }
                    LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
                    if (Intrinsics.areEqual(liveCoinConfigUtils.getCurrencyDesc(), "抖币")) {
                        TextView textView16 = this.LJIJ;
                        if (textView16 != null) {
                            textView16.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11996a, liveCoinConfigUtils.getCurrencyDesc()));
                        }
                    } else {
                        TextView textView17 = this.LJIJ;
                        if (textView17 != null) {
                            textView17.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119969, liveCoinConfigUtils.getCurrencyDesc()));
                        }
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.rightMargin = C1621630sBy.LIZJ(12.0f);
                    }
                    TextView textView18 = this.LJIJ;
                    if (textView18 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView18, new ACListenerS67S0100000_30(this, 55));
                    }
                } else {
                    return;
                }
            } else {
                TextView textView19 = this.LJIJ;
                if (textView19 != null) {
                    textView19.setVisibility(8);
                }
                TextView textView20 = this.LJIJI;
                if (textView20 != null) {
                    textView20.setVisibility(8);
                }
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.rightMargin = C1621630sBy.LIZJ(16.0f);
                }
            }
            View view6 = this.LJIILLIIL;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams2);
            }
            LJIJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIRechargeView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIL = dataCenter;
    }
}
