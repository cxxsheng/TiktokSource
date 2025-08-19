package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YTJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTJ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Aweme aweme, String callSource) {
        Intrinsics.checkNotNullParameter(callSource, "callSource");
        if (aweme != null) {
            if (aweme.isBrief) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                linkedHashMap.put("aweme_id", aid);
                linkedHashMap.put("aweme_type", String.valueOf(aweme.getAwemeType()));
                linkedHashMap.put("is_brief", ProfileManager.VERSION);
                linkedHashMap.put("source", callSource);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ui_separate_monitor", linkedHashMap, "com.ss.android.ugc.aweme.helper.uiseperate.SearchUiSeparateHelper", "com.ss.android.ugc.aweme.helper.uiseperate.SearchUiSeparateHelper", "monitorBriefStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                C1181120gjT.LIZLLL("AwemeBrief", "isBrief: true");
            }
            if (aweme.isBrief) {
                if (context != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getResources().getString(R.string.network_unavailable), null, null, 0, true, null, false, 220, null);
                }
                return true;
            }
        }
        return false;
    }
}
