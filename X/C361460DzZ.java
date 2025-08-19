package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361460DzZ extends FrameLayout implements InterfaceC361500Dzd {
    public static final /* synthetic */ int d = 0;
    public C361470Dza a;
    public final Map<String, Object> b;
    public final Lazy c;

    @Override // X.InterfaceC361500Dzd
    public final C361460DzZ o1() {
        return this;
    }

    private final IECMallFeedComponent getMallFeedComponent() {
        return (IECMallFeedComponent) this.c.getValue();
    }

    @Override // X.InterfaceC361500Dzd
    public final RecyclerView LLLLLLL() {
        IECMallFeedComponent mallFeedComponent = getMallFeedComponent();
        if (mallFeedComponent != null) {
            return mallFeedComponent.getFeedView();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C361460DzZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 612));
    }

    public final void LIZ(C361470Dza config) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b.putAll(config.LIZLLL);
        IECMallFeedComponent mallFeedComponent = getMallFeedComponent();
        if (mallFeedComponent != null) {
            View view = mallFeedComponent.getView();
            if (!Intrinsics.areEqual(view.getParent(), this)) {
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            mallFeedComponent.initOrRefresh();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.output.ECMallGulListView", "com_bytedance_android_shopping_mall_feed_output_ECMallGulListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
