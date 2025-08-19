package Y;

import com.GlobalProxyLancet;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ARunnableS48S0101000_49 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS48S0101000_49 aRunnableS48S0101000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS48S0101000_49.l0;
        int i = aRunnableS48S0101000_49.i1;
        if (i < ((ArrayList) verticalViewPager.b2).size()) {
            ((ArrayList) verticalViewPager.b2).remove(i);
        }
    }

    public static final void run$1(ARunnableS48S0101000_49 aRunnableS48S0101000_49) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS48S0101000_49.l0;
        int i = aRunnableS48S0101000_49.i1;
        synchronized (markdownShadowNode) {
            markdownShadowNode.r = false;
            if (i >= 0) {
                markdownShadowNode.o = i;
            }
            markdownShadowNode.I = false;
            markdownShadowNode.f8148J = false;
            markdownShadowNode.K = 0L;
            markdownShadowNode.L = 0;
            markdownShadowNode.markDirty();
        }
    }

    public static final void run$2(ARunnableS48S0101000_49 aRunnableS48S0101000_49) {
        AndroidScrollView scrollView = (AndroidScrollView) aRunnableS48S0101000_49.l0;
        int i = aRunnableS48S0101000_49.i1;
        Intrinsics.checkNotNullParameter(scrollView, "$scrollView");
        scrollView.setScrollTo(0, (-i) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(scrollView), true);
    }

    public ARunnableS48S0101000_49(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
