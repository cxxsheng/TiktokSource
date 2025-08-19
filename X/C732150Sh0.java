package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732150Sh0 {
    public final Function0<Boolean> LIZ;
    public final Function2<Float, Boolean, Unit> LIZIZ;
    public final Function2<Float, Boolean, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Float> LJ;
    public final Function0<Float> LJFF;
    public final Function0<C732160Sh1> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C732150Sh0(Function0<Boolean> isMuted, Function2<? super Float, ? super Boolean, Unit> onVoiceVolumeChanged, Function2<? super Float, ? super Boolean, Unit> onMusicVolumeChanged, Function0<Unit> onVolumeChangeListener, Function0<Float> getMusicVolume, Function0<Float> getVoiceVolume, Function0<C732160Sh1> getSeekBarState) {
        Intrinsics.checkNotNullParameter(isMuted, "isMuted");
        Intrinsics.checkNotNullParameter(onVoiceVolumeChanged, "onVoiceVolumeChanged");
        Intrinsics.checkNotNullParameter(onMusicVolumeChanged, "onMusicVolumeChanged");
        Intrinsics.checkNotNullParameter(onVolumeChangeListener, "onVolumeChangeListener");
        Intrinsics.checkNotNullParameter(getMusicVolume, "getMusicVolume");
        Intrinsics.checkNotNullParameter(getVoiceVolume, "getVoiceVolume");
        Intrinsics.checkNotNullParameter(getSeekBarState, "getSeekBarState");
        this.LIZ = isMuted;
        this.LIZIZ = onVoiceVolumeChanged;
        this.LIZJ = onMusicVolumeChanged;
        this.LIZLLL = onVolumeChangeListener;
        this.LJ = getMusicVolume;
        this.LJFF = getVoiceVolume;
        this.LJI = getSeekBarState;
    }
}
