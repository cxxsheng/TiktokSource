package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyFeedStyleConfig;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979800bUl {
    public final NearbyFeedStyleConfig LIZ;
    public final C979780bUj LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979800bUl)) {
            return false;
        }
        C979800bUl c979800bUl = (C979800bUl) obj;
        return Intrinsics.areEqual(this.LIZ, c979800bUl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c979800bUl.LIZIZ);
    }

    public final int hashCode() {
        NearbyFeedStyleConfig nearbyFeedStyleConfig = this.LIZ;
        int iHashCode = (nearbyFeedStyleConfig == null ? 0 : nearbyFeedStyleConfig.hashCode()) * 31;
        C979780bUj c979780bUj = this.LIZIZ;
        return iHashCode + (c979780bUj != null ? c979780bUj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedConfigModel(feedStyleConfig=");
        sb.append(this.LIZ);
        sb.append(", feedDualRefreshPlayConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NearbyFeedStyle LIZ() {
        Integer numLIZJ;
        NearbyFeedStyleConfig nearbyFeedStyleConfig = this.LIZ;
        NearbyFeedStyle nearbyFeedStyle = null;
        if (nearbyFeedStyleConfig == null || (numLIZJ = nearbyFeedStyleConfig.LIZJ()) == null) {
            return null;
        }
        try {
            nearbyFeedStyle = NearbyFeedStyle.values()[numLIZJ.intValue()];
            return nearbyFeedStyle;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.mo.nea154", "gfesty", "java/lang/Exception", ProfileManager.VERSION);
            return nearbyFeedStyle;
        }
    }

    public C979800bUl(NearbyFeedStyleConfig nearbyFeedStyleConfig, C979780bUj c979780bUj) {
        this.LIZ = nearbyFeedStyleConfig;
        this.LIZIZ = c979780bUj;
    }
}
