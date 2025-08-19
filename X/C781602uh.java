package X;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.experiment.PluginInstallLoadExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C781602uh {
    public static final /* synthetic */ C781602uh LIZ = new C781602uh();

    @JvmStatic
    public static IPluginInstallLoadExperiment LIZ() {
        IPluginInstallLoadExperiment iPluginInstallLoadExperimentLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginInstallLoadExperiment.class, false);
        if (serviceFromMap != null) {
            iPluginInstallLoadExperimentLJ = (IPluginInstallLoadExperiment) serviceFromMap;
        } else {
            iPluginInstallLoadExperimentLJ = PluginInstallLoadExperiment.LJ();
        }
        Intrinsics.checkNotNullExpressionValue(iPluginInstallLoadExperimentLJ, "getService(...)");
        return iPluginInstallLoadExperimentLJ;
    }
}
