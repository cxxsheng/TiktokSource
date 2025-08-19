package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087460eIP {

    @SerializedName("support_scenes")
    public final List<String> LIZ;

    @SerializedName("column_with_max_row_dict")
    public final Map<String, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1087460eIP)) {
            return false;
        }
        C1087460eIP c1087460eIP = (C1087460eIP) obj;
        return Intrinsics.areEqual(this.LIZ, c1087460eIP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1087460eIP.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, Integer> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMAbSharePanelVerticalSettingsConfig(supportScene=");
        sb.append(this.LIZ);
        sb.append(", rowDict=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C1087460eIP() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{SharePanelScene.FEED_SHARE_PANEL.getScene(), SharePanelScene.FEED_AD_SHARE_PANEL.getScene(), SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene(), SharePanelScene.GROUP_SHARE_PANEL.getScene(), SharePanelScene.USER_CARD_SHARE_PANEL.getScene(), SharePanelScene.LONG_ARTICLE.getScene()}), MapsKt__MapsKt.mapOf(TuplesKt.to("3", 9), TuplesKt.to("4", 7)));
    }

    public C1087460eIP(List<String> list, Map<String, Integer> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
