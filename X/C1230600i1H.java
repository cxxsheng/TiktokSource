package X;

import Y.ATListenerS632S0100000_26;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskRecyclerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230600i1H extends AbstractC1230380i0v {
    public LayerMaskNestedScrollView q;
    public LayerMaskRecyclerView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f3097t;

    @Override // X.AbstractC1230380i0v, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230600i1H(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" presenter class ");
            sb.append(C1230600i1H.class);
            CrashlyticsWrapper.log(3, "ClickDescQuit", StringBuilderCache.release(sb));
            return;
        }
        this.q = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
        this.r = (LayerMaskRecyclerView) getQuery().LJIIJ(R.id.vvs).LJJIJL();
        this.s = getQuery().LJIIJ(R.id.yq8).LJJIJL();
        this.f3097t = (FrameLayout) getQuery().LJIIJ(R.id.e4j).LJJIJL();
        LayerMaskRecyclerView layerMaskRecyclerView = this.r;
        if (layerMaskRecyclerView != null) {
            ((ArrayList) layerMaskRecyclerView.a).add(new ALambdaS857S0100000_26(this, 280));
        }
        GestureDetector gestureDetector = new GestureDetector(getQContext().context(), new SimpleOnGestureListenerProxy() { // from class: X.0i1I
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1230600i1H c1230600i1H = this.a;
                if (c1230600i1H.LJJIZ(e, c1230600i1H.f3097t)) {
                    this.a.LJJIJ("click_title");
                    return true;
                }
                this.a.LJJIJ("click_blank");
                return true;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                boolean z;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float rawX = motionEvent.getRawX();
                float rawX2 = e2.getRawX();
                float rawY = motionEvent.getRawY();
                float rawY2 = e2.getRawY();
                float fAbs = Math.abs(rawX - rawX2);
                if (fAbs - Math.abs(rawY - rawY2) > 0.0f && fAbs >= 40.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1230600i1H c1230600i1H = this.a;
                    if (c1230600i1H.LJJIZ(motionEvent, c1230600i1H.f3097t)) {
                        this.a.LJJIJ("slide_title");
                        return true;
                    }
                    this.a.LJJIJ("slide_blank");
                    return true;
                }
                LayerMaskNestedScrollView layerMaskNestedScrollView = this.a.q;
                if (layerMaskNestedScrollView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView) == 0) {
                    float f3 = rawY2 - rawY;
                    if (f3 > ((Number) ClickDescLayerMaskRelatedCommendExp.LJFF.getValue()).intValue() && Math.abs(rawX2 - rawX) < Math.abs(f3)) {
                        C1230600i1H c1230600i1H2 = this.a;
                        if (c1230600i1H2.LJJIZ(motionEvent, c1230600i1H2.f3097t)) {
                            this.a.LJJIJ("slide_title");
                            return true;
                        }
                        this.a.LJJIJ("slide_blank");
                        return true;
                    }
                }
                return false;
            }
        });
        LayerMaskNestedScrollView layerMaskNestedScrollView = this.q;
        if (layerMaskNestedScrollView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(layerMaskNestedScrollView, new ATListenerS632S0100000_26(gestureDetector, 3));
        }
    }

    public final boolean LJJIZ(MotionEvent motionEvent, View view) {
        int i;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int i2 = iArr[0];
        if (rawX <= i2 || rawX >= i2 + view.getWidth() || rawY <= (i = iArr[1]) || rawY >= i + view.getHeight()) {
            return false;
        }
        return true;
    }
}
