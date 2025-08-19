package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325420kUD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String musicId, String groupId, String authorId, String templateType, String templateId, String enterFrom, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("music_id", musicId);
        pairArr[1] = TuplesKt.to("group_id", groupId);
        pairArr[2] = TuplesKt.to("author_id", authorId);
        pairArr[3] = TuplesKt.to("template_type", templateType);
        if (Intrinsics.areEqual(templateType, "jianying")) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        pairArr[4] = TuplesKt.to(str, templateId);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[5] = TuplesKt.to("is_videocut_ready", str2);
        pairArr[6] = TuplesKt.to("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("template_card_click", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "mobTemplateCardClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LIZIZ(String musicId, String groupId, String authorId, String templateType, String templateId, String enterFrom, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("music_id", musicId);
        pairArr[1] = TuplesKt.to("group_id", groupId);
        pairArr[2] = TuplesKt.to("author_id", authorId);
        pairArr[3] = TuplesKt.to("template_type", templateType);
        if (Intrinsics.areEqual(templateType, "jianying")) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        pairArr[4] = TuplesKt.to(str, templateId);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[5] = TuplesKt.to("is_videocut_ready", str2);
        pairArr[6] = TuplesKt.to("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("template_card_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "mobTemplateCardShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
