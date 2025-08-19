package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XV9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XV9 {
    public static void LIZ(final String component, final String errorType, final Aweme safeData, final Aweme aweme, final String enterFrom, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(safeData, "safeData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Task.call(new Callable() { // from class: X.0XOX
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object obj;
                Object obj2;
                String string;
                Long creativeId;
                String string2;
                Long creativeId2;
                String aid;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = errorType;
                String str2 = component;
                Aweme aweme2 = safeData;
                Aweme aweme3 = aweme;
                String str3 = enterFrom;
                boolean z3 = z;
                boolean z4 = z2;
                linkedHashMap.put(PushMessageHelper.ERROR_TYPE, str);
                linkedHashMap.put("component", str2);
                String aid2 = aweme2.getAid();
                String str4 = "null";
                if (aid2 == null) {
                    aid2 = "null";
                }
                linkedHashMap.put("player_id", aid2);
                if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                    str4 = aid;
                }
                linkedHashMap.put("component_id", str4);
                linkedHashMap.put("enter_from", str3);
                String str5 = "0";
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("unselected", obj);
                if (!z4) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("recover", obj2);
                if (aweme2.isAd()) {
                    linkedHashMap.put("is_ad", ProfileManager.VERSION);
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ == null || (creativeId2 = awemeRawAdLIZIZ.getCreativeId()) == null || (string = creativeId2.toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("player_cid", string);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3);
                    if (awemeRawAdLIZIZ2 != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null && (string2 = creativeId.toString()) != null) {
                        str5 = string2;
                    }
                    linkedHashMap.put("component_cid", str5);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_consistency_check_error", linkedHashMap, "com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckTracker", "com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckTracker$onError$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
