package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0U5B, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5B {

    @SerializedName(Constants.APP_ID)
    public Long LIZ;

    @SerializedName("region_key")
    public String LIZIZ;

    @SerializedName("category_id")
    public Integer LIZJ;

    @SerializedName("name")
    public String LIZLLL;

    @SerializedName("icon_uri")
    public String LJ;

    @SerializedName("data_infos")
    public C0U5A LJFF;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final C0U5A LIZIZ() {
        return this.LJFF;
    }

    public C0U5B() {
        this(0L, "", 0, "", "", null);
    }

    public C0U5B(Long l, String str, Integer num, String str2, String str3, C0U5A c0u5a) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c0u5a;
    }
}
