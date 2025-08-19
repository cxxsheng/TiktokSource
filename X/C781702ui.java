package X;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.experiment.PluginInternalExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C781702ui {
    public static final /* synthetic */ C781702ui LIZ = new C781702ui();

    @JvmStatic
    public static IPluginInternalExperiment LIZ() {
        IPluginInternalExperiment iPluginInternalExperimentLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginInternalExperiment.class, false);
        if (serviceFromMap != null) {
            iPluginInternalExperimentLIZLLL = (IPluginInternalExperiment) serviceFromMap;
        } else {
            iPluginInternalExperimentLIZLLL = PluginInternalExperiment.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iPluginInternalExperimentLIZLLL, "getService(...)");
        return iPluginInternalExperimentLIZLLL;
    }
}
