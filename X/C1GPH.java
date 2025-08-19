package X;

import android.view.Choreographer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPH implements Choreographer.FrameCallback {
    public final /* synthetic */ Function1 a;

    public C1GPH(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final /* synthetic */ void doFrame(long j) {
        this.a.invoke(Long.valueOf(j));
    }
}
