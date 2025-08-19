package X;

import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SG6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SG6 {
    public final Function1<Integer, Unit> LIZ;
    public final Function4<Boolean, Integer, Integer, C715660RvV, Unit> LIZIZ;
    public final Function4<Integer, Integer, Boolean, Boolean, Unit> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function0<MusicEditMobParams> LJ;
    public final Function2<Boolean, Integer, Unit> LJFF;
    public final Function3<String, Boolean, String, Unit> LJI;
    public final Function1<Boolean, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function1<String, Unit> LJIIJ;
    public final Function0<AVMusic> LJIIJJI;
    public final Function0<Boolean> LJIIL;
    public final Function0<Integer> LJIILIIL;

    public /* synthetic */ C0SG6(Function1 function1, Function4 function4, Function4 function42, Function1 function12, Function0 function0, Function2 function2, Function3 function3, Function1 function13, Function0 function02, Function0 function03) {
        this(function1, function4, function42, function12, function0, function2, function3, function13, function02, function03, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SG6(Function1<? super Integer, Unit> onPanelHide, Function4<? super Boolean, ? super Integer, ? super Integer, ? super C715660RvV, Unit> onMusicCutResult, Function4<? super Integer, ? super Integer, ? super Boolean, ? super Boolean, Unit> onPlayFromPosition, Function1<? super Boolean, Unit> onMusicCutVisibleChange, Function0<MusicEditMobParams> requireMobParams, Function2<? super Boolean, ? super Integer, Unit> applyWholeMusic, Function3<? super String, ? super Boolean, ? super String, Unit> musicUnselectAction, Function1<? super Boolean, Unit> onLoopChanged, Function0<Unit> onClickSubtitleAction, Function0<Boolean> checkHasOriginalSound, Function1<? super String, Unit> function1, Function0<? extends AVMusic> function0, Function0<Boolean> function02, Function0<Integer> function03) {
        Intrinsics.checkNotNullParameter(onPanelHide, "onPanelHide");
        Intrinsics.checkNotNullParameter(onMusicCutResult, "onMusicCutResult");
        Intrinsics.checkNotNullParameter(onPlayFromPosition, "onPlayFromPosition");
        Intrinsics.checkNotNullParameter(onMusicCutVisibleChange, "onMusicCutVisibleChange");
        Intrinsics.checkNotNullParameter(requireMobParams, "requireMobParams");
        Intrinsics.checkNotNullParameter(applyWholeMusic, "applyWholeMusic");
        Intrinsics.checkNotNullParameter(musicUnselectAction, "musicUnselectAction");
        Intrinsics.checkNotNullParameter(onLoopChanged, "onLoopChanged");
        Intrinsics.checkNotNullParameter(onClickSubtitleAction, "onClickSubtitleAction");
        Intrinsics.checkNotNullParameter(checkHasOriginalSound, "checkHasOriginalSound");
        this.LIZ = onPanelHide;
        this.LIZIZ = onMusicCutResult;
        this.LIZJ = onPlayFromPosition;
        this.LIZLLL = onMusicCutVisibleChange;
        this.LJ = requireMobParams;
        this.LJFF = applyWholeMusic;
        this.LJI = musicUnselectAction;
        this.LJII = onLoopChanged;
        this.LJIIIIZZ = onClickSubtitleAction;
        this.LJIIIZ = checkHasOriginalSound;
        this.LJIIJ = function1;
        this.LJIIJJI = function0;
        this.LJIIL = function02;
        this.LJIILIIL = function03;
    }
}
