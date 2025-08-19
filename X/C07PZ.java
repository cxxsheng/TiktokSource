package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RcmdUser")
/* renamed from: X.07PZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PZ {

    @SerializedName("user")
    public String LIZ;

    @SerializedName("text_before_action")
    public String LIZIZ;

    @SerializedName("text_after_action")
    public String LIZJ;

    @SerializedName("authentication_info")
    public String LIZLLL;

    @SerializedName("edit_script")
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RcmUser{user='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", buttonBeforeText='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", buttonAfterText='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", authInfo='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", editScript='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
