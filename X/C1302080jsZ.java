package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.VideoType;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302080jsZ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(VideoType videoType) {
        int i = C1299490joO.LIZIZ[videoType.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    return "";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "official";
        }
        return "customized";
    }

    public static void LIZLLL(RemindType remindType, VideoType videoType, String enterFrom, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C1299490joO.LIZ[remindType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            str3 = "rest_alert_video_setting_show";
        } else {
            str3 = "sleep_alert_video_setting_show";
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("video_type", LIZ(videoType));
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("pre_page", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[3] = TuplesKt.to("video_tag", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "mobVideoShow", "(Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/RemindType;Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(RemindType remindType, VideoType videoType, String enterFrom, String str, String str2, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C1299490joO.LIZ[remindType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            str4 = "rest_alert_style_setting_confirm";
        } else {
            str4 = "sleep_alert_style_setting_confirm";
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("video_type", LIZ(videoType));
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("group_id", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[3] = TuplesKt.to("pre_page", str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[4] = TuplesKt.to("video_tag", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "mobVideoConfirmClick", "(Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/RemindType;Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(RemindType remindType, VideoType videoType, String enterFrom, String str, String saveStatus, String titleContent, String str2, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(saveStatus, "saveStatus");
        Intrinsics.checkNotNullParameter(titleContent, "titleContent");
        int i = C1299490joO.LIZ[remindType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            str4 = "rest_alert_content_save_status";
        } else {
            str4 = "sleep_alert_content_save_status";
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("video_type", LIZ(videoType));
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("group_id", str);
        pairArr[3] = TuplesKt.to("title_type", "");
        pairArr[4] = TuplesKt.to("save_status", saveStatus);
        pairArr[5] = TuplesKt.to("title_content", titleContent);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[6] = TuplesKt.to("pre_page", str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[7] = TuplesKt.to("video_tag", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "mobVideoSelectState", "(Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/RemindType;Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
