package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import X.C301320Bkl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.IStatusView;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingConfig;
import com.bytedance.android.ui.ec.widget.loading.ECSloganLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class StatusView extends FrameLayout implements IStatusView {
    public static final C301320Bkl Companion = new Object() { // from class: X.0Bkl
    };
    public int currentStatus;
    public View defaultLoadingView;
    public Map<Integer, View> statusViews;

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void addViewCreators(Function0<? extends View> function0, Function0<? extends View> function02, Function0<? extends View> function03) {
    }

    public boolean com_bytedance_android_ec_core_widget_StatusView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_StatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Map<Integer, View> getStatusViews() {
        return this.statusViews;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void showLoading() {
        setVisibility(0);
        setECStatus(0);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public boolean isECReset() {
        if (this.currentStatus == -1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void showEmpty() {
        setVisibility(0);
        setECStatus(1);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void showError() {
        setVisibility(0);
        setECStatus(2);
    }

    private final View defaultLoadingView() {
        ViewGroup viewGroup;
        View view = this.defaultLoadingView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            return view;
        }
        View viewCreateDefaultLoadingView = createDefaultLoadingView();
        this.defaultLoadingView = viewCreateDefaultLoadingView;
        Intrinsics.checkNotNull(viewCreateDefaultLoadingView);
        return viewCreateDefaultLoadingView;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void reset() {
        if (this.currentStatus == -1) {
            return;
        }
        setVisibility(8);
        View view = this.statusViews.get(Integer.valueOf(this.currentStatus));
        if (view != null) {
            view.setVisibility(4);
        }
        this.currentStatus = -1;
    }

    private final View createDefaultLoadingView() {
        ECLoadingConfig eCLoadingConfig = ECLoadingConfig.INSTANCE;
        if (!eCLoadingConfig.isDecided()) {
            eCLoadingConfig.decideUsePersistentCache(ECSettingKeys.getEC_LOADING_PERSISTENT_CACHE());
        }
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = companion.get(context).getView(R.layout.__res_0x7f0d34bd, this, false);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isAweme() && eCAppInfoService.isSaas()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._08n_res_0x7f0ab0eb).setVisibility(0);
        }
        this.defaultLoadingView = view;
        return view;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.statusViews = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void setupLoadingAnim(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        ECSloganLoadingAnimationView eCSloganLoadingAnimationView = (ECSloganLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loadingView, R.id.x_1);
        if (eCSloganLoadingAnimationView != null) {
            eCSloganLoadingAnimationView.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void setECStatus(int i) {
        View view;
        int i2 = this.currentStatus;
        if (i2 >= 0 && (view = this.statusViews.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.statusViews.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.currentStatus = i;
            if (i == 0 && ECAppInfoService.INSTANCE.isAweme()) {
                setupLoadingAnim(view2);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_core_widget_StatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StatusView statusView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(statusView.com_bytedance_android_ec_core_widget_StatusView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, statusView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.StatusView", "com_bytedance_android_ec_core_widget_StatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.statusViews = new LinkedHashMap();
        this.currentStatus = -1;
        IStatusView.DefaultImpls.setViews$default(this, null, null, null, false, 8, null);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void setViews(View view, View view2, View view3, boolean z) {
        this.statusViews.clear();
        Map<Integer, View> map = this.statusViews;
        if (view == null) {
            if (z) {
                view = defaultLoadingView();
            } else {
                view = createDefaultLoadingView();
            }
        }
        map.put(0, view);
        this.statusViews.put(1, view2);
        this.statusViews.put(2, view3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.statusViews.keySet().iterator();
        while (it.hasNext()) {
            View view4 = this.statusViews.get(Integer.valueOf(it.next().intValue()));
            if (view4 != null) {
                view4.setVisibility(4);
                addView(view4);
            }
        }
    }
}
