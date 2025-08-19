package X;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.03dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC928103dE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ChapterOuterSeekBar b;

    public RunnableC928103dE(boolean z, ChapterOuterSeekBar chapterOuterSeekBar) {
        this.a = z;
        this.b = chapterOuterSeekBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            LinearLayout llChapterContainer = this.b.getLlChapterContainer();
            ViewGroup.LayoutParams layoutParams = this.b.getLlChapterContainer().getLayoutParams();
            layoutParams.height = this.b.getMeasuredHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(llChapterContainer, layoutParams);
            return;
        }
        LinearLayout llChapterContainer2 = this.b.getLlChapterContainer();
        ViewGroup.LayoutParams layoutParams2 = this.b.getLlChapterContainer().getLayoutParams();
        layoutParams2.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(llChapterContainer2, layoutParams2);
    }
}
