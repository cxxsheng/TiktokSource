package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.view.RedDotView;
import com.bytedance.android.shopping.store.utils.ECImageHelper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC601490Nbk extends C601510Nbm implements InterfaceC599080NUx {
    public final ECDraweeView d;
    public final TextView e;
    public final RedDotView f;
    public final ECDraweeView g;
    public final View h;
    public boolean i;

    public void LIZLLL() {
    }

    public int getResourceId() {
        return R.layout.__res_0x7f0d0edd;
    }

    public final ECDraweeView getBubbleView() {
        return this.g;
    }

    public final View getContainer() {
        return this.h;
    }

    public final boolean getEnableBadge() {
        return this.i;
    }

    public final ECDraweeView getIconView() {
        return this.d;
    }

    public final TextView getTitleTV() {
        return this.e;
    }

    @Override // X.InterfaceC599080NUx
    public AbstractC603220NeX getTabkitFragment() {
        return C599090NUy.LIZ(this);
    }

    public C603250Nea getViewModel() {
        AbstractC603220NeX tabkitFragment = getTabkitFragment();
        if (tabkitFragment != null) {
            return tabkitFragment.c;
        }
        return null;
    }

    public final boolean LIZJ() {
        if (this.f.getVisibility() == 0 || this.g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setEnableBadge(boolean z) {
        this.i = z;
    }

    @Override // X.C601510Nbm, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.ABSTabItemView", "com_bytedance_android_shopping_store_tabkit_view_ABSTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUpBadge(boolean z) {
        C601520Nbn c601520NbnLIZ;
        Integer numLJ;
        C601520Nbn c601520NbnLIZ2;
        String strLIZLLL;
        C601520Nbn c601520NbnLIZ3;
        Integer numLIZJ;
        C601520Nbn c601520NbnLIZ4;
        ECUrlModel eCUrlModelLIZ;
        C601520Nbn c601520NbnLIZ5;
        C601520Nbn c601520NbnLIZ6;
        C601520Nbn c601520NbnLIZ7;
        if (this.i) {
            if (!z) {
                C603390Neo tab = getTab();
                ECUrlModel eCUrlModelLIZ2 = null;
                int iIntValue = 0;
                if (tab != null) {
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    eCSPService.getBoolean(ExtensionsKt.LJIIIIZZ(tab), false);
                    C601560Nbr c601560NbrLJIILJJIL = tab.LJIILJJIL();
                    if (c601560NbrLJIILJJIL != null && (c601520NbnLIZ = c601560NbrLJIILJJIL.LIZ()) != null && c601520NbnLIZ.LJ() != null && !eCSPService.getBoolean(ExtensionsKt.LJIIIIZZ(tab), false)) {
                        C601560Nbr tabStyleConfig = getTabStyleConfig();
                        if (tabStyleConfig != null && (c601520NbnLIZ4 = tabStyleConfig.LIZ()) != null) {
                            numLJ = c601520NbnLIZ4.LJ();
                            if (numLJ != null && numLJ.intValue() == 2) {
                                this.g.setVisibility(0);
                                LIZLLL();
                                Lazy lazy = ECImageHelper.LIZ;
                                ECDraweeView ecDraweeView = this.g;
                                C601560Nbr tabStyleConfig2 = getTabStyleConfig();
                                if (tabStyleConfig2 != null && (c601520NbnLIZ7 = tabStyleConfig2.LIZ()) != null) {
                                    eCUrlModelLIZ = c601520NbnLIZ7.LIZ();
                                } else {
                                    eCUrlModelLIZ = null;
                                }
                                Intrinsics.checkNotNullParameter(ecDraweeView, "ecDraweeView");
                                if (eCUrlModelLIZ != null && eCUrlModelLIZ.getWidth() > 0 && eCUrlModelLIZ.getHeight() > 0) {
                                    ecDraweeView.setAdjustMode(0);
                                    int iLIZ = C0NV7.LIZ(Integer.valueOf(eCUrlModelLIZ.getWidth()));
                                    int iLIZ2 = C0NV7.LIZ(Integer.valueOf(eCUrlModelLIZ.getHeight()));
                                    ViewGroup.LayoutParams layoutParams = ecDraweeView.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.height = iLIZ2;
                                        layoutParams.width = iLIZ;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ecDraweeView, layoutParams);
                                }
                                if (C0NLE.LIZ() != 0) {
                                    ECDraweeView eCDraweeView = this.g;
                                    C601560Nbr tabStyleConfig3 = getTabStyleConfig();
                                    if (tabStyleConfig3 != null && (c601520NbnLIZ6 = tabStyleConfig3.LIZ()) != null) {
                                        eCUrlModelLIZ2 = c601520NbnLIZ6.LIZ();
                                    }
                                    ExtensionsKt.LJI(eCDraweeView, eCUrlModelLIZ2);
                                    return;
                                }
                                ImageHelper imageHelper = ImageHelper.INSTANCE;
                                ECDraweeView eCDraweeView2 = this.g;
                                C601560Nbr tabStyleConfig4 = getTabStyleConfig();
                                if (tabStyleConfig4 != null && (c601520NbnLIZ5 = tabStyleConfig4.LIZ()) != null) {
                                    eCUrlModelLIZ2 = c601520NbnLIZ5.LIZ();
                                }
                                ExtensionsKt.LJ(imageHelper, eCDraweeView2, eCUrlModelLIZ2);
                                return;
                            }
                        } else {
                            numLJ = null;
                        }
                        String str = "";
                        if (numLJ == null) {
                            return;
                        }
                        if (numLJ.intValue() == 1) {
                            this.f.setVisibility(0);
                            RedDotView redDotView = this.f;
                            redDotView.setText("");
                            ViewGroup.LayoutParams layoutParams2 = redDotView.getLayoutParams();
                            layoutParams2.height = C357840Dtj.LIZIZ(6);
                            layoutParams2.width = C357840Dtj.LIZIZ(6);
                            redDotView.setBackgroundResource(R.drawable.__res_0x7f081b20);
                            redDotView.setPadding(0, 0, 0, 0);
                            redDotView.requestLayout();
                            return;
                        }
                        if (numLJ.intValue() == 3) {
                            this.f.setVisibility(0);
                            RedDotView redDotView2 = this.f;
                            C601560Nbr tabStyleConfig5 = getTabStyleConfig();
                            if (tabStyleConfig5 != null && (c601520NbnLIZ3 = tabStyleConfig5.LIZ()) != null && (numLIZJ = c601520NbnLIZ3.LIZJ()) != null) {
                                iIntValue = numLIZJ.intValue();
                            }
                            redDotView2.setNumberStyle(iIntValue);
                            return;
                        }
                        if (numLJ.intValue() != 4) {
                            return;
                        }
                        this.f.setVisibility(0);
                        RedDotView redDotView3 = this.f;
                        C601560Nbr tabStyleConfig6 = getTabStyleConfig();
                        if (tabStyleConfig6 != null && (c601520NbnLIZ2 = tabStyleConfig6.LIZ()) != null && (strLIZLLL = c601520NbnLIZ2.LIZLLL()) != null) {
                            str = strLIZLLL;
                        }
                        redDotView3.setTextStyle(str);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!LIZJ()) {
                return;
            }
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            C603390Neo tab2 = getTab();
            if (tab2 == null) {
                return;
            }
            ECSPService.INSTANCE.setBoolean(ExtensionsKt.LJIIIIZZ(tab2), true);
        }
    }

    @Override // X.C601510Nbm
    public void LIZ(boolean z, boolean z2) {
        int iLIZIZ;
        Integer numLIZJ;
        Integer numLIZLLL;
        if (isSelected()) {
            C048J.LIZJ(this.e, 600);
        } else {
            C048J.LIZJ(this.e, 400);
        }
        C601530Nbo tabStyle = getTabStyle();
        C601540Nbp tabBarStyle = getTabBarStyle();
        ECDraweeView iconView = this.d;
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        int iLIZIZ2 = 0;
        if ((tabStyle != null && (numLIZJ = tabStyle.LIZJ()) != null) || (tabBarStyle != null && (numLIZJ = tabBarStyle.LIZJ()) != null)) {
            iLIZIZ = C357840Dtj.LIZIZ(numLIZJ);
        } else {
            iLIZIZ = 0;
        }
        if ((tabStyle != null && (numLIZLLL = tabStyle.LIZLLL()) != null) || (tabBarStyle != null && (numLIZLLL = tabBarStyle.LIZLLL()) != null)) {
            iLIZIZ2 = C357840Dtj.LIZIZ(numLIZLLL);
        }
        ExtensionsKt.LIZIZ(iLIZIZ, iLIZIZ2, iconView);
        setUpBadge(z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC601490Nbk(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        this.h = ShoppingAsyncInflater.Companion.get(context).getView(getResourceId(), this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zwg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zwd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zwe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zwf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
