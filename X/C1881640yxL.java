package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0yxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881640yxL extends InfiniAbstractSlidesMusicBeatStrategy {
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;

    @Override // X.InterfaceC1881510yx8
    public final AbstractC1881540yxB getStrategy() {
        return C1881570yxE.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy, X.InterfaceC1881510yx8
    public final void LJIILIIL() {
        super.LJIILIIL();
        LJJIJIIJI();
    }

    public final void LJJIJIIJI() {
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIJI().LJI(false);
        this.LJIILL = false;
        LJIIZILJ().cancel();
    }

    public final void LJJIJ() {
        if (!LJIJJLI()) {
            return;
        }
        C432510Gqs tag = C432510Gqs.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJJIIZI(false);
        LJIJI().LJI(true);
        LJIIZILJ().cancel();
        LJIIZILJ().start();
        this.LJIILL = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy, X.InterfaceC1881510yx8
    public final void LIZ() {
        super.LIZ();
        this.LIZIZ.WL().observeForever((Observer) this.LJJIJIIJIL.getValue());
        this.LIZIZ.Nm().observeForever((Observer) this.LJJIJL.getValue());
        this.LIZIZ.Ec().observeForever((Observer) this.LJJIJIL.getValue());
        this.LIZIZ.dh0().LJ((C08VT) this.LJJIJLIJ.getValue());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy, X.InterfaceC1881510yx8
    public final void LIZIZ() {
        super.LIZIZ();
        this.LIZIZ.WL().removeObserver((Observer) this.LJJIJIIJIL.getValue());
        this.LIZIZ.Nm().removeObserver((Observer) this.LJJIJL.getValue());
        this.LIZIZ.Ec().removeObserver((Observer) this.LJJIJIL.getValue());
        this.LIZIZ.dh0().LIZ((C08VT) this.LJJIJLIJ.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZI(boolean z) {
        Number numberValueOf;
        float playDuration;
        float f;
        C1881650yxM c1881650yxMLJIJJ = LJIJJ();
        if (c1881650yxMLJIJJ.LJ && c1881650yxMLJIJJ.LJFF == -1) {
            LJIJJ().LIZLLL();
            return;
        }
        C764390Tru c764390Tru = (C764390Tru) this.LIZIZ.L40().getValue();
        if (c764390Tru != null) {
            if (z) {
                playDuration = c764390Tru.LIZLLL;
                f = c764390Tru.LIZJ;
            } else {
                playDuration = this.LIZIZ.r5().getPlayDuration();
                f = c764390Tru.LIZJ;
            }
            numberValueOf = Float.valueOf(playDuration - f);
        } else {
            numberValueOf = Integer.valueOf(this.LIZIZ.r5().getPlayDuration());
        }
        int iLLJILLL = (int) this.LIZJ.LLJILLL();
        LJII(LJIJI().LIZIZ(iLLJILLL, numberValueOf.intValue() + 300, numberValueOf.intValue()), iLLJILLL, numberValueOf.intValue());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy, X.InterfaceC1881510yx8
    public final void LJII(C1881740yxV switchPoint, int i, int i2) {
        Intrinsics.checkNotNullParameter(switchPoint, "switchPoint");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoftMusicBeat-update:");
        sb.append(switchPoint);
        sb.append(" lastswitchTime:");
        sb.append(i);
        sb.append(" restTime:");
        sb.append(i2);
        C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
        LJIJI().LJFF(i, switchPoint);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy
    public final void LJJ(boolean z, boolean z2, boolean z3) {
        boolean zBooleanValue;
        boolean z4;
        InterfaceC732090Sgu interfaceC732090Sgu;
        if (CreationReviewerExtKt.j(this.LIZLLL) && !C0TWZ.LIZJ(this.LIZLLL.getLivePhotoModel())) {
            if (!z3) {
                int i = 1;
                if (z) {
                    int musicStartTime = this.LJII.getData().getAudioData().getMusicStartTime();
                    int i2 = 0;
                    for (Object obj : this.LJII.LJJIJLIJ()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) obj;
                        int iLJIILL = LJIILL(interfaceC741680SwN);
                        int iLJ = LJ(interfaceC741680SwN);
                        LJIJJ().getClass();
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLJIILL, C1881650yxM.LIZ(iLJIILL, interfaceC741680SwN));
                        LJIJJ().getClass();
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iLJ, C1881650yxM.LIZIZ(iLJ, interfaceC741680SwN));
                        C1881740yxV c1881740yxVLIZIZ = LJIJI().LIZIZ(musicStartTime, iCoerceAtLeast, iCoerceAtLeast2);
                        C432510Gqs tag = C432510Gqs.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[InfiniSlidesMusicBeatStrategy:setBeat] index");
                        sb.append(i2);
                        sb.append(" nextDuration: ");
                        sb.append(iCoerceAtLeast);
                        sb.append(", nextMinDuration : ");
                        sb.append(iCoerceAtLeast2);
                        sb.append(", nextPoint ");
                        sb.append(c1881740yxVLIZIZ);
                        StringBuilderCache.release(sb);
                        int i4 = C1G59.LIZ;
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        musicStartTime += c1881740yxVLIZIZ.LIZIZ;
                        if (interfaceC741680SwN.getEditor().LJIIJ().LLJ().size() > i) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        interfaceC741680SwN.getEditor().LJIIJ().LLJ().size();
                        int i5 = 3;
                        if (z4) {
                            int i6 = 0;
                            int i7 = 0;
                            for (Object obj2 : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (((InterfaceC732090Sgu) obj2).getEnable()) {
                                    i6 = i7;
                                }
                                i7 = i8;
                            }
                            int i9 = 0;
                            long playDuration = 0;
                            for (Object obj3 : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                                int i10 = i9 + 1;
                                if (i9 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) obj3;
                                if (i9 == i6) {
                                    C432510Gqs tag2 = C432510Gqs.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[InfiniSlidesMusicBeatStrategy:setBeat] index");
                                    sb2.append(i9);
                                    sb2.append(" origin trimInfo:");
                                    sb2.append(interfaceC732090Sgu2.LJJIJ());
                                    sb2.append(' ');
                                    StringBuilderCache.release(sb2);
                                    Intrinsics.checkNotNullParameter(tag2, "tag");
                                    if (interfaceC732090Sgu2.getResourceInfo().getSecond().intValue() == i5) {
                                        float speedInTrack = interfaceC732090Sgu2.LJJIJ().getSpeedInTrack();
                                        long resourceStartTime = interfaceC732090Sgu2.LJJIJ().getResourceStartTime();
                                        long resourceStartTime2 = interfaceC732090Sgu2.LJJIJ().getResourceStartTime();
                                        interfaceC732090Sgu = interfaceC732090Sgu2;
                                        interfaceC732090Sgu.LJIIJJI(speedInTrack, resourceStartTime, (long) (((resourceStartTime2 + c1881740yxVLIZIZ.LIZIZ) - playDuration) * interfaceC732090Sgu.LJJIJ().getSpeedInTrack()), interfaceC732090Sgu.LJJIJ().getStartTimeInTrack(), c1881740yxVLIZIZ.LIZIZ, "SlidesSortMusicBeatSetPlayTimeForMultiClip");
                                    } else {
                                        interfaceC732090Sgu = interfaceC732090Sgu2;
                                    }
                                } else {
                                    interfaceC732090Sgu = interfaceC732090Sgu2;
                                    playDuration += interfaceC732090Sgu.getPlayDuration();
                                }
                                C432510Gqs tag3 = C432510Gqs.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[InfiniSlidesMusicBeatStrategy:setBeat] index");
                                sb3.append(i9);
                                sb3.append(" isMultiClip:");
                                sb3.append(z4);
                                sb3.append(" trimInfo:");
                                sb3.append(interfaceC732090Sgu.LJJIJ());
                                sb3.append(" sumDuration:");
                                sb3.append(playDuration);
                                StringBuilderCache.release(sb3);
                                Intrinsics.checkNotNullParameter(tag3, "tag");
                                i9 = i10;
                                i5 = 3;
                            }
                        } else {
                            InterfaceC732090Sgu interfaceC732090Sgu3 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getEditor().LJIIJ().LLJ());
                            if (interfaceC732090Sgu3.getResourceInfo().getSecond().intValue() == 3) {
                                interfaceC732090Sgu3.LJIIJJI(interfaceC732090Sgu3.LJJIJ().getSpeedInTrack(), interfaceC732090Sgu3.LJJIJ().getResourceStartTime(), (long) ((interfaceC732090Sgu3.LJJIJ().getResourceStartTime() + c1881740yxVLIZIZ.LIZIZ) * interfaceC732090Sgu3.LJJIJ().getSpeedInTrack()), 0L, c1881740yxVLIZIZ.LIZIZ, "SlidesSortMusicBeatSetPlayTimeForSingleClip");
                            }
                        }
                        i2 = i3;
                        i = 1;
                    }
                } else {
                    for (InterfaceC741680SwN interfaceC741680SwN2 : this.LJII.LJJIJLIJ()) {
                        if (interfaceC741680SwN2.getEditor().LJIIJ().LLJ().size() > 1) {
                            long endTimeInTrack = 0;
                            for (InterfaceC732090Sgu interfaceC732090Sgu4 : interfaceC741680SwN2.getEditor().LJIIJ().LLJ()) {
                                interfaceC732090Sgu4.LJIIJJI(interfaceC732090Sgu4.LJJIJ().getSpeedInTrack(), 0L, interfaceC732090Sgu4.LJJIL(), endTimeInTrack, ((long) (interfaceC732090Sgu4.LJJIL() / interfaceC732090Sgu4.LJJIJ().getSpeedInTrack())) + endTimeInTrack, "SlidesSoftMusicBeatResetPlayTimeForMultiClip");
                                endTimeInTrack = interfaceC732090Sgu4.LJJIJ().getEndTimeInTrack();
                            }
                        } else if (!InfiniPackDataReviewerExtKt.LJJLIIJ(interfaceC741680SwN2.getData())) {
                            InterfaceC732090Sgu interfaceC732090Sgu5 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN2.getEditor().LJIIJ().LLJ());
                            interfaceC732090Sgu5.LJIIJJI(interfaceC732090Sgu5.LJJIJ().getSpeedInTrack(), 0L, interfaceC732090Sgu5.LJJIL(), 0L, (long) (interfaceC732090Sgu5.LJJIL() / interfaceC732090Sgu5.LJJIJ().getSpeedInTrack()), "SlidesSoftMusicBeatResetPlayTimeForSingleClip");
                        }
                    }
                }
            }
            if (!z2) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
                InterfaceC741680SwN interfaceC741680SwN3 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LJII.LJJIJLIJ());
                InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_SWITCH;
                Pair<AbstractC2401761ItP, Boolean> value = infiniWindowsPreviewApi.R9().getValue();
                if (value != null) {
                    zBooleanValue = value.getSecond().booleanValue();
                } else {
                    zBooleanValue = true;
                }
                infiniWindowsPreviewApi.j70(interfaceC741680SwN3, true, true, zBooleanValue, false, false, null, packFrom);
            }
            this.LIZJ.seek(this.LJII.getData().getAudioData().getMusicStartTime());
            LJIJI().LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1881640yxL(FragmentActivity activity, InfiniWindowsPreviewApi previewApi, C0SH7 infiniAudioPlayApi, Function1 setVolumeMuted, InfiniProgressBarApi infiniProgressBarApi, InterfaceC769300Tzp interfaceC769300Tzp, CreationData creationData, C694510R5y c694510R5y, MutableLiveData mutableLiveData, C694510R5y packListChangedEvent, UnifyEditorApi unifyEditorApi, InterfaceC756950Tfu infiniProject, Function0 isResumed, Function1 loadMusic, Function3 playMusic) {
        super(activity, previewApi, infiniAudioPlayApi, creationData, c694510R5y, mutableLiveData, packListChangedEvent, unifyEditorApi, infiniProject, setVolumeMuted, isResumed, loadMusic, playMusic);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(infiniAudioPlayApi, "infiniAudioPlayApi");
        Intrinsics.checkNotNullParameter(setVolumeMuted, "setVolumeMuted");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packListChangedEvent, "packListChangedEvent");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(isResumed, "isResumed");
        Intrinsics.checkNotNullParameter(loadMusic, "loadMusic");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(this, previewApi, 78));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(previewApi, infiniProgressBarApi, 77));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(new ALambdaS292S0300000_18(this, infiniProgressBarApi, interfaceC769300Tzp, 64));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(previewApi, 625));
    }
}
