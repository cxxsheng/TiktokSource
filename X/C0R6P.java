package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.shortvideo.sticker.AudioGraph;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R6P, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R6P {
    public static final boolean LIZ(String str) {
        AudioGraph audioGraph;
        String strLIZLLL = C699860RQn.LIZLLL(str, "audio_graph");
        if (strLIZLLL == null || (audioGraph = (AudioGraph) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), strLIZLLL, AudioGraph.class)) == null || !audioGraph.enableMusic()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(String str) {
        AudioGraph audioGraph;
        String strLIZLLL = C699860RQn.LIZLLL(str, "audio_graph");
        if (strLIZLLL == null || (audioGraph = (AudioGraph) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), strLIZLLL, AudioGraph.class)) == null) {
            return false;
        }
        return Intrinsics.areEqual(audioGraph.getUseOutput(), Boolean.TRUE);
    }
}
