package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387051IPs {
    public final C2387041IPr LIZ;
    public final ParentPullDownView LIZIZ;
    public final C1IQ3 LIZJ;
    public final ParentViewScrollStateContext LIZLLL;
    public final ArrayList<C1IQF> LJ;
    public C1IQ7 LJFF;

    public final void LIZ() {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        boolean z;
        C1IQ7 c1iq7;
        C1IQ7 c1iq72;
        int pullDownHeight = this.LIZIZ.getPullDownHeight();
        if (pullDownHeight > 0) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = -pullDownHeight;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZ);
        }
        ParentViewScrollStateContext parentViewScrollStateContext = this.LIZLLL;
        parentViewScrollStateContext.LJIILJJIL = parentViewScrollStateContext.LJIILL;
        parentViewScrollStateContext.LJIILL = System.currentTimeMillis();
        ParentViewScrollStateContext parentViewScrollStateContext2 = this.LIZLLL;
        parentViewScrollStateContext2.LJIILLIIL = parentViewScrollStateContext2.LJIIZILJ;
        parentViewScrollStateContext2.LJIIZILJ = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        long jLIZ = parentViewScrollStateContext2.LIZ();
        ParentViewScrollStateContext parentViewScrollStateContext3 = this.LIZLLL;
        if (parentViewScrollStateContext3.LJIJ != 0 && !parentViewScrollStateContext3.LJI) {
            z = true;
        } else {
            z = false;
        }
        if (z && jLIZ < 0 && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= 0 && (c1iq72 = this.LJFF) != null) {
            c1iq72.LIZ(parentViewScrollStateContext3.LIZ());
        }
        ParentViewScrollStateContext parentViewScrollStateContext4 = this.LIZLLL;
        if (parentViewScrollStateContext4.LJIJ != 0 && !parentViewScrollStateContext4.LJI && jLIZ > 0 && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= this.LIZJ.N8() && (c1iq7 = this.LJFF) != null) {
            c1iq7.LIZIZ(this.LIZLLL.LIZ());
        }
        Iterator<C1IQF> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyScrollChanged, actual scroll=[");
        sb.append(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        sb.append(']');
        C1FY6.LIZ("NS_ParentScrollHelper", StringBuilderCache.release(sb));
    }

    public C2387051IPs(C1IQ3 parentINestedScrollProvider, C2387041IPr parentNestedScrollView, ParentViewScrollStateContext scrollStateContext, ParentPullDownView pullDownView) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(pullDownView, "pullDownView");
        Intrinsics.checkNotNullParameter(parentINestedScrollProvider, "parentINestedScrollProvider");
        Intrinsics.checkNotNullParameter(scrollStateContext, "scrollStateContext");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = pullDownView;
        this.LIZJ = parentINestedScrollProvider;
        this.LIZLLL = scrollStateContext;
        this.LJ = new ArrayList<>();
        pullDownView.setHeightChangedListener(new C1FY5() { // from class: X.1IQ6
            @Override // X.C1FY5
            public final void LIZ() {
                this.LIZ.LIZ();
            }
        });
    }
}
