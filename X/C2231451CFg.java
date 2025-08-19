package X;

import android.media.session.MediaController;

/* renamed from: X.1CFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231451CFg extends AbstractC2201651AzQ {
    public final Object LIZ;

    @Override // X.AbstractC2201651AzQ
    public final void LIZ() {
        ((MediaController.TransportControls) this.LIZ).pause();
    }

    @Override // X.AbstractC2201651AzQ
    public final void LIZIZ() {
        ((MediaController.TransportControls) this.LIZ).play();
    }

    @Override // X.AbstractC2201651AzQ
    public final void LIZJ() {
        ((MediaController.TransportControls) this.LIZ).skipToNext();
    }

    @Override // X.AbstractC2201651AzQ
    public final void LIZLLL() {
        ((MediaController.TransportControls) this.LIZ).skipToPrevious();
    }

    public C2231451CFg(Object obj) {
        this.LIZ = obj;
    }
}
