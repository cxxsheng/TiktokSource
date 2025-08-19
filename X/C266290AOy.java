package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0AOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266290AOy {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("schema_url")
    public String LIZJ;

    @SerializedName("sub_type")
    public int LIZLLL;

    @SerializedName("pigeon_hint")
    public String LJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopNotice{content='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", schemaUrl='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", subType=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
