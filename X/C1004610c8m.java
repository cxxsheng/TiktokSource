package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004610c8m {
    public final NearbyPageType LIZ;
    public C1004670c8s LIZIZ;
    public PthreadTimer LIZJ;
    public ConcurrentHashMap<String, String> LIZLLL;
    public HashMap<String, String> LJ;
    public NearbyGeneralBubbleStruct LJFF;

    public C1004610c8m(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelDotDismissAutoTask: reason=");
        sb.append(str);
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
        C1004670c8s c1004670c8s = this.LIZIZ;
        if (c1004670c8s != null) {
            c1004670c8s.cancel();
        }
    }

    public final void LIZIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        String bubbleId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set bubble id = ");
        if (nearbyGeneralBubbleStruct != null) {
            bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
        } else {
            bubbleId = null;
        }
        sb.append(bubbleId);
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
        this.LJFF = nearbyGeneralBubbleStruct;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
