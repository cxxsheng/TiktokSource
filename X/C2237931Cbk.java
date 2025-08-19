package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237931Cbk {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<Integer, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<String> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function1<Boolean, Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final Function0<String> LJIIL;
    public final Function3<String, Function1<? super Integer, Unit>, Function1<? super Integer, Unit>, Unit> LJIILIIL;
    public final Function0<List<Float>> LJIILJJIL;
    public final Function1<Boolean, Unit> LJIILL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237931Cbk) {
            return CheckNpe.checkEqual(((C2237931Cbk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniVoiceCloneUIAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2237931Cbk(Function0<Unit> clickRecordBtn, Function0<Unit> clickRecordAgainBtn, Function0<Unit> showVoiceClonePanel, Function1<? super Integer, Unit> setRecordedDuration, Function0<Unit> cancelCreateVoiceClone, Function0<String> getPreviewAudioPath, Function0<Unit> clickPreviewAudioBtn, Function0<Unit> initPreviewAudioPlayer, Function0<Unit> clickUseBtn, Function0<Unit> startRecord, Function1<? super Boolean, Unit> stopRecord, Function0<Unit> hide, Function0<String> getCustomVoiceDefaultName, Function3<? super String, ? super Function1<? super Integer, Unit>, ? super Function1<? super Integer, Unit>, Unit> updateVoiceName, Function0<? extends List<Float>> getVoiceVolumeData, Function1<? super Boolean, Unit> setIsLoading) {
        Intrinsics.checkNotNullParameter(clickRecordBtn, "clickRecordBtn");
        Intrinsics.checkNotNullParameter(clickRecordAgainBtn, "clickRecordAgainBtn");
        Intrinsics.checkNotNullParameter(showVoiceClonePanel, "showVoiceClonePanel");
        Intrinsics.checkNotNullParameter(setRecordedDuration, "setRecordedDuration");
        Intrinsics.checkNotNullParameter(cancelCreateVoiceClone, "cancelCreateVoiceClone");
        Intrinsics.checkNotNullParameter(getPreviewAudioPath, "getPreviewAudioPath");
        Intrinsics.checkNotNullParameter(clickPreviewAudioBtn, "clickPreviewAudioBtn");
        Intrinsics.checkNotNullParameter(initPreviewAudioPlayer, "initPreviewAudioPlayer");
        Intrinsics.checkNotNullParameter(clickUseBtn, "clickUseBtn");
        Intrinsics.checkNotNullParameter(startRecord, "startRecord");
        Intrinsics.checkNotNullParameter(stopRecord, "stopRecord");
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(getCustomVoiceDefaultName, "getCustomVoiceDefaultName");
        Intrinsics.checkNotNullParameter(updateVoiceName, "updateVoiceName");
        Intrinsics.checkNotNullParameter(getVoiceVolumeData, "getVoiceVolumeData");
        Intrinsics.checkNotNullParameter(setIsLoading, "setIsLoading");
        this.LIZ = clickRecordBtn;
        this.LIZIZ = clickRecordAgainBtn;
        this.LIZJ = showVoiceClonePanel;
        this.LIZLLL = setRecordedDuration;
        this.LJ = cancelCreateVoiceClone;
        this.LJFF = getPreviewAudioPath;
        this.LJI = clickPreviewAudioBtn;
        this.LJII = initPreviewAudioPlayer;
        this.LJIIIIZZ = clickUseBtn;
        this.LJIIIZ = startRecord;
        this.LJIIJ = stopRecord;
        this.LJIIJJI = hide;
        this.LJIIL = getCustomVoiceDefaultName;
        this.LJIILIIL = updateVoiceName;
        this.LJIILJJIL = getVoiceVolumeData;
        this.LJIILL = setIsLoading;
    }
}
