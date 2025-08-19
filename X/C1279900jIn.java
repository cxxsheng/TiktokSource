package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279900jIn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, JSONObject para) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(para, "para");
        para.putOpt("is_novel", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, para, "com.bytedance.ies.ugc.aweme.novelapi.entry.NovelEntryReporter", "com.bytedance.ies.ugc.aweme.novelapi.entry.NovelEntryReporter", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
