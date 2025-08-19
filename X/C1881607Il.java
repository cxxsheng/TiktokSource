package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* renamed from: X.07Il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1881607Il {

    @SerializedName("user_info")
    public User LIZ;

    @SerializedName("is_anchor_assign")
    public boolean LIZIZ;

    @SerializedName("visit_status")
    public String LIZJ;

    @SerializedName("total_score")
    public int LIZLLL;

    @SerializedName("in_room")
    public boolean LJ;

    @SerializedName("prompt_total_score")
    public String LJFF;

    @SerializedName("privileges")
    public List<Integer> LJI;

    @IgnoreProtoFieldCheck
    @IgnoreProtoDecode
    public boolean LJII = true;

    public final boolean LIZ() {
        List<Integer> list = this.LJI;
        if (list != null && list.contains(2)) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(List<Integer> list, boolean z) {
        if (z) {
            if (!list.contains(2)) {
                list.add(2);
            }
        } else {
            if (!list.contains(2)) {
                return;
            }
            list.removeAll(Collections.singletonList(2));
        }
    }
}
