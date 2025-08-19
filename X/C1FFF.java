package X;

import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FFF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFF implements View.OnAttachStateChangeListener {
    public final View a;
    public final Runnable b;
    public boolean c;
    public long d;
    public long e;
    public final Rect f;
    public boolean g;
    public final C1FFG h;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.g = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.g = true;
        ISearchViewCheckShowService iSearchViewCheckShowServiceLJI = SearchViewCheckShowService.LJI();
        Intrinsics.checkNotNull(iSearchViewCheckShowServiceLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService");
        iSearchViewCheckShowServiceLJI.getClass();
        C1FFE c1ffeLJIIIIZZ = SearchViewCheckShowService.LJIIIIZZ(this.a);
        if (c1ffeLJIIIIZZ != null) {
            C1FFF c1fff = c1ffeLJIIIIZZ.b.get(this.a);
            if (c1fff != null) {
                ThreadUtils.LIZ(c1fff.h);
                c1fff.a.removeOnAttachStateChangeListener(c1fff);
            }
            c1ffeLJIIIIZZ.b.put(this.a, this);
        }
        this.d = System.currentTimeMillis();
        ThreadUtils.LIZJ(200L, this.h);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FFG] */
    public C1FFF(View view, Runnable checkShowHelper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(checkShowHelper, "checkShowHelper");
        this.a = view;
        this.b = checkShowHelper;
        this.f = new Rect();
        this.g = true;
        this.h = new Runnable() { // from class: X.1FFG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1FFF c1fff = this.a;
                if (c1fff.e < c1fff.d) {
                    c1fff.e = System.currentTimeMillis();
                    if (c1fff.a.isShown()) {
                        c1fff.f.setEmpty();
                        if (c1fff.a.getGlobalVisibleRect(c1fff.f) && !c1fff.f.isEmpty()) {
                            if (!c1fff.c) {
                                c1fff.c = true;
                                c1fff.b.run();
                                return;
                            }
                            return;
                        }
                    }
                    if (c1fff.c) {
                        c1fff.c = false;
                    }
                    if (c1fff.g) {
                        return;
                    }
                    ISearchViewCheckShowService iSearchViewCheckShowServiceLJI = SearchViewCheckShowService.LJI();
                    Intrinsics.checkNotNull(iSearchViewCheckShowServiceLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService");
                    View view2 = c1fff.a;
                    iSearchViewCheckShowServiceLJI.getClass();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    C1FFE c1ffeLJIIIIZZ = SearchViewCheckShowService.LJIIIIZZ(view2);
                    if (c1ffeLJIIIIZZ == null) {
                        return;
                    }
                    c1ffeLJIIIIZZ.b.remove(view2);
                }
            }
        };
        view.addOnAttachStateChangeListener(this);
    }
}
