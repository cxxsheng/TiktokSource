package X;

import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14JD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14JD {
    public static final C14JE LIZIZ = new C14JE();
    public static C14JD LIZJ;
    public boolean LIZ;

    public final void LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.LIZ) {
            return;
        }
        TTVideoEngine.addTask(String.valueOf(url.hashCode()), String.valueOf(url.hashCode()), url, 104857600L);
    }
}
