package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358820DvJ extends FrameLayout {
    public final SlcTemplateContext a;
    public final Function0<Set<Pair<String, String>>> b;
    public final C357620DtN c;
    public Map<Integer, View> d;
    public final Lazy e;
    public C358830DvK f;

    public C358820DvJ() {
        throw null;
    }

    public final C357620DtN getActions() {
        return this.c;
    }

    public final C358830DvK getCurrentTabItem() {
        return this.f;
    }

    public final SlcTemplateContext getSlcTemplateContext() {
        return this.a;
    }

    public final Function0<Set<Pair<String, String>>> getTabTipShowedGetter() {
        return this.b;
    }

    public final CartViewModel getCartViewModel() {
        return (CartViewModel) this.e.getValue();
    }

    public final void setCurrentTabItem(C358830DvK c358830DvK) {
        this.f = c358830DvK;
    }

    public final View LIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.sin24", "com_bytedance_android_shopping_new_cart_slice_widgets_SingleTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z, ISlcViewManager iSlcViewManager) {
        String strLIZLLL;
        Function1<String, Unit> function1;
        String strLIZLLL2;
        if (!z) {
            ((TextView) LIZ(R.id.u5l)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060a13));
            C358900DvR.LIZLLL((TextView) LIZ(R.id.u5l), 400);
            C358900DvR.LIZLLL((TextView) LIZ(R.id.count), 400);
            ((TextView) LIZ(R.id.count)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060a13));
            return;
        }
        C357620DtN c357620DtN = this.c;
        if (c357620DtN != null && (function1 = c357620DtN.LIZJ) != null) {
            C358830DvK c358830DvK = this.f;
            if (c358830DvK != null) {
                strLIZLLL2 = c358830DvK.LIZLLL();
            } else {
                strLIZLLL2 = null;
            }
            function1.invoke(strLIZLLL2);
        }
        C358900DvR.LIZLLL((TextView) LIZ(R.id.u5l), Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        C358900DvR.LIZLLL((TextView) LIZ(R.id.count), Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        ((TextView) LIZ(R.id.u5l)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060a14));
        ((TextView) LIZ(R.id.count)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060a14));
        if (iSlcViewManager == null) {
            return;
        }
        HashMap map = new HashMap();
        C358830DvK c358830DvK2 = this.f;
        if (c358830DvK2 == null || (strLIZLLL = c358830DvK2.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        map.put("tab_type", strLIZLLL);
        iSlcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("changeTab", map), this, iSlcViewManager.getDataCtx(), null);
    }

    public final void LIZIZ(final C358830DvK item, String tabColor) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(tabColor, "tabColor");
        this.f = item;
        ((TextView) LIZ(R.id.u5l)).setText(item.LJ());
        ((TextView) LIZ(R.id.count)).setText(String.valueOf(item.LIZIZ()));
        if (item.LIZIZ() <= 0) {
            LIZ(R.id.count).setVisibility(8);
        } else {
            LIZ(R.id.count).setVisibility(0);
        }
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        GradientDrawable gradientDrawable = new GradientDrawable();
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        layerDrawable.setLayerGravity(0, 17);
        try {
            gradientDrawable.setCornerRadius(r1.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07051d));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tabColor));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.sin24", "clay1dra1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        LIZ(R.id.zue).setBackground(layerDrawable);
        LIZ(R.id.zue).setVisibility(8);
        LIZ(R.id.zug).setBackground(layerDrawable);
        LIZ(R.id.zug).setVisibility(8);
        LIZ(R.id.zuf).setVisibility(8);
        C358840DvL c358840DvLLIZ = item.LIZ();
        if (c358840DvLLIZ != null) {
            int iLIZJ = c358840DvLLIZ.LIZJ();
            if (iLIZJ != 1) {
                if (iLIZJ != 2 && iLIZJ != 3) {
                    if (iLIZJ == 4) {
                        C084D c084dLIZ = c358840DvLLIZ.LIZ();
                        C084D c084dLIZ2 = c358840DvLLIZ.LIZ();
                        if (c084dLIZ2 != null) {
                            strLIZIZ = c084dLIZ2.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (c084dLIZ != null && strLIZIZ != null) {
                            ((SimpleDraweeView) LIZ(R.id.zuf)).setImageURI(strLIZIZ);
                            C0DU9.LIZLLL(LIZ(R.id.zuf), C357840Dtj.LIZIZ(Integer.valueOf(c084dLIZ.LIZ())));
                            View viewLIZ = LIZ(R.id.zuf);
                            int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(c084dLIZ.LIZJ()));
                            Intrinsics.checkNotNullParameter(viewLIZ, "<this>");
                            ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = iLIZIZ;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
                            LIZ(R.id.zuf).setVisibility(0);
                        }
                    }
                } else {
                    String strLIZIZ2 = c358840DvLLIZ.LIZIZ();
                    if (strLIZIZ2 != null) {
                        ((TextView) LIZ(R.id.zug)).setText(strLIZIZ2);
                        LIZ(R.id.zug).setVisibility(0);
                    }
                }
            } else {
                LIZ(R.id.zue).setVisibility(0);
            }
        }
        String strLIZJ = item.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0 && !this.b.invoke().contains(new Pair(item.LIZLLL(), item.LIZJ()))) {
            this.b.invoke().add(new Pair<>(item.LIZLLL(), item.LIZJ()));
            if (ECSettingKeys.INSTANCE.getYATA_CART_TAB_TIP_ENABLE()) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0DvM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        CartViewModel cartViewModel = this.a.getCartViewModel();
                        final C358820DvJ c358820DvJ = this.a;
                        final C358830DvK c358830DvK = item;
                        C360400Dxr.LIZJ(cartViewModel, "updateTip", new Runnable() { // from class: X.0DvN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Context context = c358820DvJ.getContext();
                                if (context != null) {
                                    C358820DvJ c358820DvJ2 = c358820DvJ;
                                    C358830DvK c358830DvK2 = c358830DvK;
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("text_color", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c358820DvJ2.getContext(), R.color.__res_0x7f060a16));
                                    bundle.putInt("bg_color", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c358820DvJ2.getContext(), R.color.__res_0x7f060a15));
                                    bundle.putFloat("text_size", 13.0f);
                                    bundle.putBoolean("need_arrow", true);
                                    bundle.putString("bubble_text", c358830DvK2.LIZJ());
                                    bundle.putInt("gravity", 80);
                                    bundle.putLong("auto_dismiss_delay_millis", PageSessionHandleDelay.DEFAULT);
                                    bundle.putBoolean("is_middle", false);
                                    bundle.putInt("x_offset", C357840Dtj.LIZIZ(-26) + (c358820DvJ2.getMeasuredWidth() / 2));
                                    bundle.putInt("y_offset", C357840Dtj.LIZIZ(4));
                                    bundle.putFloat("arrow_offset", C357840Dtj.LIZIZ(12));
                                    Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
                                    if (activityFindActivity != null) {
                                        ECHostUIService.INSTANCE.showDuxPopover(activityFindActivity, c358820DvJ2, bundle);
                                    }
                                    CartViewModel cartViewModel2 = c358820DvJ2.getCartViewModel();
                                    if (cartViewModel2 != null) {
                                        cartViewModel2.Zk1("cart_list_toast_show", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("toast_word", c358830DvK2.LIZJ())));
                                    }
                                }
                            }
                        }, null);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C358820DvJ(Context context, SlcTemplateContext slcTemplateContext, Function0 tabTipShowedGetter, C357620DtN c357620DtN, C360930Dyi c360930Dyi) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        Intrinsics.checkNotNullParameter(tabTipShowedGetter, "tabTipShowedGetter");
        this.a = slcTemplateContext;
        this.b = tabTipShowedGetter;
        this.c = c357620DtN;
        this.d = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d061c, this, true);
        ((TextView) LIZ(R.id.u5l)).setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 16, slcTemplateContext.getTemplateDisplayMetrics()));
        ((TextView) LIZ(R.id.count)).setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 16, slcTemplateContext.getTemplateDisplayMetrics()));
        ((TextView) LIZ(R.id.zug)).setTextSize(0, SlcDimensExtensionsKt.slcSpFloat((Number) 10, slcTemplateContext.getTemplateDisplayMetrics()));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(c360930Dyi, 731));
    }
}
