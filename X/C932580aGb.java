package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.xtab.newtab.response.FeedUpInsertLocation;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0aGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932580aGb {

    @SerializedName("item")
    public List<? extends FeedItem> LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("visit_type")
    public int LIZJ = -1;

    @SerializedName("insert_schema")
    public String LIZLLL;

    @SerializedName("insert_title")
    public String LJ;

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final List<FeedItem> LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final FeedUpInsertLocation LIZ() {
        if (this.LIZJ == 2) {
            return FeedUpInsertLocation.MY_APPOINT;
        }
        return FeedUpInsertLocation.OFTEN_WATCH;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFollowUpVisitData(items=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
