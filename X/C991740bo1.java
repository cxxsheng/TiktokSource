package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991740bo1 implements RecyclerView.OnChildAttachStateChangeListener {
    public final /* synthetic */ C991710bny a;

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public C991740bo1(C991710bny c991710bny) {
        this.a = c991710bny;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final C991710bny c991710bny = this.a;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0bnp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!C423901e6.LIZ(c991710bny.LIZIZ.f2771m)) {
                    if (c991710bny.LIZ.isAttachedToWindow()) {
                        OScrollStateHelper oScrollStateHelper = c991710bny.LIZLLL;
                        if (oScrollStateHelper != null) {
                            oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
                        }
                    } else {
                        OScrollStateHelper oScrollStateHelper2 = c991710bny.LIZLLL;
                        if (oScrollStateHelper2 != null) {
                            oScrollStateHelper2.LJ(CardContextState.TriggerReason.LIFECYCLE);
                        }
                    }
                }
                RecyclerView.Adapter adapter = c991710bny.LIZ.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter");
                ((GuessLikeAdapter) adapter).LLLLJI();
            }
        });
    }
}
