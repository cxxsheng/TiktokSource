package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.03hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C957403hx extends C1207320hPj {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a = "查看更多";

    @SerializedName("search_id")
    public String b;

    @SerializedName("fold_id_list")
    public List<String> c;

    public final List<String> LIZIZ() {
        return this.c;
    }

    public final String getSearchId() {
        return this.b;
    }

    public final String getTitle() {
        return this.a;
    }
}
