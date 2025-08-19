package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.ktv_profit.PersonalKaraokeAnchorGetSongInfoResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* renamed from: X.0A0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259960A0p {

    @SerializedName("song")
    public final KtvMusic LIZ;

    @SerializedName("sung_count")
    public final long LIZIZ;

    public final KtvMusic LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }
}
