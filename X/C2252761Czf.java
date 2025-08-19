package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room.LiveTabResponse.ReplayItem")
/* renamed from: X.1Czf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252761Czf {

    @SerializedName("episode")
    public Episode LIZ;

    @SerializedName("commerce_data")
    public C2252811Czk LIZIZ;

    @SerializedName("room_create_time")
    public long LIZJ;

    public final C2252811Czk LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final Episode LIZJ() {
        return this.LIZ;
    }
}
