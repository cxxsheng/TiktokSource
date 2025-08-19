package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1IVN, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IVN {

    @SerializedName("page_title")
    public String LIZ;

    @SerializedName("tips_title")
    public String LIZIZ;

    @SerializedName("delete_action_title")
    public String LIZJ;

    @SerializedName("delete_action_confirm")
    public String LIZLLL;

    @SerializedName("recover_action_title")
    public String LJ;

    @SerializedName("recover_action_confirm")
    public String LJFF;

    @SerializedName("del_msg_action_title")
    public String LJI;

    @SerializedName("im_cloud_save_msg_duration")
    public long LJII = -1;

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final void LJIIIIZZ() {
        this.LJI = "此消息将从你的聊天记录删除，但其他人可见。\n它将在“设置 - 最近删除的聊天记录”中保留 7 天";
    }

    public final void LJIIIZ() {
        this.LIZLLL = "永久删除";
    }

    public final void LJIIJ() {
        this.LIZJ = "这些信息将被永久删除，不可恢复\n是否删除已选的会话消息？";
    }

    public final void LJIIJJI() {
        this.LJII = 31536000L;
    }

    public final void LJIIL() {
        this.LIZ = "最近删除";
    }

    public final void LJIILIIL() {
        this.LJFF = "恢复";
    }

    public final void LJIILJJIL() {
        this.LJ = "是否恢复已选的会话消息？";
    }

    public final void LJIILL() {
        this.LIZIZ = "最近删除中存放超过 7 天的会话将被自动永久删除";
    }
}
