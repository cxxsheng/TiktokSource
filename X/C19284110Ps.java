package X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19284110Ps {
    public static boolean LIZ;
    public static final SparseBooleanArray LIZIZ = new SparseBooleanArray();

    public static String LIZ(IdentityTagInfo identityTagInfo) {
        boolean z;
        Map mapLIZ;
        String str;
        String mobParams = identityTagInfo.getMobParams();
        if (mobParams != null && mobParams.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (mapLIZ = C552101ym.LIZ(identityTagInfo.getMobParams())) == null || (str = (String) mapLIZ.get("tag_type")) == null) {
            return "";
        }
        return str;
    }

    public static void LIZJ(String str, IdentityTagInfo tagInfo, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        SparseBooleanArray sparseBooleanArray = LIZIZ;
        if (sparseBooleanArray.get(tagInfo.getTagInfoType())) {
            return;
        }
        sparseBooleanArray.put(tagInfo.getTagInfoType(), true);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tag_type", LIZ(tagInfo));
        eventMapBuilderNewBuilder.appendParam("tag_name", tagInfo.getText());
        eventMapBuilderNewBuilder.appendParam("tag_id", tagInfo.getTagInfoType());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_more_click", str2);
        eventMapBuilderNewBuilder.appendParam(C552101ym.LIZ(tagInfo.getMobParams()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "mobIdentityTagShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;Z)V", "0");
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("mp_id", str3);
            eventMapBuilderNewBuilder.appendParam("enter_from", "official_account_homepage");
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", 2210);
            eventMapBuilderNewBuilder.appendParam("_param_for_special", "game_station");
            eventMapBuilderNewBuilder.appendParam("author_id", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "mobGameStation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
