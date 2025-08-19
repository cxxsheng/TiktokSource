package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20685515qE {
    public static final void LIZ(int i, String enterFrom, String selectPath) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(selectPath, "selectPath");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_choice", selectPath);
        eventMapBuilderNewBuilder.appendParam("aweme_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_download_path", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.utils.MobHelperKt", "com.ss.android.ugc.aweme.share.utils.MobHelperKt", "mobChooseDownloadPath", "(Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Integer num, String str, String type, String str2, Integer num2, String str3, Integer num3, Map map, int i) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", type);
        eventMapBuilderNewBuilder.appendParam("schema_type", num);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("icon_name", str2);
        }
        if (num2 != null) {
            eventMapBuilderNewBuilder.appendParam("icon_rank", num2.intValue());
        }
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("click_button", str3);
        }
        if (num3 != null) {
            eventMapBuilderNewBuilder.appendParam("privacy_status", num3.intValue());
        }
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("off_site_share_channels", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.utils.MobHelperKt", "com.ss.android.ugc.aweme.share.utils.MobHelperKt", "mobLinkShareToThird", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
