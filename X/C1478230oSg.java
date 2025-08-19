package X;

import com.bytedance.android.live.broadcastgame.xplay.screendetect.XplayAudienceScreenDetector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478230oSg {
    public static AbstractC1478190oSc LIZ(C1478200oSd screenDetectorParams) {
        Intrinsics.checkNotNullParameter(screenDetectorParams, "screenDetectorParams");
        if (screenDetectorParams.LIZ) {
            return new C1478180oSb(screenDetectorParams);
        }
        return new XplayAudienceScreenDetector(screenDetectorParams);
    }
}
