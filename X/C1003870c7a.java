package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003870c7a {
    public final NearbyPageType LIZ;
    public final Keva LIZIZ;
    public boolean LIZJ;
    public NearbyBubbleStruct LIZLLL;
    public NearbyTabDotInfo LJ;
    public int LJFF;
    public int LJI;
    public final ConcurrentHashMap<Integer, BubbleAutoRefreshFeedInfo> LJII;
    public Map<String, String> LJIIIIZZ;

    public final NearbyBubbleStruct LIZ(int i) {
        NearbyBubbleStruct nearbyBubbleStruct = this.LIZLLL;
        if (nearbyBubbleStruct == null || nearbyBubbleStruct.getTypeSafety() != i) {
            return null;
        }
        return nearbyBubbleStruct;
    }

    public C1003870c7a(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = C1002590c5W.LIZJ(pageType, "nearby_bubble_guide");
        this.LIZJ = true;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = new ConcurrentHashMap<>();
    }

    public final void LIZJ(long j) {
        BubbleAutoRefreshFeedInfo bubbleAutoRefreshFeedInfo = this.LJII.get(2);
        if (bubbleAutoRefreshFeedInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateExpirationTime: bubbleType = ");
            sb.append(2);
            sb.append(", expirationTime = ");
            sb.append(j);
            CrashlyticsWrapper.log("NearbyBubbleHelper", StringBuilderCache.release(sb));
            bubbleAutoRefreshFeedInfo.setExpirationTime(j);
        }
    }

    public final void LIZIZ(int i, BubbleAutoRefreshFeedInfo bubbleAutoRefreshFeedInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoRefresh: bubbleType = ");
        sb.append(i);
        sb.append(", data = ");
        sb.append(bubbleAutoRefreshFeedInfo);
        CrashlyticsWrapper.log("NearbyBubbleHelper", StringBuilderCache.release(sb));
        if (bubbleAutoRefreshFeedInfo == null) {
            if (this.LJII.containsKey(Integer.valueOf(i))) {
                this.LJII.remove(Integer.valueOf(i));
                return;
            }
            return;
        }
        if (i == 2) {
            long j = this.LIZIZ.getLong("nearby_mall_auto_refresh_last_time", 0L);
            C033W.LIZ.getClass();
            SettingsManager settingsManager = SettingsManager.getInstance();
            C033V c033v = C033W.LIZIZ;
            C033V c033v2 = (C033V) settingsManager.getValueSafely("nearby_mall_bubble_settings_for_test", C033V.class, c033v);
            if (c033v2 != null) {
                c033v = c033v2;
            }
            if (j + c033v.LIZ() >= System.currentTimeMillis()) {
                CrashlyticsWrapper.log("NearbyBubbleHelper", "AutoRefresh: time offset, can not set auto refresh");
                if (this.LJII.containsKey(Integer.valueOf(i))) {
                    this.LJII.remove(Integer.valueOf(i));
                    return;
                }
                return;
            }
        }
        this.LJII.put(Integer.valueOf(i), bubbleAutoRefreshFeedInfo);
    }
}
