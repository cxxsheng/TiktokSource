package X;

import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZV {
    public final C0TZY LIZ;
    public final HashMap<String, InterfaceC753490TaK> LIZIZ;

    public C0TZV(C0TZY config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new HashMap<>();
    }

    public final synchronized InterfaceC753490TaK LIZ(InfiniPackData packData) {
        InterfaceC753490TaK interfaceC753490TaK;
        Intrinsics.checkNotNullParameter(packData, "packData");
        InterfaceC753490TaK interfaceC753490TaK2 = this.LIZIZ.get(packData.getUuid());
        interfaceC753490TaK = interfaceC753490TaK2;
        if (interfaceC753490TaK2 == null) {
            if (InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ()) {
                String creationId = this.LIZ.LIZ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                C0TZA.LIZJ(packData, creationId);
            } else {
                String creationId2 = this.LIZ.LIZ.getEditContextModel().getCreationId();
                if (creationId2 == null) {
                    creationId2 = "";
                }
                C0TZA.LIZIZ(packData, creationId2);
            }
            C21448618q1 c21448618q1 = new C21448618q1(packData.getSyntheticData().getParallelUploadOutputFile(), this.LIZ.LIZIZ, true);
            if (this.LIZ.LIZJ) {
                c21448618q1.LJIILIIL();
                c21448618q1.LJJI = this.LIZ.LIZLLL;
            }
            this.LIZIZ.put(packData.getUuid(), c21448618q1);
            interfaceC753490TaK = c21448618q1;
        }
        return interfaceC753490TaK;
    }
}
