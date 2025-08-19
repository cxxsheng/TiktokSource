package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEFocusSettings;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704040Rcl implements VEFocusSettings.IVEFocusCallback {
    public final WeakReference<HandlerC285110Azi> LIZ;
    public final C694510R5y<Pair<Integer, Integer>> LIZIZ;

    public C704040Rcl(WeakReference<HandlerC285110Azi> handlerRef, C694510R5y<Pair<Integer, Integer>> focusFinishEvent) {
        Intrinsics.checkNotNullParameter(handlerRef, "handlerRef");
        Intrinsics.checkNotNullParameter(focusFinishEvent, "focusFinishEvent");
        this.LIZ = handlerRef;
        this.LIZIZ = focusFinishEvent;
    }

    @Override // com.ss.android.vesdk.VEFocusSettings.IVEFocusCallback
    public final void LIZ(final int i, final int i2) {
        HandlerC285110Azi handlerC285110Azi = this.LIZ.get();
        if (handlerC285110Azi != null) {
            handlerC285110Azi.post(new Runnable() { // from class: X.0Rcr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ.LJI(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
                }
            });
        }
    }
}
