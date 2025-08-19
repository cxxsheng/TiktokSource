package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;

/* renamed from: X.0m0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384130m0u {

    @SerializedName("data_type")
    public int LIZ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public Comment LIZIZ;

    @SerializedName("digg")
    public C1383950m0c LIZJ;

    @SerializedName("view")
    public BrowseItem LIZLLL;

    @SerializedName("coin")
    public C1384150m0w LJ;

    @SerializedName("gold_like")
    public C1384160m0x LJFF;

    public final C1384150m0w LIZ() {
        return this.LJ;
    }

    public final Comment LIZIZ() {
        return this.LIZIZ;
    }

    public final C1383950m0c LIZJ() {
        return this.LIZJ;
    }

    public final C1384160m0x LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final BrowseItem LJFF() {
        return this.LIZLLL;
    }
}
