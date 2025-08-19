package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766980Tw5 {
    public static final boolean LIZ(NLETrack nLETrack, TrackModel trackModel) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        if (trackModel.isMainTrackModel()) {
            return nLETrack.LJJLIIIJ();
        }
        return Intrinsics.areEqual(C766930Tw0.LIZ(nLETrack), trackModel.getTrackName());
    }
}
