package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2261221DVt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CutMusicScrollTrimView a;

    public RunnableC2261221DVt(CutMusicScrollTrimView cutMusicScrollTrimView) {
        this.a = cutMusicScrollTrimView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CutMusicScrollTrimView cutMusicScrollTrimView = this.a;
        TextView textView = cutMusicScrollTrimView.o;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftBubble");
            textView = null;
        }
        cutMusicScrollTrimView.L1(textView);
        CutMusicScrollTrimView cutMusicScrollTrimView2 = this.a;
        TextView textView3 = cutMusicScrollTrimView2.p;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightBubble");
        } else {
            textView2 = textView3;
        }
        cutMusicScrollTrimView2.L1(textView2);
    }
}
