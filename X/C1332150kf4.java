package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.ktv_profit.PersonalKaraokeAnchorGetItemListResponse.ResponseData")
/* renamed from: X.0kf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332150kf4 {

    @SerializedName("feed_items")
    public List<C1332130kf2> LIZ;

    @SerializedName("has_more")
    public boolean LIZIZ;

    public final List<C1332130kf2> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(List<C1332130kf2> list) {
        this.LIZ = list;
    }

    public final void LIZLLL(boolean z) {
        this.LIZIZ = z;
    }
}
