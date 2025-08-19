package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873610Y8u {
    public static final /* synthetic */ int LJFF = 0;
    public WeakReference<C873560Y8p> LIZ;
    public Aweme LIZIZ;
    public InterfaceC872110Y3a LIZJ;
    public Integer LIZLLL;
    public boolean LJ;

    public final boolean LIZ(Aweme aweme) {
        Aweme aweme2;
        if (aweme != null && (aweme2 = this.LIZIZ) != null) {
            return Intrinsics.areEqual(aweme2.getAid(), aweme.getAid());
        }
        return false;
    }

    public final void LIZIZ(Aweme aweme, InterfaceC872110Y3a interfaceC872110Y3a, Integer num, C873560Y8p c873560Y8p) {
        C873560Y8p c873560Y8p2;
        InterfaceC872110Y3a interfaceC872110Y3a2;
        if (!Intrinsics.areEqual(this.LIZIZ, aweme) && (interfaceC872110Y3a2 = this.LIZJ) != null) {
            interfaceC872110Y3a2.onDestroy();
        }
        if (aweme != null) {
            new WeakReference(aweme);
        } else {
            aweme = null;
        }
        this.LIZIZ = aweme;
        this.LIZJ = interfaceC872110Y3a;
        this.LIZLLL = num;
        WeakReference<C873560Y8p> weakReference = this.LIZ;
        if (weakReference != null && (c873560Y8p2 = weakReference.get()) != null) {
            c873560Y8p2.q2();
        }
        if (c873560Y8p != null) {
            this.LIZ = new WeakReference<>(c873560Y8p);
        }
    }
}
