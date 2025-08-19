package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011510cJu {
    public Aweme LIZ;
    public final C1011530cJw LIZIZ;
    public final C1007450cDM LIZJ;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardVHStats(scene=");
        PoiDcardStruct poiDcardStruct = this.LIZ.poiDcardStruct;
        if (poiDcardStruct != null) {
            str = poiDcardStruct.scene;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", insertStats=");
        sb.append(this.LIZIZ);
        sb.append(", exposureStats=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1011510cJu(Aweme aweme, C1011530cJw insertStats, C1007450cDM exposureStats) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(insertStats, "insertStats");
        Intrinsics.checkNotNullParameter(exposureStats, "exposureStats");
        this.LIZ = aweme;
        this.LIZIZ = insertStats;
        this.LIZJ = exposureStats;
    }
}
