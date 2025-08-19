package X;

import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC767230TwU {
    public View a;
    public boolean b;
    public float c;
    public String d = "?";
    public int e = UserPublishActiveness.INVALID_VALUE;
    public int f = UserPublishActiveness.INVALID_VALUE;
    public int g;
    public boolean h;
    public boolean i;
    public InterfaceC741680SwN j;
    public InterfaceC741680SwN k;
    public Function1<? super InterfaceC741680SwN, Boolean> l;

    public abstract SwipeAnimationImageView LIZ();

    public abstract SurfaceView LIZIZ();

    public abstract TextureView LIZJ();

    public void LJ() {
    }

    public void LJFF(int i) {
    }

    public void LJI() {
    }

    public void LJII(int i) {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public abstract void LJIIJ(InterfaceC741680SwN interfaceC741680SwN);

    public abstract void LJIIJJI(InterfaceC741680SwN interfaceC741680SwN, Function0<Unit> function0);

    public abstract void LJIIL();

    public final boolean LIZLLL(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Function1<? super InterfaceC741680SwN, Boolean> function1 = this.l;
        if (function1 == null || !function1.invoke(pack).booleanValue()) {
            return false;
        }
        return true;
    }
}
