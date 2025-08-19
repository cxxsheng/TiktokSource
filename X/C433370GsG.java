package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433370GsG {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(NewFaceStickerBean newFaceStickerBean, String enterFrom, String tabName) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (newFaceStickerBean == null) {
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null || (intent = currentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_method")) == null) {
            stringExtra = "";
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            String str = newFaceStickerBean.id;
            String strLIZIZ = C1067770dme.LIZIZ(1);
            EventMapBuilder eventMapBuilderLIZ = C1067770dme.LIZ("prop", enterFrom);
            eventMapBuilderLIZ.appendParam("prop_id", str);
            eventMapBuilderLIZ.appendParam("enter_method", stringExtra);
            eventMapBuilderLIZ.appendParam("tab_name", tabName);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onPropItemAction", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        C1067770dme.LJI(1, newFaceStickerBean.id, enterFrom, tabName);
    }

    public static void LIZIZ(NewMvItem newMvItem, String enterFrom, String tabName) {
        String strMvTypeStr;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        Long lValueOf = null;
        if (newMvItem != null) {
            strMvTypeStr = newMvItem.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", strMvTypeStr);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("mv_source", "collection_mv");
        if (newMvItem != null) {
            if (newMvItem.isJianying()) {
                eventMapBuilderNewBuilder.appendParam("jianying_mv_id", newMvItem.getId());
            } else {
                lValueOf = Long.valueOf(newMvItem.getId());
                eventMapBuilderNewBuilder.appendParam("mv_id", lValueOf);
            }
        } else {
            eventMapBuilderNewBuilder.appendParam("mv_id", lValueOf);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", mapBuilder, "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "templateMobOnClick", "(Lcom/ss/android/ugc/aweme/tools/cutsamemv/model/NewMvItem;Ljava/lang/String;Ljava/lang/String;)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mv_card", mapBuilder, "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "templateMobOnClick", "(Lcom/ss/android/ugc/aweme/tools/cutsamemv/model/NewMvItem;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(NewMvItem newMvItem, String enterFrom, String tabName) {
        String strMvTypeStr;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        Long lValueOf = null;
        if (newMvItem != null) {
            strMvTypeStr = newMvItem.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", strMvTypeStr);
        if (newMvItem != null) {
            if (newMvItem.isJianying()) {
                eventMapBuilderNewBuilder.appendParam("jianying_mv_id", newMvItem.getId());
            } else {
                lValueOf = Long.valueOf(newMvItem.getId());
                eventMapBuilderNewBuilder.appendParam("mv_id", lValueOf);
            }
        } else {
            eventMapBuilderNewBuilder.appendParam("mv_id", lValueOf);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "com.ss.android.ugc.aweme.tools.external.profile.utils.ProfileEffectTemplateMob", "templateMobOnShowItem", "(Lcom/ss/android/ugc/aweme/tools/cutsamemv/model/NewMvItem;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
