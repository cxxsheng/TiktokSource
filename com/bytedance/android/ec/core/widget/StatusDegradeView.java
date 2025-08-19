package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.widget.IStatusView;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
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
public class StatusDegradeView extends FrameLayout implements IStatusView {
    public Map<Integer, View> a;
    public int b;
    public View c;

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void addViewCreators(Function0<? extends View> function0, Function0<? extends View> function02, Function0<? extends View> function03) {
    }

    public final Map<Integer, View> getStatusViews() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void showLoading() {
        setVisibility(0);
        setECStatus(0);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final boolean isECReset() {
        if (this.b == -1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void showEmpty() {
        setVisibility(0);
        setECStatus(1);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void showError() {
        setVisibility(0);
        setECStatus(2);
    }

    public final View LIZ() {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = companion.get(context).getView(R.layout.__res_0x7f0d34be, this, false);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isAweme() && !eCAppInfoService.isHuoshan()) {
            if (eCAppInfoService.isSaas()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._08n_res_0x7f0ab0eb).setVisibility(0);
            }
        } else {
            setupLoadingAnim(view);
        }
        this.c = view;
        return view;
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void reset() {
        if (this.b == -1) {
            return;
        }
        setVisibility(8);
        View view = this.a.get(Integer.valueOf(this.b));
        if (view != null) {
            view.setVisibility(4);
        }
        this.b = -1;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.a = map;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.StatusDegradeView", "com_bytedance_android_ec_core_widget_StatusDegradeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public void setECStatus(int i) {
        View view;
        int i2 = this.b;
        if (i2 >= 0 && (view = this.a.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.a.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.b = i;
            if (i == 0) {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isAweme() || eCAppInfoService.isHuoshan()) {
                    setupLoadingAnim(view2);
                }
            }
        }
    }

    public void setupLoadingAnim(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loadingView, R.id.x_2);
        if (eCDraweeView != null) {
            eCDraweeView.setVisibility(0);
            eCDraweeView.setAutoPlayAnimation(true);
            ECFrescoHelper.bindImage(eCDraweeView, new Uri.Builder().scheme("res").path(String.valueOf(R.drawable.__res_0x7f081a3e)).build().toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusDegradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = -1;
        IStatusView.DefaultImpls.setViews$default(this, null, null, null, false, 8, null);
    }

    @Override // com.bytedance.android.ec.core.widget.IStatusView
    public final void setViews(View view, View view2, View view3, boolean z) {
        ViewGroup viewGroup;
        this.a.clear();
        Map<Integer, View> map = this.a;
        if (view == null) {
            if (z) {
                view = this.c;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                } else {
                    view = LIZ();
                    this.c = view;
                    Intrinsics.checkNotNull(view);
                }
            } else {
                view = LIZ();
            }
        }
        map.put(0, view);
        this.a.put(1, view2);
        this.a.put(2, view3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            View view4 = this.a.get(Integer.valueOf(it.next().intValue()));
            if (view4 != null) {
                view4.setVisibility(4);
                addView(view4);
            }
        }
    }
}
