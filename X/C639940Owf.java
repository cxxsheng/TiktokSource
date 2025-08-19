package X;

import com.ss.avframework.utils.AVLog;
import java.util.ArrayList;

/* renamed from: X.0Owf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639940Owf implements InterfaceC639960Owh {
    public final C639860OwX LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final int LIZIZ() {
        int i;
        synchronized (this) {
            i = this.LIZIZ;
        }
        return i;
    }

    public final int LIZJ() {
        int i;
        synchronized (this) {
            i = this.LIZJ;
        }
        return i;
    }

    public C639940Owf(C639860OwX c639860OwX) {
        C639920Owd c639920Owd;
        this.LIZIZ = 44100;
        this.LIZJ = 2;
        this.LIZ = c639860OwX;
        if (c639860OwX != null && (c639920Owd = c639860OwX.g) != null) {
            this.LIZIZ = c639920Owd.LJFF;
            this.LIZJ = c639920Owd.LJI;
        }
    }

    public final void LIZ(InterfaceC639950Owg interfaceC639950Owg) {
        AVLog.d("InteractAudioClientFactory", "Destroy audio client ");
        C639860OwX c639860OwX = this.LIZ;
        synchronized (c639860OwX.j) {
            if (interfaceC639950Owg != null) {
                ((ArrayList) c639860OwX.l).remove(interfaceC639950Owg);
            }
        }
    }
}
