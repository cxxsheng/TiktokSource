package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712030Rpe {
    public static final void LJJI(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        nLETrack.setExtra("business", "cutsame");
    }

    public static final void LJJIII(NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        nLETrackSlot.setExtra("canvas_type", String.valueOf(true));
    }

    public static final String LIZ(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("AudioTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("AudioTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gauty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LIZIZ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("AudioTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrackSlot.getExtra("AudioTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gauty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LIZJ(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("business")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("business");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gbus", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Integer LIZLLL(NLEModel nLEModel) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Object obj = null;
        if (!nLEModel.hasExtra("Canvas_Width")) {
            return null;
        }
        try {
            String extra = nLEModel.getExtra("Canvas_Width");
            if (extra != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gcan2wid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static final String LJ(NLESegmentComposerFilter nLESegmentComposerFilter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentComposerFilter, "<this>");
        Object obj = null;
        if (!nLESegmentComposerFilter.hasExtra("nleExtraEffectCategory")) {
            return null;
        }
        try {
            objCreateFailure = nLESegmentComposerFilter.getExtra("nleExtraEffectCategory");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefcat", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJFF(NLESegmentEffect nLESegmentEffect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentEffect, "<this>");
        Object obj = null;
        if (!nLESegmentEffect.hasExtra("nleExtraEffectCategory")) {
            return null;
        }
        try {
            objCreateFailure = nLESegmentEffect.getExtra("nleExtraEffectCategory");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefcat", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJI(NLESegmentComposerFilter nLESegmentComposerFilter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentComposerFilter, "<this>");
        Object obj = null;
        if (!nLESegmentComposerFilter.hasExtra("nleExtraEffectKey")) {
            return null;
        }
        try {
            objCreateFailure = nLESegmentComposerFilter.getExtra("nleExtraEffectKey");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefk", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJII(NLESegmentEffect nLESegmentEffect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentEffect, "<this>");
        Object obj = null;
        if (!nLESegmentEffect.hasExtra("nleExtraEffectKey")) {
            return null;
        }
        try {
            objCreateFailure = nLESegmentEffect.getExtra("nleExtraEffectKey");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefk", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Integer LJIIIIZZ(NLESegmentComposerFilter nLESegmentComposerFilter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentComposerFilter, "<this>");
        Object obj = null;
        if (!nLESegmentComposerFilter.hasExtra("nleExtraEffectSelectedColor")) {
            return null;
        }
        try {
            String extra = nLESegmentComposerFilter.getExtra("nleExtraEffectSelectedColor");
            if (extra != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefsel1col", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static final Integer LJIIIZ(NLESegmentEffect nLESegmentEffect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentEffect, "<this>");
        Object obj = null;
        if (!nLESegmentEffect.hasExtra("nleExtraEffectSelectedColor")) {
            return null;
        }
        try {
            String extra = nLESegmentEffect.getExtra("nleExtraEffectSelectedColor");
            if (extra != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefsel1col", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static final Integer LJIIJ(NLESegmentComposerFilter nLESegmentComposerFilter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentComposerFilter, "<this>");
        Object obj = null;
        if (!nLESegmentComposerFilter.hasExtra("nleExtraEffectType")) {
            return null;
        }
        try {
            String extra = nLESegmentComposerFilter.getExtra("nleExtraEffectType");
            if (extra != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static final Integer LJIIJJI(NLESegmentEffect nLESegmentEffect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegmentEffect, "<this>");
        Object obj = null;
        if (!nLESegmentEffect.hasExtra("nleExtraEffectType")) {
            return null;
        }
        try {
            String extra = nLESegmentEffect.getExtra("nleExtraEffectType");
            if (extra != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public static final String LJIIL(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("EffectTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("EffectTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gefty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIILIIL(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("FilterTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("FilterTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gfilty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Boolean LJIILJJIL(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("canvas_type")) {
            return null;
        }
        try {
            String extra = nLETrackSlot.getExtra("canvas_type");
            if (extra != null) {
                objCreateFailure = Boolean.valueOf(Boolean.parseBoolean(extra));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "giscan2ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Boolean) obj;
    }

    public static final String LJIILL(NLESegment nLESegment) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLESegment, "<this>");
        Object obj = null;
        if (!nLESegment.hasExtra("material_id")) {
            return null;
        }
        try {
            objCreateFailure = nLESegment.getExtra("material_id");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gmat1id", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIILLIIL(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("presetUUIDs")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("presetUUIDs");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gpre13uuid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIIZILJ(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("RewindTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("RewindTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "grew2ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIJ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("d_stickerId")) {
            return null;
        }
        try {
            objCreateFailure = nLETrackSlot.getExtra("d_stickerId");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gstiid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIJI(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("StickerTrackType")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("StickerTrackType");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "gstity", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIJJ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("tts_bind_id")) {
            return null;
        }
        try {
            objCreateFailure = nLETrackSlot.getExtra("tts_bind_id");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "getTTSBindId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIJJLI(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("tts_timbre_id")) {
            return null;
        }
        try {
            objCreateFailure = nLETrackSlot.getExtra("tts_timbre_id");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nl.nle", "getTTSSpeakId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final void LJIL(NLETrack nLETrack, String audioType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        nLETrack.setExtra("AudioTrackType", audioType);
    }

    public static final void LJJ(String audioType, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        nLETrackSlot.setExtra("AudioTrackType", audioType);
    }

    public static final void LJJIFFI(NLETrack nLETrack, String effectType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(effectType, "effectType");
        nLETrack.setExtra("EffectTrackType", effectType);
    }

    public static final void LJJII(NLETrack nLETrack, String filterType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        nLETrack.setExtra("FilterTrackType", filterType);
    }

    public static final void LJJIIJ(NLEStyCanvas nLEStyCanvas, boolean z) {
        Intrinsics.checkNotNullParameter(nLEStyCanvas, "<this>");
        nLEStyCanvas.setExtra("IS_SCENE_CANVAS_DMT", String.valueOf(z));
    }

    public static final void LJJIIJZLJL(String stickerID, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(stickerID, "stickerID");
        nLETrackSlot.setExtra("d_stickerId", stickerID);
    }

    public static final void LJJIIZ(NLETrack nLETrack, String stickerType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        nLETrack.setExtra("StickerTrackType", stickerType);
    }

    public static final void LJJIIZI(long j, NLESegmentTimeEffect nLESegmentTimeEffect) {
        Intrinsics.checkNotNullParameter(nLESegmentTimeEffect, "<this>");
        nLESegmentTimeEffect.setExtra("nleUIEndTime", String.valueOf(j));
    }
}
