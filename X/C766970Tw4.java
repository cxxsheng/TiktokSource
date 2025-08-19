package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766970Tw4 {
    @LivePhotoRuntimeMode
    public static final int LIZ(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (nLETrack.hasExtra("dy_live_photo_mode")) {
            String extra = nLETrack.getExtra("dy_live_photo_mode");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            return Integer.parseInt(extra);
        }
        return 0;
    }
}
