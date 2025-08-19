package X;

import android.os.Trace;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6I, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6I {
    public static final Painter LIZ(C389280F7z resource, C0F5S c0f5s) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        c0f5s.LJIILJJIL(357952552);
        Trace.beginSection("composeResource.painterResource");
        try {
            Painter painterLIZ = C0FPP.LIZ(resource.LIZ, c0f5s);
            Trace.endSection();
            c0f5s.LJJIJIIJI();
            return painterLIZ;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
