package X;

import com.bytedance.android.live.core.log.ALogger;

/* renamed from: X.0rWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595730rWC implements InterfaceC1595950rWY {
    public static final C1595730rWC LIZ = new C1595730rWC();

    @Override // X.InterfaceC1595950rWY
    public final void supportDebugInfo() {
    }

    @Override // X.InterfaceC1595950rWY
    public final void LIZ(String str) {
        if (str == null) {
            str = "";
        }
        ALogger.i("LiveRichContentTracer", str);
    }

    @Override // X.InterfaceC1595950rWY
    public final void LIZIZ(String str, Throwable th) {
        ALogger.e("LiveRichContentTracer", str, th);
    }
}
