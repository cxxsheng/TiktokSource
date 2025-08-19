package X;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.15bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20596615bt extends ECApiData {

    @SerializedName("coupon_explain")
    public String a;

    @SerializedName("coupon_metas")
    public List<C0OPH> b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C20597415c1 c;

    @SerializedName("page")
    public int d;

    @SerializedName("has_more")
    public boolean e;

    @SerializedName("current_coupon_id")
    public String f;

    @SerializedName("allow_set_coupons")
    public boolean g;
}
