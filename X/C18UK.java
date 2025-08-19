package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18UK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18UK {
    public final SplashStateMachine.SplashState LIZ;
    public boolean LIZIZ;
    public InterfaceC21335718Uu LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public Aweme LJI;
    public long LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C18U6 LJIIL;
    public WeakReference<Fragment> LJIILIIL;
    public Aweme LJIILJJIL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashParams:%s", this.LIZ);
    }

    public final boolean LIZ() {
        boolean z;
        String str;
        C18U6 c18u6 = this.LJIIL;
        if (c18u6 != null && (str = c18u6.LIZJ) != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public C18UK(SplashStateMachine.SplashState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18UK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C18UK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
