package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongPressForGeneralExp;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongPressForVideoExp;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090960eO3 {
    @Deprecated(message = "老的面板不应再被新业务接入，请使用新面板；有问题可以直接咨询PM：周润华、林伊一；RD：何作耿", replaceWith = @ReplaceWith(expression = "LongPressPanelLauncher.launch", imports = {}))
    @JvmStatic
    public static OptionsDialogV2 LIZIZ(Context context, LongPressDialogConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new OptionsDialogV2(context, config);
    }

    public static void LIZ(String enterMethod, String enterFrom, Aweme aweme, Bundle bundle, String str, Float f, Float f2) {
        String aid;
        String uid;
        Integer numValueOf;
        User author;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (enterMethod.length() > 0) {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, enterFrom));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            Integer numValueOf2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("is_prop_creator_self", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) PoiMobServiceImpl.LJJIJIL().LJJIII(aweme));
            if (C21629519e6.LJIJI(aweme)) {
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
            }
            if (VisionSearchVideoLongPressForGeneralExp.INSTANCE.getEnable() || VisionSearchVideoLongPressForVideoExp.INSTANCE.getEnable()) {
                if (bundle != null) {
                    eventMapBuilderNewBuilder.appendParam("click_trans_video_time", bundle.getInt("click_trans_video_time"));
                    eventMapBuilderNewBuilder.appendParam("click_trans_video_pct", bundle.getInt("click_trans_video_pct"));
                    String string = bundle.getString("column_type");
                    if (string != null) {
                        eventMapBuilderNewBuilder.appendParam("column_type", string);
                    }
                }
                if (aweme != null) {
                    numValueOf2 = Integer.valueOf(aweme.getAwemeType());
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf2);
            }
            if (Intrinsics.areEqual(enterMethod, "long_press")) {
                eventMapBuilderNewBuilder.appendParam("long_press_x", f);
                eventMapBuilderNewBuilder.appendParam("long_press_y", f2);
            }
            TrackerAttributionWrapper.LJFF("click_trans_layer", eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$Companion", "mobClickTransLayer", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;)V");
        }
    }
}
