package X;

import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelRefreshStyleOpt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1B6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203631B6g extends C1B6Z {
    public C2203671B6k b;
    public int c;
    public boolean d;
    public Function0<Unit> e;

    public final void LJJIFFI() {
        View view;
        if (this.d) {
            return;
        }
        this.c = 0;
        C2203671B6k c2203671B6k = this.b;
        if (c2203671B6k != null && (view = c2203671B6k.LIZ) != null) {
            view.setTranslationY(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2203631B6g(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203631B6g.LJJ(boolean):void");
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) throws Throwable {
        C2Feed c2FeedLIZLLL;
        SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3V.class), new ALambdaS930S0100000_46(this, 576));
        C2Feed c2FeedLIZLLL2 = LIZLLL();
        if (c2FeedLIZLLL2 != null && (recyclerView = c2FeedLIZLLL2.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS32S0100000_46(this, 10));
        }
        if (MLChannelRefreshStyleOpt.LIZ() && (c2FeedLIZLLL = LIZLLL()) != null && (smartRefreshLayout = c2FeedLIZLLL.f) != null) {
            smartRefreshLayout.P0 = new C2386209Gn() { // from class: X.1B6h
                @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
                public final void LJIIL(boolean z) {
                    if (z) {
                        Function0<Unit> function0 = this.a.e;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.a.e = null;
                    }
                }

                @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
                public final void LJIIIZ(int i) {
                    View view2;
                    SmartRefreshLayout smartRefreshLayout2;
                    boolean z;
                    View view3;
                    C2Feed c2FeedLIZLLL3;
                    RecyclerView recyclerView2;
                    C2203631B6g c2203631B6g = this.a;
                    C2203671B6k c2203671B6k = c2203631B6g.b;
                    if (c2203671B6k != null && (view2 = c2203671B6k.LIZ) != null) {
                        ViewParent parent = view2.getParent();
                        C2Feed c2FeedLIZLLL4 = c2203631B6g.LIZLLL();
                        if (c2FeedLIZLLL4 != null) {
                            smartRefreshLayout2 = c2FeedLIZLLL4.f;
                        } else {
                            smartRefreshLayout2 = null;
                        }
                        if (Intrinsics.areEqual(parent, smartRefreshLayout2)) {
                            C2203631B6g c2203631B6g2 = this.a;
                            if (i != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c2203631B6g2.d = z;
                            if (i == 0) {
                                if (c2203631B6g2.c != 0 && (c2FeedLIZLLL3 = c2203631B6g2.LIZLLL()) != null && (recyclerView2 = c2FeedLIZLLL3.getRecyclerView()) != null && recyclerView2.computeVerticalScrollOffset() == 0) {
                                    this.a.LJJIFFI();
                                    return;
                                }
                                return;
                            }
                            c2203631B6g2.c = i;
                            C2203671B6k c2203671B6k2 = c2203631B6g2.b;
                            if (c2203671B6k2 != null && (view3 = c2203671B6k2.LIZ) != null) {
                                view3.setTranslationY(i);
                            }
                        }
                    }
                }
            };
        }
        LJJ(true);
    }
}
