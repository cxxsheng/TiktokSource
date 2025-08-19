package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.07Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1898007Ot {

    @SerializedName("link_info")
    public VSLinkedRoomInfo LIZ;

    @SerializedName("room_episode_map")
    public Map<Long, ? extends Episode> LIZIZ;

    public final VSLinkedRoomInfo LIZ() {
        return this.LIZ;
    }

    public final Map<Long, Episode> LIZIZ() {
        return this.LIZIZ;
    }
}
