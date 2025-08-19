package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0LIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544840LIh {

    @SerializedName("client_key")
    public String LIZ;

    @SerializedName(Constants.APP_ID)
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("image_id")
    public String LIZLLL;

    @SerializedName("ma_schema_path")
    public String LJ;

    @SerializedName("ma_schema_query")
    public String LJFF;

    @SerializedName("third_app_schema")
    public String LJI;

    public C544840LIh() {
        this(null, null, null, null, null, null, null);
    }

    public C544840LIh(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
