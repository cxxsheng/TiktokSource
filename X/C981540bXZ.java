package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0bXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981540bXZ {
    public boolean LIZ;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;

    public final void LIZ(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP:");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyFullRecognition", StringBuilderCache.release(sb));
        this.LIZJ = true;
        LIZIZ(c1690660tzJ);
    }

    public final void LIZIZ(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page resume:");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyFullRecognition", StringBuilderCache.release(sb));
        if (this.LIZ && c1690660tzJ != null && (c1690660tzJ.LIZ == -1 || c1690660tzJ.LIZ == 1)) {
            log.d("NearbyFullRecognition", "mob back");
            C1002310c54.LIZJ("life_back_to_homepage", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", "homepage_fresh")));
        }
        this.LIZ = false;
    }
}
