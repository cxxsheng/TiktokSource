package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548350LVu {
    public static final C548350LVu LIZ = new C548350LVu();
    public static volatile boolean LIZIZ;

    public static int LIZ(int i) {
        int i2 = (i / 1000) * 1000;
        if (i2 + LivePhotoEditExperiments.DEFAULT < i) {
            return i2 + 1000;
        }
        return i2;
    }

    public static long LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.exists() && file.isFile()) {
            return file.lastModified();
        }
        return 0L;
    }

    public static String LIZJ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        String strLJ = nLESegmentVideoDynamicCast.getPlayResource().LJ();
        Intrinsics.checkNotNull(strLJ);
        if (strLJ.length() > 0) {
            Intrinsics.checkNotNull(strLJ);
            return strLJ;
        }
        String strLJ2 = nLESegmentVideoDynamicCast.getResource().LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
        return strLJ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ae  */
    /* JADX WARN: Type inference failed for: r18v0, types: [X.0LVc] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0LVb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r35, java.util.List r36, android.util.Size r37, com.ss.ugc.android.editor.track.frame.VideoFrameCache r38, final kotlin.jvm.functions.Function2 r39, kotlin.coroutines.Continuation r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C548350LVu.LIZLLL(java.lang.String, java.util.List, android.util.Size, com.ss.ugc.android.editor.track.frame.VideoFrameCache, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
