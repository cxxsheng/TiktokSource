package X;

import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5U, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5U {
    public InterfaceC694300R5d LIZ;
    public boolean LIZIZ;
    public Function0<Boolean> LIZJ;
    public Function1<? super CameraComponentModel, Integer> LIZLLL;
    public InterfaceC694270R5a LJ;
    public InterfaceC694210R4u LJFF;
    public C0R5N LJI;
    public Function1<? super CameraComponentModel, Boolean> LJII;
    public Function1<? super CameraComponentModel, Boolean> LJIIIIZZ;
    public boolean LJIIIZ;
    public Function0<Boolean> LJIIJ;
    public Function0<Boolean> LJIIJJI;
    public boolean LJIIL;
    public final boolean LJIILIIL;

    public C0R5U() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R5U)) {
            return false;
        }
        C0R5U c0r5u = (C0R5U) obj;
        return Intrinsics.areEqual(this.LIZ, c0r5u.LIZ) && Intrinsics.areEqual((Object) null, (Object) null) && this.LIZIZ == c0r5u.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0r5u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0r5u.LIZLLL) && Intrinsics.areEqual(this.LJ, c0r5u.LJ) && Intrinsics.areEqual(this.LJFF, c0r5u.LJFF) && Intrinsics.areEqual(this.LJI, c0r5u.LJI) && Intrinsics.areEqual(this.LJII, c0r5u.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0r5u.LJIIIIZZ) && this.LJIIIZ == c0r5u.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0r5u.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0r5u.LJIIJJI) && this.LJIIL == c0r5u.LJIIL && this.LJIILIIL == c0r5u.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31 * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        InterfaceC694210R4u interfaceC694210R4u = this.LJFF;
        int iHashCode2 = (iHashCode + (interfaceC694210R4u == null ? 0 : interfaceC694210R4u.hashCode())) * 31;
        C0R5N c0r5n = this.LJI;
        return ((((((((((((((iHashCode2 + (c0r5n != null ? c0r5n.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "Config(maxDurationCalculator=" + this.LIZ + ", recordControlSetting=null, enableAutoRetryRecord=" + this.LIZIZ + ", enableTitan=" + this.LIZJ + ", hardEncodeVerify=" + this.LIZLLL + ", asCameraViewDecorator=" + this.LJ + ", startCommandAudioControlStrategy=" + this.LJFF + ", stopCommandAudioControlStrategy=" + this.LJI + ", enableMicControl=" + this.LJII + ", isForceEnableAudio=" + this.LJIIIIZZ + ", enableMicWithMusicAB=" + this.LJIIIZ + ", updateProgressByVECallback=" + this.LJIIJ + ", enableNoLastRecordFrame=" + this.LJIIJJI + ", enableRecordBtnBeforeCamInit=" + this.LJIIL + ", enableInitBeforeStartMicAndReleaseAfterStopMic=" + this.LJIILIIL + ')';
    }

    public C0R5U(Object obj) {
        final int i = 0;
        InterfaceC694300R5d interfaceC694300R5d = new InterfaceC694300R5d(i) { // from class: X.0R5X
            public final Function1<Boolean, Long> LIZ;

            {
                AFLambdaS353S0000000_1 shootMode = AFLambdaS353S0000000_1.get$arr$(411);
                Intrinsics.checkNotNullParameter(shootMode, "shootMode");
                this.LIZ = shootMode;
            }

            @Override // X.InterfaceC694300R5d
            public final long LIZ(CameraComponentModel context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.LIZ.invoke(Boolean.valueOf(context.x)).longValue() - context.i;
            }
        };
        AFLambdaS314S0000000_16 enableTitan = AFLambdaS314S0000000_16.get$arr$(557);
        AFLambdaS371S0000000_16 hardEncodeVerify = AFLambdaS371S0000000_16.get$arr$(232);
        C0R5Y asCameraViewDecorator = InterfaceC694270R5a.LIZ;
        AFLambdaS371S0000000_16 enableMicControl = AFLambdaS371S0000000_16.get$arr$(233);
        AFLambdaS371S0000000_16 isForceEnableAudio = AFLambdaS371S0000000_16.get$arr$(234);
        AFLambdaS314S0000000_16 updateProgressByVECallback = AFLambdaS314S0000000_16.get$arr$(558);
        AFLambdaS314S0000000_16 enableNoLastRecordFrame = AFLambdaS314S0000000_16.get$arr$(559);
        Intrinsics.checkNotNullParameter(enableTitan, "enableTitan");
        Intrinsics.checkNotNullParameter(hardEncodeVerify, "hardEncodeVerify");
        Intrinsics.checkNotNullParameter(asCameraViewDecorator, "asCameraViewDecorator");
        Intrinsics.checkNotNullParameter(enableMicControl, "enableMicControl");
        Intrinsics.checkNotNullParameter(isForceEnableAudio, "isForceEnableAudio");
        Intrinsics.checkNotNullParameter(updateProgressByVECallback, "updateProgressByVECallback");
        Intrinsics.checkNotNullParameter(enableNoLastRecordFrame, "enableNoLastRecordFrame");
        this.LIZ = interfaceC694300R5d;
        this.LIZIZ = true;
        this.LIZJ = enableTitan;
        this.LIZLLL = hardEncodeVerify;
        this.LJ = asCameraViewDecorator;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = enableMicControl;
        this.LJIIIIZZ = isForceEnableAudio;
        this.LJIIIZ = false;
        this.LJIIJ = updateProgressByVECallback;
        this.LJIIJJI = enableNoLastRecordFrame;
        this.LJIIL = false;
        this.LJIILIIL = false;
    }
}
