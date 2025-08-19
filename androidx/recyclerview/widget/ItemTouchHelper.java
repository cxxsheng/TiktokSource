package androidx.recyclerview.widget;

import X.C2291081EfH;
import X.C2291101EfJ;
import X.C2291111EfK;
import X.InterpolatorC2291141EfN;
import X.RunnableC2291091EfI;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {
    public Rect A;
    public long B;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;

    /* renamed from: m, reason: collision with root package name */
    public final Callback f5098m;
    public int o;
    public int q;
    public RecyclerView r;

    /* renamed from: t, reason: collision with root package name */
    public VelocityTracker f5099t;
    public List<RecyclerView.ViewHolder> u;
    public List<Integer> v;
    public GestureDetectorCompat x;
    public C2291111EfK y;
    public final List<View> a = new ArrayList();
    public final float[] b = new float[2];
    public RecyclerView.ViewHolder c = null;
    public int l = -1;
    public int n = 0;
    public final List<C2291101EfJ> p = new ArrayList();
    public final RunnableC2291091EfI s = new RunnableC2291091EfI(this);
    public View w = null;
    public final C2291081EfH z = new RecyclerView.OnItemTouchListener() { // from class: X.1EfH
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
            if (!z) {
                return;
            }
            this.a.LJIIL(0, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            this.a.x.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.a.l = motionEvent.getPointerId(0);
                this.a.d = motionEvent.getX();
                this.a.e = motionEvent.getY();
                ItemTouchHelper itemTouchHelper = this.a;
                VelocityTracker velocityTracker = itemTouchHelper.f5099t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                itemTouchHelper.f5099t = VelocityTracker.obtain();
                ItemTouchHelper itemTouchHelper2 = this.a;
                if (itemTouchHelper2.c == null && !((ArrayList) itemTouchHelper2.p).isEmpty()) {
                    View viewLJII = itemTouchHelper2.LJII(motionEvent);
                    int size = ((ArrayList) itemTouchHelper2.p).size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        C2291101EfJ c2291101EfJ = (C2291101EfJ) ((ArrayList) itemTouchHelper2.p).get(size);
                        if (c2291101EfJ.e.itemView == viewLJII) {
                            ItemTouchHelper itemTouchHelper3 = this.a;
                            itemTouchHelper3.d -= c2291101EfJ.i;
                            itemTouchHelper3.e -= c2291101EfJ.j;
                            itemTouchHelper3.LJI(c2291101EfJ.e, true);
                            if (((ArrayList) this.a.a).remove(c2291101EfJ.e.itemView)) {
                                ItemTouchHelper itemTouchHelper4 = this.a;
                                itemTouchHelper4.f5098m.clearView(itemTouchHelper4.r, c2291101EfJ.e);
                            }
                            this.a.LJIIL(c2291101EfJ.f, c2291101EfJ.e);
                            ItemTouchHelper itemTouchHelper5 = this.a;
                            itemTouchHelper5.LJIILIIL(itemTouchHelper5.o, 0, motionEvent);
                        } else {
                            size--;
                        }
                    }
                }
            } else if (actionMasked != 3 && actionMasked != 1) {
                int i = this.a.l;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    this.a.LJ(actionMasked, iFindPointerIndex, motionEvent);
                }
            } else {
                ItemTouchHelper itemTouchHelper6 = this.a;
                itemTouchHelper6.l = -1;
                itemTouchHelper6.LJIIL(0, null);
            }
            VelocityTracker velocityTracker2 = this.a.f5099t;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.a.c != null) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            this.a.x.onTouchEvent(motionEvent);
            VelocityTracker velocityTracker = this.a.f5099t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (this.a.l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(this.a.l);
            if (iFindPointerIndex >= 0) {
                this.a.LJ(actionMasked, iFindPointerIndex, motionEvent);
            }
            ItemTouchHelper itemTouchHelper = this.a;
            RecyclerView.ViewHolder viewHolder = itemTouchHelper.c;
            if (viewHolder == null) {
                return;
            }
            int i = 0;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            ItemTouchHelper itemTouchHelper2 = this.a;
                            if (pointerId == itemTouchHelper2.l) {
                                if (actionIndex == 0) {
                                    i = 1;
                                }
                                itemTouchHelper2.l = motionEvent.getPointerId(i);
                                ItemTouchHelper itemTouchHelper3 = this.a;
                                itemTouchHelper3.LJIILIIL(itemTouchHelper3.o, actionIndex, motionEvent);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker2 = itemTouchHelper.f5099t;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                } else {
                    if (iFindPointerIndex < 0) {
                        return;
                    }
                    itemTouchHelper.LJIILIIL(itemTouchHelper.o, iFindPointerIndex, motionEvent);
                    this.a.LJIIJ(viewHolder);
                    ItemTouchHelper itemTouchHelper4 = this.a;
                    TimonTransmit.android_view_View_removeCallbacks(itemTouchHelper4.r, itemTouchHelper4.s);
                    this.a.s.run();
                    this.a.r.invalidate();
                    return;
                }
            }
            this.a.LJIIL(0, null);
            this.a.l = -1;
        }
    };

    public interface ViewDropHandler {
        void prepareForDrop(View view, View view2, int i, int i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View view) {
    }

    public static abstract class Callback {
        public static final InterpolatorC2291141EfN LIZIZ;
        public int LIZ = -1;

        public static int makeMovementFlags(int i, int i2) {
            return (i << 16) | (i2 << 8) | ((i2 | i) << 0);
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            return true;
        }

        public int convertToAbsoluteDirection(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        public boolean isItemViewSwipeEnabled() {
            return true;
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);

        public abstract void onSwiped(RecyclerView.ViewHolder viewHolder, int i);

        static {
            new Interpolator() { // from class: X.1EfO
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    return f * f * f * f * f;
                }
            };
            LIZIZ = new InterpolatorC2291141EfN();
        }

        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        }

        public final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, viewHolder), ViewCompat.getLayoutDirection(recyclerView));
        }

        public boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            if ((getAbsoluteMovementFlags(recyclerView, viewHolder) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) != 0) {
                return true;
            }
            return false;
        }

        public boolean hasSwipeFlag(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            if ((getAbsoluteMovementFlags(recyclerView, viewHolder) & 65280) != 0) {
                return true;
            }
            return false;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            View view = viewHolder.itemView;
            Object tag = view.getTag(R.id.mfc);
            if (tag instanceof Float) {
                ViewCompat.setElevation(view, ((Float) tag).floatValue());
            }
            view.setTag(R.id.mfc, null);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                if (i == 8) {
                    return 200L;
                }
                return 250L;
            }
            if (i == 8) {
                return itemAnimator.getMoveDuration();
            }
            return itemAnimator.getRemoveDuration();
        }

        public RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder viewHolder, List<RecyclerView.ViewHolder> list, int i, int i2) {
            int left;
            int iAbs;
            int bottom;
            int iAbs2;
            int iAbs3;
            int iAbs4;
            int width = i + viewHolder.itemView.getWidth();
            int height = i2 + viewHolder.itemView.getHeight();
            int left2 = i - viewHolder.itemView.getLeft();
            int top = i2 - viewHolder.itemView.getTop();
            int size = list.size();
            RecyclerView.ViewHolder viewHolder2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.ViewHolder viewHolder3 = list.get(i4);
                if (left2 > 0) {
                    int right = viewHolder3.itemView.getRight() - width;
                    if (right < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                        viewHolder2 = viewHolder3;
                        i3 = iAbs4;
                    }
                } else if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (iAbs = Math.abs(left)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs;
                }
                if (top < 0) {
                    int top2 = viewHolder3.itemView.getTop() - i2;
                    if (top2 > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (iAbs3 = Math.abs(top2)) > i3) {
                        viewHolder2 = viewHolder3;
                        i3 = iAbs3;
                    }
                } else if (top > 0 && (bottom = viewHolder3.itemView.getBottom() - height) < 0 && viewHolder3.itemView.getBottom() > viewHolder.itemView.getBottom() && (iAbs2 = Math.abs(bottom)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs2;
                }
            }
            return viewHolder2;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            if (this.LIZ == -1) {
                this.LIZ = recyclerView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070704);
            }
            int i4 = this.LIZ;
            float fAbs = Math.abs(i2);
            float f = 1.0f;
            int iSignum = (int) (((int) Math.signum(i2)) * i4 * LIZIZ.getInterpolation(Math.min(1.0f, (fAbs * 1.0f) / i)));
            if (j <= 2000) {
                f = j / 2000.0f;
            }
            int i5 = (int) (iSignum * f * f * f * f * f);
            if (i5 == 0) {
                if (i2 <= 0) {
                    return -1;
                }
                return 1;
            }
            return i5;
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        }

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            View view = viewHolder.itemView;
            if (z && view.getTag(R.id.mfc) == null) {
                Float fValueOf = Float.valueOf(ViewCompat.getElevation(view));
                int childCount = recyclerView.getChildCount();
                float f3 = 0.0f;
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = recyclerView.getChildAt(i2);
                    if (childAt != view) {
                        float elevation = ViewCompat.getElevation(childAt);
                        if (elevation > f3) {
                            f3 = elevation;
                        }
                    }
                }
                ViewCompat.setElevation(view, f3 + 1.0f);
                view.setTag(R.id.mfc, fValueOf);
            }
            view.setTranslationX(f);
            view.setTranslationY(f2);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<C2291101EfJ> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2291101EfJ c2291101EfJ = list.get(i2);
                float f3 = c2291101EfJ.a;
                float f4 = c2291101EfJ.c;
                if (f3 == f4) {
                    c2291101EfJ.i = c2291101EfJ.e.itemView.getTranslationX();
                } else {
                    c2291101EfJ.i = f3 + (c2291101EfJ.f4834m * (f4 - f3));
                }
                float f5 = c2291101EfJ.b;
                float f6 = c2291101EfJ.d;
                if (f5 == f6) {
                    c2291101EfJ.j = c2291101EfJ.e.itemView.getTranslationY();
                } else {
                    c2291101EfJ.j = f5 + (c2291101EfJ.f4834m * (f6 - f5));
                }
                int iSave = canvas.save();
                onChildDraw(canvas, recyclerView, c2291101EfJ.e, c2291101EfJ.i, c2291101EfJ.j, c2291101EfJ.f, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<C2291101EfJ> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C2291101EfJ c2291101EfJ = list.get(i2);
                int iSave = canvas.save();
                onChildDrawOver(canvas, recyclerView, c2291101EfJ.e, c2291101EfJ.i, c2291101EfJ.j, c2291101EfJ.f, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C2291101EfJ c2291101EfJ2 = list.get(i3);
                if (c2291101EfJ2.l) {
                    if (!c2291101EfJ2.h) {
                        list.remove(i3);
                    }
                } else {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).prepareForDrop(viewHolder.itemView, viewHolder2.itemView, i3, i4);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedRight(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedBottom(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
        }
    }

    public final void LJIIJJI(View view) {
        if (view == this.w) {
            this.w = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EfH] */
    public ItemTouchHelper(Callback callback) {
        this.f5098m = callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View view) {
        LJIIJJI(view);
        RecyclerView.ViewHolder childViewHolder = this.r.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolder = this.c;
        if (viewHolder != null && childViewHolder == viewHolder) {
            LJIIL(0, null);
            return;
        }
        LJI(childViewHolder, false);
        if (!((ArrayList) this.a).remove(childViewHolder.itemView)) {
            return;
        }
        this.f5098m.clearView(this.r, childViewHolder);
    }

    public void startDrag(RecyclerView.ViewHolder viewHolder) {
        if (!this.f5098m.hasDragFlag(this.r, viewHolder) || viewHolder.itemView.getParent() != this.r) {
            return;
        }
        VelocityTracker velocityTracker = this.f5099t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f5099t = VelocityTracker.obtain();
        this.i = 0.0f;
        this.h = 0.0f;
        LJIIL(2, viewHolder);
    }

    public final View LJII(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this.c;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (LJIIIZ(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        for (int size = ((ArrayList) this.p).size() - 1; size >= 0; size--) {
            C2291101EfJ c2291101EfJ = (C2291101EfJ) ((ArrayList) this.p).get(size);
            View view2 = c2291101EfJ.e.itemView;
            if (LJIIIZ(view2, x, y, c2291101EfJ.i, c2291101EfJ.j)) {
                return view2;
            }
        }
        return this.r.findChildViewUnder(x, y);
    }

    public final void LJIIIIZZ(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.itemView.getLeft();
        } else {
            fArr[0] = this.c.itemView.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.itemView.getTop();
        } else {
            fArr[1] = this.c.itemView.getTranslationY();
        }
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.r.removeOnItemTouchListener(this.z);
            this.r.removeOnChildAttachStateChangeListener(this);
            int size = ((ArrayList) this.p).size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                this.f5098m.clearView(this.r, ((C2291101EfJ) ((ArrayList) this.p).get(0)).e);
            }
            ((ArrayList) this.p).clear();
            this.w = null;
            VelocityTracker velocityTracker = this.f5099t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5099t = null;
            }
            C2291111EfK c2291111EfK = this.y;
            if (c2291111EfK != null) {
                c2291111EfK.a = false;
                this.y = null;
            }
            if (this.x != null) {
                this.x = null;
            }
        }
        this.r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f = resources.getDimension(R.dimen.__res_0x7f070706);
            this.g = resources.getDimension(R.dimen.__res_0x7f070705);
            this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
            this.r.addItemDecoration(this);
            this.r.addOnItemTouchListener(this.z);
            this.r.addOnChildAttachStateChangeListener(this);
            this.y = new C2291111EfK(this);
            this.x = new GestureDetectorCompat(this.r.getContext(), this.y);
        }
    }

    public final void LJIIJ(RecyclerView.ViewHolder viewHolder) {
        if (this.r.isLayoutRequested() || this.n != 2) {
            return;
        }
        float moveThreshold = this.f5098m.getMoveThreshold(viewHolder);
        int i = (int) (this.j + this.h);
        int i2 = (int) (this.k + this.i);
        if (Math.abs(i2 - viewHolder.itemView.getTop()) < viewHolder.itemView.getHeight() * moveThreshold && Math.abs(i - viewHolder.itemView.getLeft()) < viewHolder.itemView.getWidth() * moveThreshold) {
            return;
        }
        List<RecyclerView.ViewHolder> list = this.u;
        if (list == null) {
            this.u = new ArrayList();
            this.v = new ArrayList();
        } else {
            ((ArrayList) list).clear();
            ((ArrayList) this.v).clear();
        }
        int boundingBoxMargin = this.f5098m.getBoundingBoxMargin();
        int iRound = Math.round(this.j + this.h) - boundingBoxMargin;
        int iRound2 = Math.round(this.k + this.i) - boundingBoxMargin;
        int i3 = boundingBoxMargin * 2;
        int width = viewHolder.itemView.getWidth() + iRound + i3;
        int height = viewHolder.itemView.getHeight() + iRound2 + i3;
        int i4 = (iRound + width) / 2;
        int i5 = (iRound2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.r.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = layoutManager.getChildAt(i6);
            if (childAt != viewHolder.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                RecyclerView.ViewHolder childViewHolder = this.r.getChildViewHolder(childAt);
                if (this.f5098m.canDropOver(this.r, this.c, childViewHolder)) {
                    int iAbs = Math.abs(i4 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int iAbs2 = Math.abs(i5 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i7 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = ((ArrayList) this.u).size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size && i7 > ((Integer) ((ArrayList) this.v).get(i9)).intValue(); i9++) {
                        i8++;
                    }
                    ((ArrayList) this.u).add(i8, childViewHolder);
                    ((ArrayList) this.v).add(i8, Integer.valueOf(i7));
                }
            }
        }
        ArrayList arrayList = (ArrayList) this.u;
        if (arrayList.size() == 0) {
            return;
        }
        RecyclerView.ViewHolder viewHolderChooseDropTarget = this.f5098m.chooseDropTarget(viewHolder, arrayList, i, i2);
        if (viewHolderChooseDropTarget == null) {
            ((ArrayList) this.u).clear();
            ((ArrayList) this.v).clear();
            return;
        }
        int adapterPosition = viewHolderChooseDropTarget.getAdapterPosition();
        int adapterPosition2 = viewHolder.getAdapterPosition();
        if (this.f5098m.onMove(this.r, viewHolder, viewHolderChooseDropTarget)) {
            this.f5098m.onMoved(this.r, viewHolder, adapterPosition2, viewHolderChooseDropTarget, adapterPosition, i, i2);
        }
    }

    public final void LJI(RecyclerView.ViewHolder viewHolder, boolean z) {
        for (int size = ((ArrayList) this.p).size() - 1; size >= 0; size--) {
            C2291101EfJ c2291101EfJ = (C2291101EfJ) ((ArrayList) this.p).get(size);
            if (c2291101EfJ.e == viewHolder) {
                c2291101EfJ.k |= z;
                if (!c2291101EfJ.l) {
                    c2291101EfJ.g.cancel();
                }
                ((ArrayList) this.p).remove(size);
                return;
            }
        }
    }

    public final int LIZLLL(int i, RecyclerView.ViewHolder viewHolder) {
        int i2;
        if ((i & 12) != 0) {
            int i3 = 8;
            if (this.h > 0.0f) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            VelocityTracker velocityTracker = this.f5099t;
            if (velocityTracker != null && this.l > -1) {
                Callback callback = this.f5098m;
                float f = this.g;
                callback.getSwipeVelocityThreshold(f);
                velocityTracker.computeCurrentVelocity(1000, f);
                float xVelocity = this.f5099t.getXVelocity(this.l);
                float yVelocity = this.f5099t.getYVelocity(this.l);
                if (xVelocity <= 0.0f) {
                    i3 = 4;
                }
                float fAbs = Math.abs(xVelocity);
                if ((i3 & i) != 0 && i2 == i3) {
                    Callback callback2 = this.f5098m;
                    float f2 = this.f;
                    callback2.getSwipeEscapeVelocity(f2);
                    if (fAbs >= f2 && fAbs > Math.abs(yVelocity)) {
                        return i3;
                    }
                }
            }
            float width = this.r.getWidth() * this.f5098m.getSwipeThreshold(viewHolder);
            if ((i & i2) != 0 && Math.abs(this.h) > width) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    public final int LJFF(int i, RecyclerView.ViewHolder viewHolder) {
        int i2;
        if ((i & 3) != 0) {
            int i3 = 2;
            if (this.i > 0.0f) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            VelocityTracker velocityTracker = this.f5099t;
            if (velocityTracker != null && this.l > -1) {
                Callback callback = this.f5098m;
                float f = this.g;
                callback.getSwipeVelocityThreshold(f);
                velocityTracker.computeCurrentVelocity(1000, f);
                float xVelocity = this.f5099t.getXVelocity(this.l);
                float yVelocity = this.f5099t.getYVelocity(this.l);
                if (yVelocity <= 0.0f) {
                    i3 = 1;
                }
                float fAbs = Math.abs(yVelocity);
                if ((i3 & i) != 0 && i3 == i2) {
                    Callback callback2 = this.f5098m;
                    float f2 = this.f;
                    callback2.getSwipeEscapeVelocity(f2);
                    if (fAbs >= f2 && fAbs > Math.abs(xVelocity)) {
                        return i3;
                    }
                }
            }
            float height = this.r.getHeight() * this.f5098m.getSwipeThreshold(viewHolder);
            if ((i & i2) != 0 && Math.abs(this.i) > height) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017c A[PHI: r6 r12
      0x017c: PHI (r6v9 int) = (r6v4 int), (r6v12 int) binds: [B:79:0x019d, B:67:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x017c: PHI (r12v6 int) = (r12v4 int), (r12v8 int) binds: [B:79:0x019d, B:67:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[PHI: r6 r12
      0x01a0: PHI (r6v5 int) = (r6v4 int), (r6v12 int) binds: [B:79:0x019d, B:67:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r12v5 int) = (r12v4 int), (r12v8 int) binds: [B:79:0x019d, B:67:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r29, androidx.recyclerview.widget.RecyclerView.ViewHolder r30) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.LJIIL(int, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        if (this.c != null) {
            LJIIIIZZ(this.b);
            float[] fArr = this.b;
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f5098m.onDraw(canvas, recyclerView, this.c, this.p, this.n, f, f2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        if (this.c != null) {
            LJIIIIZZ(this.b);
            float[] fArr = this.b;
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.f5098m.onDrawOver(canvas, recyclerView, this.c, this.p, this.n, f, f2);
    }

    public final void LJIILIIL(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.d;
        this.h = f;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            this.h = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }

    public final void LJ(int i, int i2, MotionEvent motionEvent) {
        View viewLJII;
        RecyclerView.ViewHolder childViewHolder;
        int absoluteMovementFlags;
        if (this.c != null || i != 2 || this.n == 2 || !this.f5098m.isItemViewSwipeEnabled() || this.r.getScrollState() == 1) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.r.getLayoutManager();
        int i3 = this.l;
        if (i3 != -1) {
            int iFindPointerIndex = motionEvent.findPointerIndex(i3);
            float x = motionEvent.getX(iFindPointerIndex) - this.d;
            float y = motionEvent.getY(iFindPointerIndex) - this.e;
            float fAbs = Math.abs(x);
            float fAbs2 = Math.abs(y);
            float f = this.q;
            if (fAbs < f && fAbs2 < f) {
                return;
            }
            if (fAbs > fAbs2 && layoutManager.canScrollHorizontally()) {
                return;
            }
            if ((fAbs2 > fAbs && layoutManager.canScrollVertically()) || (viewLJII = LJII(motionEvent)) == null || (childViewHolder = this.r.getChildViewHolder(viewLJII)) == null || (absoluteMovementFlags = (this.f5098m.getAbsoluteMovementFlags(this.r, childViewHolder) & 65280) >> 8) == 0) {
                return;
            }
            float x2 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            float f2 = x2 - this.d;
            float f3 = y2 - this.e;
            float fAbs3 = Math.abs(f2);
            float fAbs4 = Math.abs(f3);
            float f4 = this.q;
            if (fAbs3 < f4 && fAbs4 < f4) {
                return;
            }
            if (fAbs3 > fAbs4) {
                if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                    return;
                }
                if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                    return;
                }
            } else {
                if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                    return;
                }
                if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                    return;
                }
            }
            this.i = 0.0f;
            this.h = 0.0f;
            this.l = motionEvent.getPointerId(0);
            LJIIL(1, childViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    public static boolean LJIIIZ(View view, float f, float f2, float f3, float f4) {
        if (f >= f3 && f <= f3 + view.getWidth() && f2 >= f4 && f2 <= f4 + view.getHeight()) {
            return true;
        }
        return false;
    }
}
