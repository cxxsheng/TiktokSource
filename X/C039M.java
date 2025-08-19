package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.HashMap;

/* renamed from: X.039M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039M {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, Integer num, String str) {
        String aid;
        String string;
        String str2;
        VSearchTagStruct vSearchTagStruct;
        String string2;
        HashMap map = new HashMap();
        String str3 = "";
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        if (num == null || (string = Integer.valueOf(num.intValue()).toString()) == null) {
            string = "";
        }
        map.put("pause_time", string);
        if (aweme != null && (string2 = Integer.valueOf(aweme.getAwemeType()).toString()) != null) {
            str3 = string2;
        }
        map.put("aweme_type", str3);
        if (aweme != null && (vSearchTagStruct = aweme.vtagSearch) != null && vSearchTagStruct.defaultVtagEnable) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("group_intent", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_tag_show_v2", map, "com.ss.android.ugc.aweme.search.tag.mob.SearchVisionTagShowV2", "com.ss.android.ugc.aweme.search.tag.mob.SearchVisionTagShowV2", "sendTagShowEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;)V", "0");
    }
}
