package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C357570DtI {
    public final AtomicBoolean LIZ;
    public InterfaceC357590DtK LIZIZ;
    public final GestureDetector LIZJ;

    public C357570DtI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new AtomicBoolean(false);
        this.LIZJ = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0DtJ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.LIZ.get();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                InterfaceC357590DtK interfaceC357590DtK = this.a.LIZIZ;
                if (interfaceC357590DtK != null) {
                    interfaceC357590DtK.LIZ();
                }
                return super.onScroll(motionEvent, e2, f, f2);
            }
        });
    }
}
