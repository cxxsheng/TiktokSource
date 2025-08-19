package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RPZ {
    public Function0<? extends CreationData> LIZ;
    public final boolean LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function1<? super String, String> LIZLLL;
    public final InterfaceC699930RQu LJ;
    public final Function2<? super Effect, ? super Boolean, Unit> LJFF;
    public final C0G77 LJI;
    public final Function0<? extends C0G8A> LJII;
    public final Handler LJIIIIZZ;
    public final C1HRU LJIIIZ;
    public final boolean LJIIJ;
    public final C0RFN LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;

    public C0RPZ() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RPZ)) {
            return false;
        }
        C0RPZ c0rpz = (C0RPZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0rpz.LIZ) && this.LIZIZ == c0rpz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0rpz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0rpz.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rpz.LJ) && Intrinsics.areEqual(this.LJFF, c0rpz.LJFF) && Intrinsics.areEqual(this.LJI, c0rpz.LJI) && Intrinsics.areEqual(this.LJII, c0rpz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rpz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0rpz.LJIIIZ) && this.LJIIJ == c0rpz.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0rpz.LJIIJJI) && this.LJIIL == c0rpz.LJIIL && this.LJIILIIL == c0rpz.LJIILIIL;
    }

    public final int hashCode() {
        Function0<? extends CreationData> function0 = this.LIZ;
        int iHashCode = (((function0 == null ? 0 : function0.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Function0<Boolean> function02 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function1<? super String, String> function1 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        InterfaceC699930RQu interfaceC699930RQu = this.LJ;
        int iHashCode4 = (iHashCode3 + (interfaceC699930RQu == null ? 0 : interfaceC699930RQu.hashCode())) * 31;
        Function2<? super Effect, ? super Boolean, Unit> function2 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        Function0<? extends C0G8A> function03 = this.LJII;
        int iHashCode6 = (iHashCode5 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Handler handler = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (handler == null ? 0 : handler.hashCode())) * 31;
        C1HRU c1hru = this.LJIIIZ;
        return ((((((((iHashCode7 + (c1hru != null ? c1hru.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "MusicPanelConfig(createDataGetter=" + this.LIZ + ", showToolViewRemoteImage=" + this.LIZIZ + ", autoShowPanelInterceptor=" + this.LIZJ + ", beatMusicPathGenerator=" + this.LIZLLL + ", toolsLogger=" + this.LJ + ", onFavoriteChanged=" + this.LJFF + ", stickerManagerConfigure=" + this.LJI + ", stickerDataManagerFactory=" + this.LJII + ", sensorHandler=" + this.LJIIIIZZ + ", processor=" + this.LJIIIZ + ", unRegisteredSensorWhenCancelSticker=" + this.LJIIJ + ", privacyCertConfiguration=" + this.LJIIJJI + ", ifApplyDefaultSticker=" + this.LJIIL + ", updateStickerInfoWhenStopRecord=" + this.LJIILIIL + ')';
    }

    public C0RPZ(Object obj) {
        C0G77 c0g77 = new C0G77("default", true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -4, 3);
        C696210RCm privacyCertConfiguration = C696210RCm.LIZ;
        Intrinsics.checkNotNullParameter(privacyCertConfiguration, "privacyCertConfiguration");
        this.LIZ = null;
        this.LIZIZ = true;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = c0g77;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = false;
        this.LJIIJJI = privacyCertConfiguration;
        this.LJIIL = true;
        this.LJIILIIL = false;
    }
}
