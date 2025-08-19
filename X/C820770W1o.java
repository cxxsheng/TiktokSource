package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0W1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820770W1o {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "";

    @SerializedName("subtitle")
    public String LIZIZ = "";

    @SerializedName("value")
    public int LIZJ;

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZ() {
        return BrandService.INSTANCE.getString(this.LIZIZ);
    }

    public final String LIZIZ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }

    public final void LJFF(int i) {
        this.LIZJ = i;
    }
}
