package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1228500hxt implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final SearchTouchDelegate.MoveType h;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ SearchTouchDelegate k;

    @Override // java.lang.Runnable
    public final void run() {
        TouchDelegate touchDelegate;
        C1228510hxu c1228510hxu;
        View view;
        this.k.LJFF.run();
        Rect rect = this.k.LIZJ;
        rect.left = -this.c;
        rect.top = -this.d;
        C881360Yb5 c881360Yb5 = new C881360Yb5(50);
        View view2 = this.a;
        while (c881360Yb5.LIZ() && !Intrinsics.areEqual(view2, this.b)) {
            Object parent = view2.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null) {
                this.k.LIZJ.left += view2.getLeft() + view.getScrollX();
                this.k.LIZJ.top += view2.getTop() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
                view2 = view;
            } else {
                return;
            }
        }
        Rect rect2 = this.k.LIZJ;
        rect2.right = rect2.left + this.c + this.a.getWidth() + this.e;
        Rect rect3 = this.k.LIZJ;
        rect3.bottom = rect3.top + this.d + this.a.getHeight() + this.f;
        SearchTouchDelegate searchTouchDelegate = this.k;
        searchTouchDelegate.LIZIZ = this.b;
        if (this.h != SearchTouchDelegate.MoveType.NO_MOVE) {
            final Rect rect4 = new Rect(this.k.LIZJ);
            rect4.left += this.c;
            rect4.right -= this.e;
            rect4.top += this.d;
            rect4.bottom -= this.f;
            final Rect rect5 = this.k.LIZJ;
            final View view3 = this.a;
            final View view4 = this.b;
            final String str = this.g;
            final SearchTouchDelegate.MoveType moveType = this.h;
            touchDelegate = new TouchDelegate(rect5, view3, view4, str, rect4, moveType) { // from class: X.0hxq
                public final Rect LIZ;
                public final View LIZIZ;
                public final View LIZJ;
                public final String LIZLLL;
                public final Rect LJ;
                public final SearchTouchDelegate.MoveType LJFF;
                public final float LJI;
                public final float LJII;
                public boolean LJIIIIZZ;
                public final int LJIIIZ;
                public float LJIIJ;
                public float LJIIJJI;
                public boolean LJIIL;
                public boolean LJIILIIL;
                public boolean LJIILJJIL;

                /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
                
                    if (r1 != 6) goto L12;
                 */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(android.view.MotionEvent r12) {
                    /*
                        Method dump skipped, instructions count: 245
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1228470hxq.LIZ(android.view.MotionEvent):boolean");
                }

                @Override // android.view.TouchDelegate
                public final boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    try {
                        if (!this.LIZIZ.isShown() && SettingsManager.getInstance().getBooleanValue("search_touch_delegate_optimize_settings", true)) {
                            return false;
                        }
                        return LIZ(event);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea164", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = new StringBuilder("tag=[" + this.LIZLLL + "], bounds=" + this.LIZ.toShortString() + ", here list part of the view stacks:");
                        C881360Yb5 c881360Yb52 = new C881360Yb5(50);
                        View view5 = this.LIZIZ;
                        while (true) {
                            if (!c881360Yb52.LIZ()) {
                                break;
                            }
                            if (!Intrinsics.areEqual(view5, this.LIZJ)) {
                                sb.append("\n" + view5.getClass().getName() + " position=[" + view5.getLeft() + ',' + view5.getTop() + ',' + view5.getRight() + ',' + view5.getBottom() + "] scroll=[" + view5.getScrollX() + ',' + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view5) + ']');
                                try {
                                    sb.append(" resId = ");
                                    Lazy lazy = SearchTools.LIZ;
                                    sb.append(SearchTools.LIZIZ().getResources().getResourceName(view5.getId()));
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ut.sea164", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                                    sb.append(th2.getMessage());
                                }
                                Object parent2 = view5.getParent();
                                if (!(parent2 instanceof View) || (view5 = (View) parent2) == null) {
                                    break;
                                }
                            } else {
                                sb.append("\nEnd with delegateView ".concat(view5.getClass().getName()));
                                break;
                            }
                        }
                        throw new RuntimeException(sb.toString(), th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(rect5, view3);
                    Intrinsics.checkNotNullParameter(rect5, "bounds");
                    Intrinsics.checkNotNullParameter(view3, "delegateView");
                    Intrinsics.checkNotNullParameter(view4, "parentView");
                    Intrinsics.checkNotNullParameter(rect4, "originRect");
                    Intrinsics.checkNotNullParameter(moveType, "moveType");
                    this.LIZ = rect5;
                    this.LIZIZ = view3;
                    this.LIZJ = view4;
                    this.LIZLLL = str;
                    this.LJ = rect4;
                    this.LJFF = moveType;
                    this.LJI = (rect4.right - rect4.left) / (rect5.right - rect5.left);
                    this.LJII = (rect4.bottom - rect4.top) / (rect5.bottom - rect5.top);
                    this.LJIIIZ = ViewConfiguration.get(view3.getContext()).getScaledTouchSlop();
                    this.LJIILJJIL = true;
                }
            };
        } else {
            final Rect rect6 = this.k.LIZJ;
            final View view5 = this.a;
            final View view6 = this.b;
            final String str2 = this.g;
            touchDelegate = new TouchDelegate(rect6, view5, view6, str2) { // from class: X.0hxr
                public final Rect LIZ;
                public final View LIZIZ;
                public final View LIZJ;
                public final String LIZLLL;

                @Override // android.view.TouchDelegate
                public final boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    try {
                        if (!this.LIZIZ.isShown() && SettingsManager.getInstance().getBooleanValue("search_touch_delegate_optimize_settings", true)) {
                            return false;
                        }
                        return super.onTouchEvent(event);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea123", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = new StringBuilder("tag=[" + this.LIZLLL + "], bounds=" + this.LIZ.toShortString() + ", here list part of the view stacks:");
                        C881360Yb5 c881360Yb52 = new C881360Yb5(50);
                        View view7 = this.LIZIZ;
                        while (true) {
                            if (!c881360Yb52.LIZ()) {
                                break;
                            }
                            if (!Intrinsics.areEqual(view7, this.LIZJ)) {
                                sb.append("\n" + view7.getClass().getName() + " position=[" + view7.getLeft() + ',' + view7.getTop() + ',' + view7.getRight() + ',' + view7.getBottom() + "] scroll=[" + view7.getScrollX() + ',' + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view7) + ']');
                                try {
                                    sb.append(" resId = ");
                                    Lazy lazy = SearchTools.LIZ;
                                    sb.append(SearchTools.LIZIZ().getResources().getResourceName(view7.getId()));
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ut.sea123", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                                    sb.append(th2.getMessage());
                                }
                                Object parent2 = view7.getParent();
                                if (!(parent2 instanceof View) || (view7 = (View) parent2) == null) {
                                    break;
                                }
                            } else {
                                sb.append("\nEnd with delegateView ".concat(view7.getClass().getName()));
                                break;
                            }
                        }
                        throw new RuntimeException(sb.toString(), th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(rect6, view5);
                    Intrinsics.checkNotNullParameter(rect6, "bounds");
                    Intrinsics.checkNotNullParameter(view5, "delegateView");
                    Intrinsics.checkNotNullParameter(view6, "parentView");
                    this.LIZ = rect6;
                    this.LIZIZ = view5;
                    this.LIZJ = view6;
                    this.LIZLLL = str2;
                }
            };
        }
        searchTouchDelegate.LIZ = touchDelegate;
        TouchDelegate touchDelegate2 = this.k.LIZ;
        if (touchDelegate2 != null) {
            if (this.j) {
                View view7 = this.b;
                TouchDelegate touchDelegate3 = view7.getTouchDelegate();
                if (!(touchDelegate3 instanceof C1228510hxu) || (c1228510hxu = (C1228510hxu) touchDelegate3) == null) {
                    c1228510hxu = new C1228510hxu(view7);
                    view7.setTouchDelegate(c1228510hxu);
                }
                if (this.i) {
                    if (!c1228510hxu.LIZIZ.contains(touchDelegate2)) {
                        c1228510hxu.LIZIZ.add(touchDelegate2);
                        return;
                    }
                    return;
                } else {
                    if (c1228510hxu.LIZ.contains(touchDelegate2)) {
                        return;
                    }
                    c1228510hxu.LIZ.add(touchDelegate2);
                    return;
                }
            }
            this.b.setTouchDelegate(touchDelegate2);
        }
    }

    public RunnableC1228500hxt(SearchTouchDelegate searchTouchDelegate, View delegateView, View parentView, int i, int i2, int i3, int i4, String str, SearchTouchDelegate.MoveType moveType, boolean z, boolean z2, int i5) {
        str = (i5 & 64) != 0 ? null : str;
        moveType = (i5 & 128) != 0 ? SearchTouchDelegate.MoveType.NO_MOVE : moveType;
        z = (i5 & 256) != 0 ? false : z;
        z2 = (i5 & 512) != 0 ? true : z2;
        Intrinsics.checkNotNullParameter(delegateView, "delegateView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(moveType, "moveType");
        this.k = searchTouchDelegate;
        this.a = delegateView;
        this.b = parentView;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = str;
        this.h = moveType;
        this.i = z;
        this.j = z2;
    }
}
