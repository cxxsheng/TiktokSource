package X;

import android.os.Handler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RPX {
    public final boolean LIZ;
    public Function0<Boolean> LIZIZ;
    public Function1<? super String, String> LIZJ;
    public InterfaceC699930RQu LIZLLL;
    public Function2<? super Effect, ? super Boolean, Unit> LJ;
    public C0G77 LJFF;
    public Function0<? extends C0G8A> LJI;
    public Handler LJII;
    public C1HRU LJIIIIZZ;
    public boolean LJIIIZ;
    public final C0RFN LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;

    public C0RPX() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RPX)) {
            return false;
        }
        C0RPX c0rpx = (C0RPX) obj;
        return this.LIZ == c0rpx.LIZ && Intrinsics.areEqual(this.LIZIZ, c0rpx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0rpx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0rpx.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rpx.LJ) && Intrinsics.areEqual(this.LJFF, c0rpx.LJFF) && Intrinsics.areEqual(this.LJI, c0rpx.LJI) && Intrinsics.areEqual(this.LJII, c0rpx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rpx.LJIIIIZZ) && this.LJIIIZ == c0rpx.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0rpx.LJIIJ) && this.LJIIJJI == c0rpx.LJIIJJI && this.LJIIL == c0rpx.LJIIL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Function0<Boolean> function0 = this.LIZIZ;
        int iHashCode = (i + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<? super String, String> function1 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        InterfaceC699930RQu interfaceC699930RQu = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (interfaceC699930RQu == null ? 0 : interfaceC699930RQu.hashCode())) * 31;
        Function2<? super Effect, ? super Boolean, Unit> function2 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Function0<? extends C0G8A> function02 = this.LJI;
        int iHashCode5 = (iHashCode4 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Handler handler = this.LJII;
        int iHashCode6 = (iHashCode5 + (handler == null ? 0 : handler.hashCode())) * 31;
        C1HRU c1hru = this.LJIIIIZZ;
        return ((((((((iHashCode6 + (c1hru != null ? c1hru.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "Config(showToolViewRemoteImage=" + this.LIZ + ", autoShowPanelInterceptor=" + this.LIZIZ + ", beatMusicPathGenerator=" + this.LIZJ + ", toolsLogger=" + this.LIZLLL + ", onFavoriteChanged=" + this.LJ + ", stickerManagerConfigure=" + this.LJFF + ", stickerDataManagerFactory=" + this.LJI + ", sensorHandler=" + this.LJII + ", processor=" + this.LJIIIIZZ + ", unRegisteredSensorWhenCancelSticker=" + this.LJIIIZ + ", privacyCertConfiguration=" + this.LJIIJ + ", ifApplyDefaultSticker=" + this.LJIIJJI + ", updateStickerInfoWhenStopRecord=" + this.LJIIL + ')';
    }

    public C0RPX(Object obj) {
        C0G77 c0g77 = new C0G77("default", true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -4, 3);
        C696210RCm privacyCertConfiguration = C696210RCm.LIZ;
        Intrinsics.checkNotNullParameter(privacyCertConfiguration, "privacyCertConfiguration");
        this.LIZ = true;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = c0g77;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = privacyCertConfiguration;
        this.LJIIJJI = true;
        this.LJIIL = false;
    }
}
