package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305700jyP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("preload_list")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1305700jyP) {
            return CheckNpe.checkEqual(((C1305700jyP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenColdLaunchPreloadExp$PreloadConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1305700jyP() {
        this(false, CollectionsKt__CollectionsKt.mutableListOf("avatar_tab", "normal_tab", "publish_tab", "TeenBaseFeedFragment_createPreloadScene", "TeenMainActivity_onCreate_suspendRecommendFeed", "TeenMainActivity_prepareAweme", "TeenRecommendFeedPresenter_getPreCacheDataFromServer", "TeenRecommendFeedPresenter_refreshUsePreCache_getPreCacheDataFromServer", "TeenCacheHelper_PBStore", "TeenCacheHelper_PBFetch", "TeenCacheHelper_PBDownload", "TeenRecommendPreCacheManager_delaySevenDays"));
    }

    public C1305700jyP(boolean z, List<String> preloadList) {
        Intrinsics.checkNotNullParameter(preloadList, "preloadList");
        this.LIZ = z;
        this.LIZIZ = preloadList;
    }
}
