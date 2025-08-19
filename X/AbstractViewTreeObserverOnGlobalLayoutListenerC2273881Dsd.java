package X;

import android.view.Choreographer;
import android.view.ViewTreeObserver;
import com.ss.android.ugc.aweme.experiment.FeedLongDescCallbackDelayOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd implements ViewTreeObserver.OnGlobalLayoutListener {
    public final String a;

    public abstract void LIZ(String str);

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (((Boolean) FeedLongDescCallbackDelayOpt.LIZ.getValue()).booleanValue()) {
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            if (C2272091Dpk.LIZIZ(choreographer, new Runnable() { // from class: X.1Dse
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd abstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd = this.a;
                    abstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd.LIZ(abstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd.a);
                }
            })) {
                return;
            }
        }
        LIZ(this.a);
    }

    public AbstractViewTreeObserverOnGlobalLayoutListenerC2273881Dsd(String str) {
        this.a = str;
    }
}
