package X;

import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginClientExperiment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01SE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SE {
    public static final /* synthetic */ int LIZ = 0;

    public static PluginClientExperiment LIZIZ(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap map = new HashMap();
        int i2 = 1000 / i;
        for (int i3 = 0; i3 < i; i3++) {
            map.put(Integer.valueOf(i3), Integer.valueOf(i2));
        }
        return new PluginClientExperiment(name, map);
    }

    public static void LIZ(String vid, String expName, String layer) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(expName, "expName");
        Intrinsics.checkNotNullParameter(layer, "layer");
        ExperimentManager.getExperimentValue(expName, Integer.TYPE, 0, false, true, new ClientDataSource(layer, 0.0d, "plugin_client", new String[]{expName}, new ClientGroup(vid, 1.0d, 0)));
    }
}
