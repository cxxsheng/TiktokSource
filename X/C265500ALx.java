package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkmicAudienceEnterMessageExtra")
/* renamed from: X.0ALx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265500ALx {

    @SerializedName("enter_user")
    public C265520ALz LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra{enterUser=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
