package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385131IIi {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C2385141IIj audioRecordMob) {
        Intrinsics.checkNotNullParameter(audioRecordMob, "audioRecordMob");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Long l = audioRecordMob.LIZ;
        if (l != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l.longValue(), "recordStartTime");
        }
        Long l2 = audioRecordMob.LIZIZ;
        if (l2 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l2.longValue(), "recordStopTime");
        }
        Long l3 = audioRecordMob.LIZJ;
        if (l3 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l3.longValue(), "initHandlerDuration");
        }
        Long l4 = audioRecordMob.LIZLLL;
        if (l4 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l4.longValue(), "startThreadChangeDuration");
        }
        Long l5 = audioRecordMob.LJ;
        if (l5 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l5.longValue(), "createFileDuration");
        }
        Long l6 = audioRecordMob.LJFF;
        if (l6 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l6.longValue(), "resetDataDuration");
        }
        Long l7 = audioRecordMob.LJI;
        if (l7 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l7.longValue(), "audioKitLaunchDuration");
        }
        Long l8 = audioRecordMob.LJII;
        if (l8 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l8.longValue(), "startRecordTotalDuration");
        }
        Long l9 = audioRecordMob.LJIIIIZZ;
        if (l9 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l9.longValue(), "stopFileWriterDuration");
        }
        Long l10 = audioRecordMob.LJIIIZ;
        if (l10 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l10.longValue(), "stopThreadChangeDuration");
        }
        Long l11 = audioRecordMob.LJIIJ;
        if (l11 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l11.longValue(), "clearAudioBufferDuration");
        }
        Long l12 = audioRecordMob.LJIIJJI;
        if (l12 != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIJJLI(l12.longValue(), "stopRecordTotalDuration");
        }
        C1866710yZG.LJFF("im_audio_record_tech", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
        audioRecordMob.LIZ = null;
        audioRecordMob.LIZIZ = null;
        audioRecordMob.LIZJ = null;
        audioRecordMob.LIZLLL = null;
        audioRecordMob.LJ = null;
        audioRecordMob.LJFF = null;
        audioRecordMob.LJI = null;
        audioRecordMob.LJII = null;
        audioRecordMob.LJIIIIZZ = null;
        audioRecordMob.LJIIIZ = null;
        audioRecordMob.LJIIJ = null;
        audioRecordMob.LJIIJJI = null;
    }
}
