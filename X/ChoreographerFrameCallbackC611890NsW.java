package X;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0NsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ChoreographerFrameCallbackC611890NsW implements Choreographer.FrameCallback {
    public final /* synthetic */ Function0<Unit> a;

    public ChoreographerFrameCallbackC611890NsW(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a.invoke();
    }
}
