package X;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2287671EZm implements Runnable {
    public CallbackRunnable _d_p;
    public int a;
    public float b;
    public long c;
    public long d = AnimationUtils.currentAnimationTimeMillis();
    public final /* synthetic */ SmartRefreshLayout e;

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.e;
        if (smartRefreshLayout.H3 == this && !smartRefreshLayout.C2.isFinishing) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.d;
            float fPow = (float) (this.b * Math.pow(0.98f, (jCurrentAnimationTimeMillis - this.c) / (1000.0f / 10)));
            this.b = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.d = jCurrentAnimationTimeMillis;
                int i = (int) (this.a + f);
                this.a = i;
                SmartRefreshLayout smartRefreshLayout2 = this.e;
                if (smartRefreshLayout2.b * i > 0) {
                    smartRefreshLayout2.y2.LIZIZ(i, true);
                    this.e.x2.postDelayed(this, 10);
                    return;
                }
                smartRefreshLayout2.H3 = null;
                smartRefreshLayout2.y2.LIZIZ(0, true);
                View view = this.e.u2.c;
                int i2 = (int) (-this.b);
                float f2 = InterpolatorC2287511EYw.LIZIZ;
                if (view instanceof ScrollView) {
                    ((ScrollView) view).fling(i2);
                } else if (view instanceof AbsListView) {
                    ((AbsListView) view).fling(i2);
                } else if (view instanceof WebView) {
                    ((WebView) view).flingScroll(0, i2);
                } else if (view instanceof NestedScrollView) {
                    ((NestedScrollView) view).fling(i2);
                } else if (view instanceof RecyclerView) {
                    ((RecyclerView) view).fling(0, i2);
                }
                SmartRefreshLayout smartRefreshLayout3 = this.e;
                if (!smartRefreshLayout3.o3 || f <= 0.0f) {
                    return;
                }
                smartRefreshLayout3.o3 = false;
                return;
            }
            this.e.H3 = null;
        }
    }

    public RunnableC2287671EZm(SmartRefreshLayout smartRefreshLayout, float f) {
        this.e = smartRefreshLayout;
        this.b = f;
        this.a = smartRefreshLayout.b;
    }
}
