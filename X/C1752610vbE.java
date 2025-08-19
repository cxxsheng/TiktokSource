package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752610vbE {
    public static C1752620vbF LIZ(AnimatedDrawable2 drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        C1752620vbF c1752620vbF = (C1752620vbF) RipsDslKt.pop(C1752620vbF.LIZJ);
        if (c1752620vbF == null) {
            c1752620vbF = new C1752620vbF();
        }
        c1752620vbF.LIZ = new WeakReference<>(drawable);
        c1752620vbF.LIZIZ = false;
        return c1752620vbF;
    }
}
