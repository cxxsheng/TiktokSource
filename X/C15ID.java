package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15ID, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ID {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("subtitle")
    public String LIZIZ;

    @SerializedName("left_btn_title")
    public String LIZJ;

    @SerializedName("right_btn_title")
    public String LIZLLL;

    public C15ID() {
        this("", "", "暂不开启", "去开启");
    }

    public C15ID(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
