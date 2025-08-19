package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0veh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754760veh {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "删除后，该会话的所有聊天数据将被清除，无法恢复，本次操作无法撤回";

    @SerializedName("btn_ok")
    public String LIZJ = "删除并清空聊天";

    @SerializedName("btn_cancel")
    public String LIZLLL = "取消";

    @SerializedName("btn_group_only_delete")
    public String LJ = "仅删除";

    @SerializedName("has_money_tips")
    public String LJFF = "过去 24 小时内，你有 %s 个未处理的转账 / 红包，是否删除聊天？";

    @SerializedName("has_money_btn_ok")
    public String LJI = "删除并清空聊天";

    @SerializedName("has_money_btn_handle")
    public String LJII = "去处理";

    @SerializedName("has_money_tips_quit_group")
    public String LJIIIIZZ = "过去 24 小时内，你有 %s 个未处理的转账 / 红包，是否退出？";

    @SerializedName("has_money_btn_ok_quit_group")
    public String LJIIIZ = "删除并退出";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }
}
