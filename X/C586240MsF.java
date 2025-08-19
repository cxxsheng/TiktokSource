package X;

import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0MsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586240MsF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Map pageInfoMap) {
        IKVStore iKVStoreCreateInMemoryKVStore;
        Object valueForKey;
        String string;
        Intrinsics.checkNotNullParameter(pageInfoMap, "pageInfoMap");
        try {
            C585860Mrd.LIZ.getClass();
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(HybridAppInfoService.INSTANCE.getAppId()));
            Unit unit = null;
            if (featureCore != null && (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("pitaya_analyze_interest_on_good")) != null && (valueForKey = iKVStoreCreateInMemoryKVStore.getValueForKey("lastest_ecom_video_behavior")) != null && (string = valueForKey.toString()) != null) {
                String strOptString = new JSONObject(string).optString("group_id");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    return Intrinsics.areEqual(strOptString, pageInfoMap.get("groupId"));
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.MallRefreshUtil", "checkGroupId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
