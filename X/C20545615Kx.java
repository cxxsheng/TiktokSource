package X;

import android.app.Activity;
import com.bytedance.bpea.basics.Cert;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: X.15Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20545615Kx {
    public final C20545915La LIZ;
    public final String LIZIZ;
    public final Cert LIZJ;
    public C15LU LIZLLL;
    public String LJ;
    public Lambda LJFF;
    public Activity LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public Boolean LJIIIZ;

    public C20545615Kx(C20545915La c20545915La, String enterFrom, Cert cert) {
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(cert, "cert");
        this.LIZ = c20545915La;
        this.LIZIZ = enterFrom;
        this.LIZJ = cert;
        if (c20545915La != null && (bool = c20545915La.LJII) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = C159600cZ.LIZ;
        }
        this.LJIIIIZZ = zBooleanValue;
    }
}
