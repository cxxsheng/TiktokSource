package X;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.WireField;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Z9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899360Z9v {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;

    @SerializedName("link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String link;

    @SerializedName("url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String url;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        if (this.link != null) {
            sb.append(", link=");
            sb.append(this.link);
        }
        sb.replace(0, 2, "SearchV2NilTextStruct{");
        sb.append('}');
        return sb.toString();
    }
}
