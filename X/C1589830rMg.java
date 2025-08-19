package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;

/* renamed from: X.0rMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589830rMg implements InterfaceC1578220r3x {
    public final /* synthetic */ C1589580rMH LIZ;

    public final boolean LIZ() {
        if (this.LIZ.C.h == PublicScreenHeatState.COLD) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ.C.h == PublicScreenHeatState.HOT) {
            return true;
        }
        return false;
    }

    public C1589830rMg(C1589580rMH c1589580rMH) {
        this.LIZ = c1589580rMH;
    }
}
