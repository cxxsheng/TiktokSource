package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0imn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1260060imn {

    @SerializedName("enable_feature")
    public boolean LIZ;

    @SerializedName("init_leak_count")
    public int LIZIZ;

    @SerializedName("enable_dump_system_key_table")
    public boolean LIZJ;

    @SerializedName("enable_upload_system_key_table")
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PthreadKeyParams{enable_feature=");
        sb.append(this.LIZ);
        sb.append(", init_leak_count=");
        sb.append(this.LIZIZ);
        sb.append(", enable_dump_system_key_table=");
        sb.append(this.LIZJ);
        sb.append(", enable_upload_system_key_table=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
