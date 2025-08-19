package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405101Iyn {

    @SerializedName("teen_router_add_interceptor")
    public final boolean LIZ;

    @SerializedName("teen_router_open_intercept")
    public final boolean LIZIZ;

    @SerializedName("teen_router_url_white_list")
    public final List<String> LIZJ;

    @SerializedName("teen_router_url_black_list")
    public final List<String> LIZLLL;

    @SerializedName("teen_router_url_redirect_list")
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2405101Iyn)) {
            return false;
        }
        C2405101Iyn c2405101Iyn = (C2405101Iyn) obj;
        return this.LIZ == c2405101Iyn.LIZ && this.LIZIZ == c2405101Iyn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2405101Iyn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2405101Iyn.LIZLLL) && Intrinsics.areEqual(this.LJ, c2405101Iyn.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouterInterceptorConfig(addInterceptor=");
        sb.append(this.LIZ);
        sb.append(", openIntercept=");
        sb.append(this.LIZIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZJ);
        sb.append(", blackList=");
        sb.append(this.LIZLLL);
        sb.append(", redirectList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public C2405101Iyn() {
        this(true, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//teenage", "//teenagermode", "/ucenter_web", "//about_activity", "//setting/diskManager", "//settimelock", "//wallet", "//webview", "//webcast_webview", "//lynxview", "//webcast_lynxview", "//bullet", "//bullet/activity", "//microapp", "//ironman/landing_page", "//verify", "//user/banned", "//authorizedy", "//main", "//deeplink/handler", "//aweme/closefriends/splash", "//aweme/im/widget_splash", "//aweme/follow_relation/widget_splash", "//shortcut", "//bind_phone", "//rebind_phone", "//profile/editv3", "//profile/crop", "//user/header/preview", "//timelock", "//compliance", "/douyin_agreement", "/personal_recommend", "/ky/web", "//aweme/push_verify", "//aweme/twice_account_handle"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//detail", "//aweme/detail", "//music/detail", "//image_detail", "//lv/detail", "//mix/detail", "//mix/playback", "//video/flashback", "//setting", "//privacy/setting", "//notification", "//notification_fans", "//user/profile", "//profile/contact_guide", "//profile_edit", "//profile_edit_card_entry_v2", "//user/change_username", "//search/trending", "//search/visual", "//hotspot", "//hot/spot", "//aweme/closefriends/moments", "//skylight/disable_close_friends_guide", "//friends/visitor_list", "/add_friends", "//familiar/profilevisitor", "//nearby/select/nearby", "//following/recent_update", "//following/skylight/unread_list", "//following/group", "//following/clean", "//im/send_interactive_emoji", "//im/send_avatar_emoji", "//im/media_browser_display", "//chat/message", "//challenge/detail", "//aweme/challenge/detail", "//aweme/advanced/editor", "//openRecord", "//studio/composer", "//mall/xtab", "//xtab/jump", "//aweme/scan", "//poi/", "//webcast_room", "//basic_func/main", "//teen_new_intro_page", "//topic/interactive/detail", "//pad_cinema_filter", "//antiaddict/previewvideo", "//ecomcs_im/", "//novel_business", "//radar", "//gamecp_game_zone", "//playlet/detail", "//stickers/detail", "//videocut/detail", "?fe_data=&extra="}), CollectionsKt__CollectionsKt.emptyList());
    }

    public C2405101Iyn(boolean z, boolean z2, List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}
