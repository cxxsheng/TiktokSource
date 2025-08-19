package X;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Tej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756220Tej {
    public static final List<User> LIZIZ(ExtraMentionUserModel extraMentionUserModel) {
        Intrinsics.checkNotNullParameter(extraMentionUserModel, "<this>");
        List<Pair<String, String>> userList = extraMentionUserModel.getUserList();
        boolean z = !extraMentionUserModel.getUserList().isEmpty();
        ArrayList arrayList = null;
        if (z && userList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            Iterator<T> it = userList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                User user = new User();
                user.setUid((String) pair.getFirst());
                user.setNickname((String) pair.getSecond());
                arrayList.add(user);
            }
        }
        return arrayList;
    }

    public static final void LIZ(int i, String str) {
        if (str != null && str.length() != 0) {
            try {
                ICrashReportService iCrashReportServiceProvideCrashReportService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).monitorService().provideCrashReportService();
                switch (i) {
                    case 1:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_id", str);
                        break;
                    case 2:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_mv_id", str);
                        break;
                    case 3:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_filter_id", str);
                        break;
                    case 4:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_beauty_id", str);
                        break;
                    case 5:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_infosticker_id", str);
                        break;
                    case 6:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_resource_id", str);
                        break;
                    case 7:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_effect_id", str);
                        break;
                    case 8:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("effect_provider", str);
                        break;
                    case 9:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_record_tab_id", str);
                        break;
                    case 10:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_album_ov_id", str);
                        break;
                    case 11:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_multi_photo_ov_id", str);
                        break;
                    case 12:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_edit_slide_id", str);
                        break;
                    case 13:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_multi_photo_ov_type", str);
                        break;
                    case 14:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_edit_slide_type", str);
                        break;
                    case 15:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_pixel_plastic_follow_id", str);
                        break;
                    case 16:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_pixel_plastic_follow_type", str);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_detail_page_id", str);
                        break;
                    case 18:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_detail_page_type", str);
                        break;
                    case 19:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_record_id", str);
                        break;
                    case 20:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_resource_record_id", str);
                        break;
                    case 21:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_provider_record_id", str);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_edit_id", str);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_edit_template_id", str);
                        break;
                    case 24:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_edit_template_type", str);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_ai_id", str);
                        break;
                    case 26:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_resource_ai_id", str);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_beauty_record_id", str);
                        break;
                    case 28:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_beauty_resource_record_id", str);
                        break;
                    case 29:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_filter_record_id", str);
                        break;
                    case 30:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_filter_resource_record_id", str);
                        break;
                    case 31:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_filter_edit_id", str);
                        break;
                    case 32:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_filter_resource_edit_id", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_infosticker_edit_id", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_infosticker_resource_edit_id", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_record_tool_version", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_album_ov_type", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_record_tab_type", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_multi_with_video_ov_id", str);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_template_multi_with_video_ov_type", str);
                        break;
                    case 40:
                        iCrashReportServiceProvideCrashReportService.setCustomTag("last_sticker_edit_tool_version", str);
                        break;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.BeanUtilsKt", "setLastStickerId", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
