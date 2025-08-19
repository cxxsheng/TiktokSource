package androidx.compose.foundation.lazy.layout;

import X.C371070EZy;
import X.C373210EdQ;
import X.C385960Exz;
import X.C386500Eyr;
import X.C386670Ez8;
import X.C387380F0r;
import X.C388910F6o;
import X.InterfaceC386160EyJ;
import X.InterfaceC389360F8h;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class LazyLayoutAnimation {
    public static final long LJIIL = C371070EZy.LIZ(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    public final CoroutineScope LIZ;
    public InterfaceC386160EyJ<Float> LIZIZ;
    public InterfaceC386160EyJ<C387380F0r> LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public long LJFF;
    public final Animatable<C387380F0r, C386500Eyr> LJI;
    public final Animatable<Float, C373210EdQ> LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;
    public final ParcelableSnapshotMutableFloatState LJIIIZ;
    public final Function1<InterfaceC389360F8h, Unit> LJIIJ;
    public long LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    public final void LIZJ() {
        if (!LIZLLL()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new LazyLayoutAnimation$cancelPlacementAnimation$1(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        InterfaceC386160EyJ<Float> interfaceC386160EyJ = this.LIZIZ;
        if (!((Boolean) this.LJ.getValue()).booleanValue() && interfaceC386160EyJ != null) {
            this.LJ.setValue(Boolean.TRUE);
            this.LJIIIZ.LJII(0.0f);
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new LazyLayoutAnimation$animateAppearance$1(this, interfaceC386160EyJ, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        if (LIZLLL()) {
            this.LIZLLL.setValue(Boolean.FALSE);
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new LazyLayoutAnimation$stopAnimations$1(this, null), 3, null);
        }
        if (((Boolean) this.LJ.getValue()).booleanValue()) {
            this.LJ.setValue(Boolean.FALSE);
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new LazyLayoutAnimation$stopAnimations$2(this, null), 3, null);
        }
        LJ(C387380F0r.LIZIZ);
        this.LJFF = LJIIL;
        this.LJIIIZ.LJII(1.0f);
    }

    public final void LJ(long j) {
        this.LJIIIIZZ.setValue(new C387380F0r(j));
    }

    public LazyLayoutAnimation(CoroutineScope coroutineScope) {
        this.LIZ = coroutineScope;
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        long j = LJIIL;
        this.LJFF = j;
        long j2 = C387380F0r.LIZIZ;
        Object obj = null;
        int i = 12;
        this.LJI = new Animatable<>(new C387380F0r(j2), VectorConvertersKt.LJI, obj, i);
        this.LJII = new Animatable<>(Float.valueOf(1.0f), VectorConvertersKt.LIZ, obj, i);
        C387380F0r c387380F0r = new C387380F0r(j2);
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(c387380F0r, C385960Exz.LIZ);
        this.LJIIIZ = C386670Ez8.LIZ(1.0f);
        this.LJIIJ = new ALambdaS892S0100000_8(this, 26);
        this.LJIIJJI = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(long j) {
        InterfaceC386160EyJ<C387380F0r> interfaceC386160EyJ = this.LIZJ;
        if (interfaceC386160EyJ == null) {
            return;
        }
        long j2 = ((C387380F0r) this.LJIIIIZZ.getValue()).LIZ;
        long jLIZ = C371070EZy.LIZ(((int) (j2 >> 32)) - ((int) (j >> 32)), C387380F0r.LIZJ(j2) - C387380F0r.LIZJ(j));
        LJ(jLIZ);
        this.LIZLLL.setValue(Boolean.TRUE);
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new LazyLayoutAnimation$animatePlacementDelta$1(this, interfaceC386160EyJ, jLIZ, null), 3, null);
    }
}
