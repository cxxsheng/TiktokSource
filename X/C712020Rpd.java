package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEAudioTrackType;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackBusinessType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Rpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712020Rpd {
    public static final NLESegmentVideo LIZ(NLETrackSlot nLETrackSlot) {
        if (nLETrackSlot != null) {
            return NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        }
        return null;
    }

    public static final boolean LJIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (NLEAudioTrackType.BGM_TEMPLATE == nLETrack.LJJJLL()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (nLETrack.LJJJLZIJ() == NLETrackBusinessType.TEMPLATE) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILJJIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (LJIILLIIL(nLETrack) == NLETrackType.AUDIO && Intrinsics.areEqual(LIZIZ(nLETrack), "ORIGIN")) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILL(NLETrackSlot nLETrackSlot) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        if (nLETrackSlot == null || nLETrackSlot.LJJLIIIJILLIZJL() == null || (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) == null || nLESegmentVideoDynamicCast.getAVFile() == null) {
            return false;
        }
        return true;
    }

    public static final NLETrackType LJIILLIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackTypeLJJJZ = nLETrack.LJJJZ();
        NLETrackType nLETrackType = NLETrackType.NONE;
        if (nLETrackTypeLJJLJ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJLJ);
            return nLETrackTypeLJJLJ;
        }
        if (nLETrackTypeLJJJZ != nLETrackType) {
            Intrinsics.checkNotNull(nLETrackTypeLJJJZ);
            return nLETrackTypeLJJJZ;
        }
        return nLETrackType;
    }

    public static final String LIZIZ(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gauty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LIZJ(NLETrackSlot nLETrackSlot) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gauty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LIZLLL(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gbus", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJ(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gefty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJFF(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gfilty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Float LJI(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("slot_mute_flag")) {
            return null;
        }
        try {
            String extra = nLETrackSlot.getExtra("slot_mute_flag");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            objCreateFailure = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gmutvfla", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Float) obj;
    }

    public static final String LJII(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gpre13uuid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIIIIZZ(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "grew2ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIIIZ(NLETrackSlot nLETrackSlot) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gstiid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final String LJIIJ(NLETrack nLETrack) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gstity", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Float LJIIJJI(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Object obj = null;
        if (!nLETrackSlot.hasExtra("slot_volume_multiple")) {
            return null;
        }
        try {
            String extra = nLETrackSlot.getExtra("slot_volume_multiple");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            objCreateFailure = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "gvomul1fac1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Float) obj;
    }

    public static final void LJIIZILJ(NLETrack nLETrack, String audioType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        nLETrack.setExtra("AudioTrackType", audioType);
    }

    public static final void LJIJ(NLETrack nLETrack, String filterType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        nLETrack.setExtra("FilterTrackType", filterType);
    }

    public static final void LJIJI(NLEStyCanvas nLEStyCanvas, boolean z) {
        Intrinsics.checkNotNullParameter(nLEStyCanvas, "<this>");
        nLEStyCanvas.setExtra("IS_SCENE_CANVAS_DMT", String.valueOf(z));
    }

    public static final void LJIJJLI(String stickerID, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(stickerID, "stickerID");
        nLETrackSlot.setExtra("d_stickerId", stickerID);
    }

    public static final void LJIL(NLETrack nLETrack, String stickerType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        nLETrack.setExtra("StickerTrackType", stickerType);
    }

    public static final void LJIJJ(NLETrack nLETrack, String str) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (str != null && str.length() != 0) {
            nLETrack.setExtra("presetUUIDs", str);
        }
    }

    public static final void LJJ(NLETrackSlot nLETrackSlot, Float f) {
        String string;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        if (f != null) {
            string = f.toString();
        } else {
            string = null;
        }
        nLETrackSlot.setExtra("slot_volume_multiple", string);
    }
}
