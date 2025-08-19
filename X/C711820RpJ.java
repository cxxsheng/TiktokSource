package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711820RpJ extends AbstractC711930RpU<List<? extends C711830RpK>> {
    public static void LIZIZ(C711830RpK c711830RpK, NLESegment nLESegment, NLETrackSlot nLETrackSlot) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        c711830RpK.LIZ = uuid;
        long j = 1000;
        c711830RpK.LIZIZ = nLETrackSlot.LJIIJJI() / j;
        if (nLETrackSlot.LIZIZ() == -2) {
            c711830RpK.LIZJ = c711830RpK.LIZIZ;
        } else {
            c711830RpK.LIZJ = nLETrackSlot.LIZIZ() / j;
        }
        try {
            NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLESegment);
            int iIntValue4 = 0;
            if (nLESegmentEffectLIZLLL != null) {
                c711830RpK.LJFF = C712030Rpe.LJII(nLESegmentEffectLIZLLL);
                Integer numLJIIJJI = C712030Rpe.LJIIJJI(nLESegmentEffectLIZLLL);
                if (numLJIIJJI != null) {
                    iIntValue2 = numLJIIJJI.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c711830RpK.LJIIIZ = iIntValue2;
                c711830RpK.LJIIJ = C712030Rpe.LJFF(nLESegmentEffectLIZLLL);
                Integer numLJIIIZ = C712030Rpe.LJIIIZ(nLESegmentEffectLIZLLL);
                if (numLJIIIZ != null) {
                    iIntValue3 = numLJIIIZ.intValue();
                } else {
                    iIntValue3 = 0;
                }
                c711830RpK.LJIIIIZZ = iIntValue3;
            }
            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(nLESegment);
            if (nLESegmentComposerFilterLJIILL != null) {
                c711830RpK.LJFF = C712030Rpe.LJI(nLESegmentComposerFilterLJIILL);
                Integer numLJIIJ = C712030Rpe.LJIIJ(nLESegmentComposerFilterLJIILL);
                if (numLJIIJ != null) {
                    iIntValue = numLJIIJ.intValue();
                } else {
                    iIntValue = 0;
                }
                c711830RpK.LJIIIZ = iIntValue;
                c711830RpK.LJIIJ = C712030Rpe.LJ(nLESegmentComposerFilterLJIILL);
                Integer numLJIIIIZZ = C712030Rpe.LJIIIIZZ(nLESegmentComposerFilterLJIILL);
                if (numLJIIIIZZ != null) {
                    iIntValue4 = numLJIIIIZZ.intValue();
                }
                c711830RpK.LJIIIIZZ = iIntValue4;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.nle1.ope19.ef.fet1.nor9", "fil1efmod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            String extra = nLESegment.getExtra("nleExtraEffectIndex");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            Integer.parseInt(extra);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.ed.nle1.ope19.ef.fet1.nor9", "fil1efmod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        c711830RpK.getClass();
        String strLJI = nLESegment.getResource().LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        c711830RpK.LJII = strLJI;
        Intrinsics.checkNotNullExpressionValue(nLESegment.getExtra("nleExtraEffectSelectFrom"), "getExtra(...)");
        c711830RpK.getClass();
        Intrinsics.checkNotNullExpressionValue(nLESegment.getExtra("nleExtraEffectChallenge"), "getExtra(...)");
    }
}
