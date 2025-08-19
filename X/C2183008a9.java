package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.08a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2183008a9 extends C2184208aL {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("unitText")
    public final String LJ;

    @SerializedName("pricePrefixText")
    public final String LJFF;

    @SerializedName("priceText")
    public final String LJI;

    @SerializedName("contentVOList")
    public final List<C2182908a8> LJII;

    public final List<C2182908a8> LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJ;
    }
}
