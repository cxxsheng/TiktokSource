package X;

import com.GlobalProxyLancet;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;

/* renamed from: X.01Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388601Wf {
    public static final List<Integer> LIZ = CollectionsKt___CollectionsKt.toList(new IntRange(8730405, 8730408));
    public static final List<Integer> LIZIZ = CollectionsKt___CollectionsKt.toList(new IntRange(8730456, 8730459));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @JvmStatic
    public static final void LIZ() {
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("report_fix_feed_pull_type_client_5", -1);
        if (i <= -1) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = CollectionsKt___CollectionsKt.getOrNull(LIZ, i);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        Integer num = (Integer) callScope.getCallResult().value;
        if (num != null) {
            ExperimentManager.getExperimentValue("FixFeedPullTypeClientAB_vid", Integer.TYPE, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.FixFeedPullTypeClientAB", 0.0d, "FixFeedPullTypeClientAB", new String[]{"FixFeedPullTypeClientAB_vid"}, new ClientGroup(String.valueOf(num.intValue()), 1.0d, 0)));
        }
    }
}
