package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ZV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06ZV {
    public final int LIZ;
    public final int LIZIZ;

    public C06ZV(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZ = event.findPointerIndex(event.getActionIndex());
        this.LIZIZ = event.getActionIndex();
    }
}
