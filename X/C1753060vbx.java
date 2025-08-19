package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0vbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753060vbx {

    @SerializedName("support_timeout_report")
    public boolean LIZ = true;

    @SerializedName("get_group_member_sample")
    public float LIZIZ = 0.01f;

    @SerializedName("get_group_member_timeout")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("get_group_member_list_sample")
    public float LIZLLL = 1.0f;

    @SerializedName("get_group_member_list_timeout")
    public long LJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("get_group_member_list_and_user_sample")
    public float LJFF = 1.0f;

    @SerializedName("get_group_member_list_and_user_timeout")
    public long LJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("fix_account_switch")
    public boolean LJII = true;

    public final boolean LIZ() {
        return this.LJII;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }
}
