package X;

import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0hx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227950hx0 implements ISwipeBackListener {
    public float LIZ = -1.0f;
    public WeakReference<View> LIZIZ = new WeakReference<>(null);
    public ISwipeBackListener.SwipeState LIZJ = ISwipeBackListener.SwipeState.IDLE;
    public boolean LIZLLL;
    public final /* synthetic */ C1227930hwy LJ;

    public C1227950hx0(C1227930hwy c1227930hwy) {
        this.LJ = c1227930hwy;
    }

    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
    public final boolean LIZIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Iterator<ISwipeBackListener> it = this.LJ.k.iterator();
        while (it.hasNext()) {
            if (it.next().LIZIZ(ev)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
    public final void LIZJ(float f) {
        if (!this.LIZLLL && this.LIZJ == ISwipeBackListener.SwipeState.SETTLING_TO_FINISH && f > 0.5f) {
            this.LIZLLL = true;
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(this.LJ.getZoomSwipeBackController().LJJ);
            if (c841900WtdLIZIZ != null && c841900WtdLIZIZ.LJ != null) {
                ImageView imageView = this.LJ.n;
                if (imageView != null) {
                    imageView.setImageBitmap(c841900WtdLIZIZ.LJ);
                }
                ImageView imageView2 = this.LJ.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
        }
        View view = this.LJ.f3090m;
        if (view != null) {
            view.setAlpha(1 - f);
        }
        Iterator it = ((ArrayList) this.LJ.k).iterator();
        while (it.hasNext()) {
            ((ISwipeBackListener) it.next()).LIZJ(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
        }
    }

    @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
    public final void LIZ(ISwipeBackListener.SwipeState state) {
        View view;
        View viewLIZLLL;
        C1BHR c1bhr;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZJ = state;
        Iterator it = ((ArrayList) this.LJ.k).iterator();
        while (it.hasNext()) {
            ((ISwipeBackListener) it.next()).LIZ(state);
        }
        if (state == ISwipeBackListener.SwipeState.DRAGGING) {
            C1227930hwy c1227930hwy = this.LJ;
            if (c1227930hwy.h) {
                LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(c1227930hwy.getZoomSwipeBackController().LJJ);
                if (c841900WtdLIZIZ != null && (c1bhr = c841900WtdLIZIZ.LIZIZ) != null) {
                    viewLIZLLL = c1bhr.LIZLLL();
                } else {
                    viewLIZLLL = null;
                }
                WeakReference<View> weakReference = new WeakReference<>(viewLIZLLL);
                this.LIZIZ = weakReference;
                View view2 = weakReference.get();
                if (view2 != null) {
                    this.LIZ = view2.getAlpha();
                    view2.setAlpha(0.0f);
                }
            }
            if (!this.LJ.getZoomSwipeBackController().LJIL && (view = this.LJ.f3090m) != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (state == ISwipeBackListener.SwipeState.IDLE) {
            if (this.LIZ >= 0.0f) {
                View view3 = this.LIZIZ.get();
                if (view3 != null) {
                    view3.setAlpha(this.LIZ);
                }
                this.LIZ = -1.0f;
            }
            View view4 = this.LJ.f3090m;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
            return;
        }
        if (state != ISwipeBackListener.SwipeState.FINISHED) {
            return;
        }
        if (this.LIZ >= 0.0f) {
            View view5 = this.LIZIZ.get();
            if (view5 != null) {
                view5.setAlpha(this.LIZ);
            }
            this.LIZ = -1.0f;
        }
        FragmentActivity currentActivity = this.LJ.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.finish();
        }
        FragmentActivity currentActivity2 = this.LJ.getCurrentActivity();
        if (currentActivity2 == null) {
            return;
        }
        currentActivity2.overridePendingTransition(0, 0);
    }
}
