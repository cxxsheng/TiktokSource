package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0CrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330910CrO extends RecyclerView implements InterfaceC331080Crf {
    public final InterfaceC330420Cqb a;
    public final C330900CrN b;
    public boolean c;
    public boolean d;
    public float e;
    public PagerSnapHelper f;
    public final int g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public BgDecorLayer l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f1473m;

    public final InterfaceC330420Cqb getHeadAbility() {
        return this.a;
    }

    public final PagerSnapHelper getPagerSnapHelper() {
        return this.f;
    }

    public final void setPagerSnapHelper(PagerSnapHelper pagerSnapHelper) {
        this.f = pagerSnapHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        BgDecorLayer bgDecorLayer = this.l;
        if (bgDecorLayer != null) {
            bgDecorLayer.LIZLLL(c);
        }
    }

    @Override // X.InterfaceC331080Crf
    public final boolean LJIILJJIL(MotionEvent motionEvent) {
        if (!this.i || motionEvent == null || motionEvent.getAction() != 2 || !LJIJJLI(motionEvent)) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI(MotionEvent motionEvent) {
        if (Math.abs(this.k - motionEvent.getY()) < Math.abs(this.j - motionEvent.getX()) * 1.2d) {
            return true;
        }
        return false;
    }

    public final boolean LJJ(boolean z) {
        int iFindLastVisibleItemPosition;
        RecyclerView.Adapter adapter;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            if (z) {
                iFindLastVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            }
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        if (iFindLastVisibleItemPosition < 0 || (adapter = getAdapter()) == null || adapter.getItemViewType(iFindLastVisibleItemPosition) != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.con.HeadRecyclerView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_container_HeadRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        LinearLayoutManager linearLayoutManager;
        int iFindLastCompletelyVisibleItemPosition;
        RecyclerView.Adapter adapter;
        Integer numValueOf = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                if (numValueOf.intValue() == 2) {
                    if (this.c && this.e - motionEvent.getX() > this.g) {
                        if (!this.h) {
                            requestDisallowInterceptTouchEvent(true);
                        }
                        this.h = true;
                    }
                } else if (numValueOf.intValue() == 0) {
                    this.i = true;
                    this.h = false;
                    this.c = false;
                    this.d = false;
                    this.e = motionEvent.getX();
                    if (this.a.isExpanded()) {
                        if (LJJ(true)) {
                            this.c = true;
                        }
                    } else {
                        RecyclerView.LayoutManager layoutManager = getLayoutManager();
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition()) >= 0 && (adapter = getAdapter()) != null && iFindLastCompletelyVisibleItemPosition == adapter.getItemCount() - 1) {
                            this.d = true;
                        }
                    }
                }
            } else {
                this.i = false;
                if (this.a.isExpanded()) {
                    if (this.c && this.h && motionEvent.getX() < this.e) {
                        this.a.r7().LJIILL();
                        RecyclerView.Adapter adapter2 = getAdapter();
                        if (adapter2 != null) {
                            Integer numValueOf2 = Integer.valueOf(adapter2.getItemCount());
                            if (numValueOf2.intValue() >= 2) {
                                int iIntValue = numValueOf2.intValue();
                                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cra
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PagerSnapHelper pagerSnapHelper = this.a.getPagerSnapHelper();
                                        if (pagerSnapHelper != null) {
                                            pagerSnapHelper.attachToRecyclerView(this.a);
                                        }
                                    }
                                });
                                scrollToPosition(iIntValue - 2);
                            }
                        }
                    }
                } else if (this.d && motionEvent.getX() < this.e) {
                    this.a.r7().LJIILJJIL();
                }
            }
        }
        if (!this.h && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zOnInterceptTouchEvent = false;
        if (motionEvent != null && motionEvent.getAction() == 2 && this.f1473m == null && Math.abs(this.e - motionEvent.getX()) > this.g) {
            this.f1473m = Boolean.TRUE;
        }
        if (Intrinsics.areEqual(this.f1473m, Boolean.TRUE)) {
            this.f1473m = Boolean.FALSE;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.f1473m = null;
                    this.j = motionEvent.getX();
                    this.k = motionEvent.getY();
                } else if (numValueOf.intValue() == 2 && getScrollState() != 1 && LJIJJLI(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.con.HeadRecyclerView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_container_HeadRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float x;
        int iIntValue;
        C330920CrP c330920CrP;
        Integer num;
        int size = View.MeasureSpec.getSize(i);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        if (C335350CyY.LIZ()) {
            C330900CrN c330900CrN = this.b;
            Integer num2 = c330900CrN.LJIIIZ;
            if (num2 != null && size == num2.intValue()) {
                z = false;
            } else {
                z = true;
            }
            c330900CrN.LJIIIZ = Integer.valueOf(size);
            if (c330900CrN.LIZIZ.lK() && (c330920CrP = c330900CrN.LIZLLL) != null && (num = c330920CrP.LJIIIIZZ) != null) {
                iIntValue = num.intValue();
            } else {
                Integer numValueOf = c330900CrN.LJ;
                if (numValueOf == null) {
                    int iBG = c330900CrN.LIZIZ.bG();
                    c330900CrN.LJFF = iBG;
                    int iLJIIJ = (int) C330900CrN.LJIIJ(c330900CrN, iBG, null, null, null, 14);
                    c330900CrN.LJ = Integer.valueOf(iLJIIJ);
                    numValueOf = Integer.valueOf(iLJIIJ);
                } else if (z) {
                    int i3 = c330900CrN.LJFF;
                    View view = c330900CrN.LJII;
                    if (view != null) {
                        x = view.getX();
                    } else {
                        x = 0.0f;
                    }
                    numValueOf = Integer.valueOf(c330900CrN.LIZ(x, i3, Integer.valueOf(size)));
                }
                c330900CrN.LJ = numValueOf;
                iIntValue = numValueOf.intValue();
            }
            i2 = View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824);
        } else if (this.a.LJII()) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) ((size / 3) * 4.0f), 1073741824);
        } else if (!this.b.LJIILL()) {
            i2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        super.onMeasure(iMakeMeasureSpec, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330910CrO(Context context, InterfaceC330420Cqb headAbility, C330900CrN sizeHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        this.a = headAbility;
        this.b = sizeHelper;
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        setOverScrollMode(2);
    }
}
