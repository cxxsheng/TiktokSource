package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0aIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933620aIH {

    @SerializedName("preview_data")
    public C288390BBy<FeedItem, FeedExtra> LIZ;

    @SerializedName("component")
    public List<C933710aIQ> LIZIZ;

    @SerializedName("watch_layer")
    public int LIZJ = -1;

    @SerializedName("need_pin")
    public boolean LIZLLL;

    public final List<C933710aIQ> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final C288390BBy<FeedItem, FeedExtra> LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }
}
