package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0L0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC540250L0q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AIEmojiComposeActivity a;

    public RunnableC540250L0q(AIEmojiComposeActivity aIEmojiComposeActivity) {
        this.a = aIEmojiComposeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a.i;
        if (view != null) {
            UtilityKotlinExtentionsKt.setVisibilityGone(view);
        }
        DmtStatusView dmtStatusView = this.a.h;
        if (dmtStatusView != null) {
            UtilityKotlinExtentionsKt.setVisibilityGone(dmtStatusView);
        }
    }
}
