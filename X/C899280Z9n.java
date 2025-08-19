package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ug.Log;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899280Z9n extends BaseModule {
    public InterfaceC891850Ys0<C898510Z6o> d;
    public C0Z4H<C898510Z6o> e;
    public InterfaceC899320Z9r f;
    public InterfaceC879560YVr g;
    public DiggLayout h;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        Log.d("OriginalDoubleTapLike", "onDetach");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Log.d("OriginalDoubleTapLike", "onAttach");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 == null) {
            return;
        }
        this.d = interfaceC891850Ys0;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0ZHW)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if ((next2 instanceof C0ZHW) && next2 != null) {
            Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof C0Z4H)) {
                next3 = null;
            }
            this.e = (C0Z4H) next3;
            Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next4 = it4.next();
                    if (next4 instanceof InterfaceC899320Z9r) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof InterfaceC899320Z9r)) {
                next4 = null;
            }
            this.f = (InterfaceC899320Z9r) next4;
            Iterator<T> it5 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it5.hasNext()) {
                    next5 = it5.next();
                    if (next5 instanceof InterfaceC879560YVr) {
                        break;
                    }
                } else {
                    next5 = null;
                    break;
                }
            }
            if (next5 instanceof InterfaceC879560YVr) {
                obj = next5;
            }
            this.g = (InterfaceC879560YVr) obj;
            this.h = (DiggLayout) moduleContext.LIZJ.findViewById(R.id.ace);
            C0Z4H<C898510Z6o> c0z4h = this.e;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 325));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Z9o] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        final RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        Log.d("OriginalDoubleTapLike", "onViewCreated");
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.d;
        View viewLJJIJL = null;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        }
        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
            final ?? r1 = new InterfaceC899310Z9q() { // from class: X.0Z9o
                @Override // X.InterfaceC899310Z9q
                public final void LIZ() {
                }

                /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
                
                    if (r10 < r2.intValue()) goto L6;
                 */
                @Override // X.InterfaceC899310Z9q
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(android.view.View r7, float r8, float r9, int r10) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        X.0Z9n r5 = r6.LIZ
                        r5.getClass()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "shouldDigg pos="
                        r1.append(r0)
                        r1.append(r10)
                        java.lang.String r0 = " view="
                        r1.append(r0)
                        r1.append(r7)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r4 = "OriginalDoubleTapLike"
                        com.bytedance.android.ug.Log.d(r4, r0)
                        X.0YVr r0 = r5.g
                        r3 = 1
                        if (r0 == 0) goto L46
                        boolean r0 = r0.LJZI()
                        if (r0 != 0) goto L46
                    L32:
                        java.lang.String r0 = "onDoubleTapDigg should digg"
                        com.bytedance.android.ug.Log.d(r4, r0)
                        X.0Z9r r0 = r5.f
                        if (r0 == 0) goto L3e
                        r0.y0(r3, r3)
                    L3e:
                        com.ss.android.ugc.aweme.common.widget.DiggLayout r0 = r5.h
                        if (r0 == 0) goto L45
                        r0.LIZIZ(r8, r9)
                    L45:
                        return
                    L46:
                        X.0YVr r0 = r5.g
                        if (r0 == 0) goto L32
                        java.lang.Integer r2 = r0.LJLIIL()
                        if (r2 == 0) goto L32
                        int r1 = r2.intValue()
                        r0 = -1
                        if (r1 == r0) goto L32
                        if (r10 != r0) goto L64
                        java.lang.String r0 = "shouldDigg pos is -1"
                        com.bytedance.android.ug.Log.e(r4, r0)
                    L5e:
                        java.lang.String r0 = "onDoubleTapDigg should not digg"
                        com.bytedance.android.ug.Log.d(r4, r0)
                        return
                    L64:
                        int r0 = r2.intValue()
                        if (r10 >= r0) goto L5e
                        goto L32
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C899290Z9o.LIZIZ(android.view.View, float, float, int):void");
                }
            };
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener(recyclerView, r1) { // from class: X.0Z9p
                public static final /* synthetic */ int j = 0;
                public final InterfaceC899310Z9q a;
                public float b;
                public float c;
                public final int d;
                public final int e;
                public boolean f;
                public boolean g;
                public MotionEvent h;
                public MotionEvent i;

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                    if (z) {
                        this.f = false;
                        MotionEvent motionEvent = this.i;
                        if (motionEvent != null) {
                            motionEvent.recycle();
                        }
                        this.i = null;
                        MotionEvent motionEvent2 = this.h;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.h = null;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(r1, "callback");
                    this.a = r1;
                    Context context = recyclerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
                    int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
                    this.d = scaledTouchSlop * scaledTouchSlop;
                    this.e = scaledDoubleTapSlop * scaledDoubleTapSlop;
                }

                /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
                
                    if (r1 != 3) goto L10;
                 */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView r9, android.view.MotionEvent r10) {
                    /*
                        Method dump skipped, instructions count: 242
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C899300Z9p.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
                }
            });
        } else {
            Log.e("OriginalDoubleTapLike", "onViewCreated recyclerView is null");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        Log.d("OriginalDoubleTapLike", "onCreateView");
    }
}
