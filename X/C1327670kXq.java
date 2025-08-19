package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.List;
import java.util.Map;

/* renamed from: X.0kXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327670kXq {

    @SerializedName("task_list")
    public final List<C19508511Ea> LIZ;

    @SerializedName("nickname_hint_default")
    public final String LIZJ;

    @SerializedName("nickname_hint_dict")
    public final Map<String, String> LIZLLL;

    @SerializedName("max_task_count")
    public final int LIZIZ = 3;

    @SerializedName("delete_last_post_display_task")
    public final boolean LJ = true;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C19508511Ea> LIZLLL() {
        return this.LIZ;
    }

    public final String LIZJ() {
        String str;
        String strValueOf = String.valueOf(AccountProxyService.userService().getCurUser().recommendAgeStage);
        Map<String, String> map = this.LIZLLL;
        String str2 = "";
        if (map == null || (str = map.get(strValueOf)) == null) {
            str = "";
        }
        if (str.length() == 0) {
            String str3 = this.LIZJ;
            if (str3 != null) {
                str2 = str3;
            }
            str = str2;
        }
        if (str.length() == 0) {
            return "大家怎么喊你？";
        }
        return str;
    }
}
