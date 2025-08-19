package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0HwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461370HwK {

    @SerializedName("act_base")
    public String LIZ;

    @SerializedName("act_data")
    public String LIZIZ;

    @SerializedName("activity_infos")
    public List<C461440HwR> LIZJ;

    @SerializedName("is_app_login")
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonResp{actBase='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", actData='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", activityInfos=");
        sb.append(this.LIZJ);
        sb.append(", isAppLogin=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
