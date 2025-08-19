package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C360540Dy5 {
    public final AtomicBoolean LIZ;
    public final GestureDetector LIZIZ;

    public C360540Dy5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new AtomicBoolean(false);
        this.LIZIZ = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0Dy6
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.LIZ.get();
            }
        });
    }
}
