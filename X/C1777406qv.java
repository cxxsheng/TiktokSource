package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1777406qv {

    @SerializedName("type")
    public long LIZ;

    @SerializedName("room")
    public Room LIZIZ;

    @SerializedName("user")
    public User LIZJ;
    public C1777706qy LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendItemBean{type=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", user=");
        sb.append(this.LIZJ);
        sb.append(", reCommendConfig=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
