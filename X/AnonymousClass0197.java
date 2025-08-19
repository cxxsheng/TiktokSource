package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0197, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0197 {

    @SerializedName("social_familiar_tab_show_recommend_friends_tab_title")
    public final String LIZ;

    @SerializedName("social_familiar_tab_show_recommend_friends_is_prior")
    public final Boolean LIZIZ;

    @SerializedName("social_familiar_tab_show_recommend_friends_is_prior_landing_when_no_dot")
    public final Boolean LIZJ;

    @SerializedName("profile_tab_recommend_dot_fetch_delay_time_ms")
    public final Integer LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0197() {
        this("添加朋友", Boolean.FALSE, Boolean.FALSE, 300);
    }

    public AnonymousClass0197(String str, Boolean bool, Boolean bool2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = num;
    }
}
