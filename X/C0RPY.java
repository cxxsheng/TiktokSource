package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RPY {
    public Function0<? extends CreationData> LIZ;
    public C689040Qtf<Boolean> LIZIZ;
    public final boolean LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function1<? super String, String> LJ;
    public final InterfaceC699930RQu LJFF;
    public final Function2<? super Effect, ? super Boolean, Unit> LJI;
    public final C0G77 LJII;
    public final Function0<? extends C0G8A> LJIIIIZZ;
    public final Handler LJIIIZ;
    public final C1HRU LJIIJ;
    public final boolean LJIIJJI;
    public final C0RFN LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;

    public C0RPY() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RPY)) {
            return false;
        }
        C0RPY c0rpy = (C0RPY) obj;
        return Intrinsics.areEqual(this.LIZ, c0rpy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rpy.LIZIZ) && this.LIZJ == c0rpy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0rpy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rpy.LJ) && Intrinsics.areEqual(this.LJFF, c0rpy.LJFF) && Intrinsics.areEqual(this.LJI, c0rpy.LJI) && Intrinsics.areEqual(this.LJII, c0rpy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rpy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0rpy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0rpy.LJIIJ) && this.LJIIJJI == c0rpy.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c0rpy.LJIIL) && this.LJIILIIL == c0rpy.LJIILIIL && this.LJIILJJIL == c0rpy.LJIILJJIL;
    }

    public final int hashCode() {
        Function0<? extends CreationData> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        C689040Qtf<Boolean> c689040Qtf = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c689040Qtf == null ? 0 : c689040Qtf.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Function0<Boolean> function02 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function1<? super String, String> function1 = this.LJ;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        InterfaceC699930RQu interfaceC699930RQu = this.LJFF;
        int iHashCode5 = (iHashCode4 + (interfaceC699930RQu == null ? 0 : interfaceC699930RQu.hashCode())) * 31;
        Function2<? super Effect, ? super Boolean, Unit> function2 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (function2 == null ? 0 : function2.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Function0<? extends C0G8A> function03 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Handler handler = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (handler == null ? 0 : handler.hashCode())) * 31;
        C1HRU c1hru = this.LJIIJ;
        return ((((((((iHashCode8 + (c1hru != null ? c1hru.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "ComponentConfig(creationDataGetter=" + this.LIZ + ", firstFrameDone=" + this.LIZIZ + ", showToolViewRemoteImage=" + this.LIZJ + ", autoShowPanelInterceptor=" + this.LIZLLL + ", beatMusicPathGenerator=" + this.LJ + ", toolsLogger=" + this.LJFF + ", onFavoriteChanged=" + this.LJI + ", stickerManagerConfigure=" + this.LJII + ", stickerDataManagerFactory=" + this.LJIIIIZZ + ", sensorHandler=" + this.LJIIIZ + ", processor=" + this.LJIIJ + ", unRegisteredSensorWhenCancelSticker=" + this.LJIIJJI + ", privacyCertConfiguration=" + this.LJIIL + ", ifApplyDefaultSticker=" + this.LJIILIIL + ", updateStickerInfoWhenStopRecord=" + this.LJIILJJIL + ')';
    }

    public C0RPY(Object obj) {
        C0G77 c0g77 = new C0G77("default", true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -4, 3);
        C696210RCm privacyCertConfiguration = C696210RCm.LIZ;
        Intrinsics.checkNotNullParameter(privacyCertConfiguration, "privacyCertConfiguration");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = true;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = c0g77;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = false;
        this.LJIIL = privacyCertConfiguration;
        this.LJIILIIL = true;
        this.LJIILJJIL = false;
    }
}
