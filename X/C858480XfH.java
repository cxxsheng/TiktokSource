package X;

import android.animation.Animator;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.multitab.MultiTabPageFragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0XfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858480XfH {
    public Animator LIZ;
    public boolean LIZIZ;
    public RecyclerView LIZJ;
    public MultiTabPageFragment LIZLLL;
    public long LJ;
    public int LJI;
    public float LJFF = C1621630sBy.LJJI() - 20;
    public final C858500XfJ LJII = new C858520XfL() { // from class: X.0XfJ
        @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) throws JSONException, IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            if (e.getAction() == 0 || e.getAction() == 5) {
                C858480XfH c858480XfH = this.a;
                MultiTabPageFragment multiTabPageFragment = c858480XfH.LIZLLL;
                if (multiTabPageFragment != null) {
                    multiTabPageFragment.EV(false);
                }
                Animator animator = c858480XfH.LIZ;
                if (animator != null && animator.isRunning()) {
                    animator.cancel();
                    c858480XfH.LIZIZ();
                }
            }
            return super.onInterceptTouchEvent(rv, e);
        }
    };
    public final C858510XfK LJIIIIZZ = new RecyclerView.OnScrollListener() { // from class: X.0XfK
        public int a;
        public boolean b;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) throws JSONException {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScrollStateChanged, currentState(");
            sb.append(this.a);
            sb.append("), newState(");
            sb.append(i);
            sb.append(')');
            C1EWD.LIZJ(3, "ttlive_multi_tab_FakeDragHelper", StringBuilderCache.release(sb));
            if (i == 1) {
                MultiTabPageFragment multiTabPageFragment = this.c.LIZLLL;
                if (multiTabPageFragment != null) {
                    multiTabPageFragment.EV(true);
                }
                this.b = true;
            } else if (this.b && (i == 2 || i == 0)) {
                MultiTabPageFragment multiTabPageFragment2 = this.c.LIZLLL;
                if (multiTabPageFragment2 != null) {
                    multiTabPageFragment2.EV(false);
                }
                this.b = false;
            }
            this.a = i;
        }
    };

    public final void LIZIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null) {
            recyclerView.removeOnItemTouchListener(this.LJII);
        }
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.LJIIIIZZ);
        }
        RecyclerView recyclerView3 = this.LIZJ;
        if (recyclerView3 != null) {
            C839660Wq1.LIZ(recyclerView3, false);
        }
        this.LJ = 0L;
        this.LIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LIZIZ = false;
    }

    public final MotionEvent LIZ(float f, int i) {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = 0;
        pointerProperties.toolType = 1;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = f;
        pointerCoords.y = C1621630sBy.LJIL() / 2;
        MotionEvent motionEventObtain = MotionEvent.obtain(this.LJ, System.currentTimeMillis(), i, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }
}
