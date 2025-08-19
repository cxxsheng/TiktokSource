package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.BattleUserInfo.BaseUserInfo")
/* renamed from: X.0AHW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHW {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("open_id")
    public String LIZIZ;

    @SerializedName("nick_name")
    public String LIZJ;

    @SerializedName("avatar_thumb")
    public ImageModel LIZLLL;

    @SerializedName("gender")
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User{uid=");
        sb.append(this.LIZ);
        sb.append(", name='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
