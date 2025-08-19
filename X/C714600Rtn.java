package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714600Rtn implements InterfaceC716880RxT<ClipTrimDecoration> {
    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ClipTrimDecoration LIZIZ(NLETrackSlot clip) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(clip, "clip");
        if (NLESegmentMV.LIZ(clip.LJJLIIIJILLIZJL()) != null) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "ClipTrimFetcher";
        if (z) {
            NLESegmentMV nLESegmentMVLIZ = NLESegmentMV.LIZ(clip.LJJLIIIJILLIZJL());
            Intrinsics.checkNotNull(nLESegmentMVLIZ);
            long j = 1000;
            long timeClipStart = nLESegmentMVLIZ.getTimeClipStart() / j;
            long timeClipEnd = nLESegmentMVLIZ.getTimeClipEnd() / j;
            long jLJIIJJI = clip.LJIIJJI() / j;
            long jLIZIZ = clip.LIZIZ() / j;
            if (clip.hasExtra("trim_from")) {
                try {
                    String extra = clip.getExtra("trim_from");
                    String str4 = extra;
                    if (extra == null) {
                        str4 = "ClipTrimFetcher";
                    }
                    Result.m1866constructorimpl(str4);
                    str2 = str4;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.sce5.dec9.cli22.ClipTrimFetcher", "rebuildFromClip", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str2 = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(str2)) {
                    str3 = str2;
                }
                str3 = str3;
            }
            return new ClipTrimDecoration(1.0f, timeClipStart, timeClipEnd, jLJIIJJI, jLIZIZ, str3);
        }
        NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(clip);
        Intrinsics.checkNotNull(nLESegmentVideoLIZ);
        long j2 = 1000;
        long timeClipStart2 = nLESegmentVideoLIZ.getTimeClipStart() / j2;
        long timeClipEnd2 = nLESegmentVideoLIZ.getTimeClipEnd() / j2;
        long jLJIIJJI2 = clip.LJIIJJI() / j2;
        long jLIZIZ2 = clip.LIZIZ() / j2;
        float absSpeed = nLESegmentVideoLIZ.getAbsSpeed();
        if (clip.hasExtra("trim_from")) {
            try {
                String extra2 = clip.getExtra("trim_from");
                String str5 = extra2;
                if (extra2 == null) {
                    str5 = "ClipTrimFetcher";
                }
                Result.m1866constructorimpl(str5);
                str = str5;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.ba.sce5.dec9.cli22.ClipTrimFetcher", "rebuildFromClip", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                str = objCreateFailure2;
            }
            if (!Result.m1872isFailureimpl(str)) {
                str3 = str;
            }
            str3 = str3;
        }
        return new ClipTrimDecoration(absSpeed, timeClipStart2, timeClipEnd2, jLJIIJJI2, jLIZIZ2, str3);
    }
}
