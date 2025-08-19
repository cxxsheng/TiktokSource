package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.VideoQuality;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199011AvA {
    public static Quality LIZ(C2199011AvA c2199011AvA, String str) {
        c2199011AvA.getClass();
        int i = 0;
        if (Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT)) {
            VideoQuality.Companion.getClass();
            VideoQuality[] videoQualityArrValues = VideoQuality.values();
            int length = videoQualityArrValues.length;
            while (i < length) {
                VideoQuality videoQuality = videoQualityArrValues[i];
                if (Intrinsics.areEqual(videoQuality.getDefinition(), (Object) null)) {
                    return C2199041AvD.LIZ(videoQuality);
                }
                i++;
            }
            return null;
        }
        Quality[] qualityArrValues = Quality.values();
        int length2 = qualityArrValues.length;
        while (i < length2) {
            Quality quality = qualityArrValues[i];
            if (Intrinsics.areEqual(quality.getServerKey(), str)) {
                return quality;
            }
            i++;
        }
        return null;
    }
}
