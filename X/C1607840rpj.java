package X;

import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0rpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607840rpj {

    @SerializedName("banner_has_paid")
    public boolean LIZ;

    @SerializedName("ticket_purchase_schema")
    public String LIZIZ = "";

    @SerializedName("badge_text_config")
    public String LIZJ = "";

    @SerializedName("dress_list_text")
    public DressListTextConfig LIZLLL;

    @SerializedName("cover_info")
    public List<? extends VSMsgBoardDress> LJ;

    @SerializedName("badge_info")
    public List<? extends VSMsgBoardDress> LJFF;

    public final List<VSMsgBoardDress> LIZ() {
        return this.LJFF;
    }

    public final DressListTextConfig LIZIZ() {
        return this.LIZLLL;
    }

    public final List<VSMsgBoardDress> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }
}
