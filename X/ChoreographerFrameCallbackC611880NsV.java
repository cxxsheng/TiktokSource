package X;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0NsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ChoreographerFrameCallbackC611880NsV implements Choreographer.FrameCallback {
    public final /* synthetic */ Function0<Unit> a;

    public ChoreographerFrameCallbackC611880NsV(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a.invoke();
    }
}
