package X;

import X.InterfaceC680210QfQ;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent$RecordControlProgressConfig$1;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683270QkM {
    public Integer LIZ;
    public final C692300Qyv<Long> LIZIZ;
    public final C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> LIZJ;
    public final C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> LIZLLL;
    public final C692300Qyv<Integer> LJ;
    public final C692300Qyv<RetakeVideoContext> LJFF;
    public final C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> LJI;
    public final C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> LJII;
    public final C692300Qyv<Boolean> LJIIIIZZ;
    public C689040Qtf<Boolean> LJIIIZ;
    public C689040Qtf<Pair<Boolean, Boolean>> LJIIJ;
    public final C689040Qtf<String> LJIIJJI;
    public Function0<Boolean> LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public Function4<? super InterfaceC680210QfQ, ? super LifecycleOwner, ? super Scene, ? super Integer, Unit> LJIILL;

    public C683270QkM() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C683270QkM)) {
            return false;
        }
        C683270QkM c683270QkM = (C683270QkM) obj;
        return Intrinsics.areEqual(this.LIZ, c683270QkM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c683270QkM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c683270QkM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c683270QkM.LIZLLL) && Intrinsics.areEqual(this.LJ, c683270QkM.LJ) && Intrinsics.areEqual(this.LJFF, c683270QkM.LJFF) && Intrinsics.areEqual(this.LJI, c683270QkM.LJI) && Intrinsics.areEqual(this.LJII, c683270QkM.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c683270QkM.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c683270QkM.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c683270QkM.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c683270QkM.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c683270QkM.LJIIL) && this.LJIILIIL == c683270QkM.LJIILIIL && this.LJIILJJIL == c683270QkM.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c683270QkM.LJIILL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((((((((((((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        C689040Qtf<Boolean> c689040Qtf = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (c689040Qtf == null ? 0 : c689040Qtf.hashCode())) * 31;
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf2 = this.LJIIJ;
        int iHashCode3 = (((iHashCode2 + (c689040Qtf2 == null ? 0 : c689040Qtf2.hashCode())) * 31) + this.LJIIJJI.hashCode()) * 31;
        Function0<Boolean> function0 = this.LJIIL;
        return ((((((iHashCode3 + (function0 != null ? function0.hashCode() : 0)) * 31) + this.LJIILIIL) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "RecordControlProgressConfig(recordControlType=" + this.LIZ + ", progressMaxDuration=" + this.LIZIZ + ", progressClipAnchors=" + this.LIZJ + ", progressClipWithStitch=" + this.LIZLLL + ", retakeState=" + this.LJ + ", retakeVideoContext=" + this.LJFF + ", retakeProgressClipAnchors=" + this.LJI + ", retakeProgressClipWithStitch=" + this.LJII + ", progressSegmentVisible=" + this.LJIIIIZZ + ", enableTopMarginEvent=" + this.LJIIIZ + ", relayoutEvent=" + this.LJIIJ + ", recordLayoutBubbleView=" + this.LJIIJJI + ", enableRecordOverStickerPanel=" + this.LJIIL + ", sceneLayoutId=" + this.LJIILIIL + ", useNita=" + this.LJIILJJIL + ", aigcLayoutConfig=" + this.LJIILL + ')';
    }

    public final boolean LIZ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public C683270QkM(Object obj) {
        C692300Qyv<Long> c692300Qyv = new C692300Qyv<>(0L);
        C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> c692300Qyv2 = new C692300Qyv<>(null);
        C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> c692300Qyv3 = new C692300Qyv<>(null);
        C692300Qyv<Integer> c692300Qyv4 = new C692300Qyv<>(0);
        C692300Qyv<RetakeVideoContext> c692300Qyv5 = new C692300Qyv<>(null);
        C692300Qyv<Pair<List<TimeSpeedModelExtension>, Long>> c692300Qyv6 = new C692300Qyv<>(null);
        C692300Qyv<Triple<List<TimeSpeedModelExtension>, Long, TimeSpeedModelExtension>> c692300Qyv7 = new C692300Qyv<>(null);
        C692300Qyv<Boolean> c692300Qyv8 = new C692300Qyv<>(Boolean.FALSE);
        C692300Qyv c692300Qyv9 = new C692300Qyv(null);
        AllInOneRecordControlProgressComponent$RecordControlProgressConfig$1 aigcLayoutConfig = (AllInOneRecordControlProgressComponent$RecordControlProgressConfig$1) new Function4<InterfaceC680210QfQ, LifecycleOwner, Scene, Integer, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent$RecordControlProgressConfig$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC680210QfQ interfaceC680210QfQ, LifecycleOwner lifecycleOwner, Scene scene, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<unused var>");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(scene, "<unused var>");
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(aigcLayoutConfig, "aigcLayoutConfig");
        this.LIZ = 0;
        this.LIZIZ = c692300Qyv;
        this.LIZJ = c692300Qyv2;
        this.LIZLLL = c692300Qyv3;
        this.LJ = c692300Qyv4;
        this.LJFF = c692300Qyv5;
        this.LJI = c692300Qyv6;
        this.LJII = c692300Qyv7;
        this.LJIIIIZZ = c692300Qyv8;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = c692300Qyv9;
        this.LJIIL = null;
        this.LJIILIIL = -1;
        this.LJIILJJIL = false;
        this.LJIILL = aigcLayoutConfig;
    }
}
