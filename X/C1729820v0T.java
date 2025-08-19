package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.DynamicConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelConf;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyPanelResult;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729820v0T {
    public GetDynamicStrategyResponse LIZ;
    public Map<String, DynamicStrategyPanelResult> LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    public static void LIZ(List list) {
        Integer policy;
        String key;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FeaturePanelConf featurePanelConf = (FeaturePanelConf) it.next();
            DynamicConfig dynamicConfig = featurePanelConf.getDynamicConfig();
            if (dynamicConfig != null && (policy = dynamicConfig.getPolicy()) != null && policy.intValue() == 0 && !Intrinsics.areEqual(dynamicConfig.isContentReplace(), Boolean.TRUE)) {
                IMModuleTag iMModuleTag = IMModuleTag.FeturePanel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove invalid dynamic config = ");
                DynamicConfig dynamicConfig2 = featurePanelConf.getDynamicConfig();
                if (dynamicConfig2 != null) {
                    key = dynamicConfig2.getKey();
                } else {
                    key = null;
                }
                sb.append(key);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } else {
                arrayList.add(featurePanelConf);
            }
        }
        list.clear();
        list.addAll(arrayList);
    }
}
