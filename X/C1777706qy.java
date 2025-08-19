package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1777706qy {

    @SerializedName("text_before_action")
    public String LIZ;

    @SerializedName("text_after_action")
    public String LIZIZ;

    @SerializedName("authentication_info")
    public String LIZJ;

    @SerializedName("edit_script")
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReCommendConfig{buttonBeforeText='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", buttonAfterText='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", authInfo='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", editScript='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1777706qy(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
