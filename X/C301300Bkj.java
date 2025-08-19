package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECSloganLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要用这个了，用ec-core中的")
/* renamed from: X.0Bkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C301300Bkj extends FrameLayout {
    public final Map<Integer, View> a;
    public int b;
    public View c;

    public final Map<Integer, View> getStatusViews() {
        return this.a;
    }

    public final View LIZ() {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = companion.get(context).getView(R.layout.__res_0x7f0d0f1b, this, false);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isAweme() && eCAppInfoService.isSaas()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._08n_res_0x7f0ab0eb).setVisibility(0);
        }
        this.c = view;
        return view;
    }

    public final void LIZIZ() {
        if (this.b == -1) {
            return;
        }
        setVisibility(8);
        View view = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(this.b));
        if (view != null) {
            view.setVisibility(4);
        }
        this.b = -1;
    }

    public void setupLoadingAnim(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        ECSloganLoadingAnimationView eCSloganLoadingAnimationView = (ECSloganLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loadingView, R.id.x_1);
        if (eCSloganLoadingAnimationView != null) {
            eCSloganLoadingAnimationView.setVisibility(0);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.StatusView", "com_bytedance_android_window_shop_widget_StatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setECStatus(int i) {
        int i2 = this.b;
        if (i2 >= 0) {
            View view = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i2));
            if (view != null) {
                view.setVisibility(4);
            }
        }
        View view2 = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.b = i;
            if (i == 0 && ECAppInfoService.INSTANCE.isAweme()) {
                setupLoadingAnim(view2);
            }
        }
    }

    public final void setLoading(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.a.put(0, loadingView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator it = ((LinkedHashMap) this.a).keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View view = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(iIntValue));
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C301300Bkj(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C301300Bkj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = -1;
        LIZJ(null, null, false);
    }

    public final void LIZJ(View view, View view2, boolean z) {
        ViewGroup viewGroup;
        ((LinkedHashMap) this.a).clear();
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
        this.a.put(1, null);
        this.a.put(2, view2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator it = ((LinkedHashMap) this.a).keySet().iterator();
        while (it.hasNext()) {
            View view3 = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(((Number) it.next()).intValue()));
            if (view3 != null) {
                view3.setVisibility(4);
                addView(view3);
            }
        }
    }
}
