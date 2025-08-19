package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentTrackStability;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dPC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053230dPC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Map params, List trackContexts) {
        C03B7 c03b7LIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        if (((Boolean) CommentFeatureSettingsForCommentTrackStability.LIZ.getValue()).booleanValue()) {
            if (TypeIntrinsics.isMutableMap(params) && (c03b7LIZ = C03BD.LIZ(eventName, trackContexts)) != null) {
                for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (str.length() > 0 && value != null && (!params.containsKey(str) || C11IU.LIZ(eventName, str))) {
                        params.put(str, value.toString());
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) params, "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "onEventV3WithContext", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "0");
            return;
        }
        TrackerAttributionWrapper.LJFF(eventName, params, trackContexts, "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "onEventV3WithContext", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V");
    }

    public static void LIZIZ(String eventName, JSONObject params, List trackContexts) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        if (((Boolean) CommentFeatureSettingsForCommentTrackStability.LIZ.getValue()).booleanValue()) {
            C03B7 c03b7LIZ = C03BD.LIZ(eventName, trackContexts);
            if (c03b7LIZ != null) {
                for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (str.length() > 0 && value != null && (!params.has(str) || C11IU.LIZ(eventName, str))) {
                        params.put(str, value.toString());
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "onEventV3WithContext", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/List;)V", "0");
            return;
        }
        TrackerAttributionWrapper.LJI(eventName, params, trackContexts, "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "com.ss.android.ugc.aweme.arch.helper.CommentMobClickHelper", "onEventV3WithContext", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/List;)V", "0");
    }
}
