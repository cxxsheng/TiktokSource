package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565280qj5 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        ComponentData componentData;
        String data;
        Map<String, ComponentData> componentDataMap;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            StyleTemplate styleTemplate = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null) {
                componentData = componentDataMap.get("1253");
            } else {
                componentData = null;
            }
            if (componentData != null && (data = componentData.getData()) != null) {
                try {
                    return new JSONObject(data);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado3", "gcre1com2d", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0128 A[PHI: r3
      0x0128: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v4 java.lang.String) binds: [B:40:0x0122, B:42:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.01wa] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(final android.content.Context r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15, com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback r16) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1565280qj5.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback):boolean");
    }
}
