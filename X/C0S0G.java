package X;

import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.SolidInfiniBusinessRootComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0G, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0G {
    public static final /* synthetic */ int LIZ = 0;

    public static UIGroupLogicComponent LIZ(InfiniScenario scenario, CreationData creationData, AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer, InfiniComposer infiniComposer) {
        IMemoriesService iMemoriesServiceMemoriesService;
        UIGroupLogicComponent<InfiniBusinessRootApi> uIGroupLogicComponentCreateRootComponent;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (scenario != InfiniScenario.CAMERA_POSITION_EDIT_PAGE && scenario != InfiniScenario.EDIT_COMMON) {
            if (scenario == InfiniScenario.MEMORIES_PLAYER) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull == null || (iMemoriesServiceMemoriesService = orNull.memoriesService()) == null || (uIGroupLogicComponentCreateRootComponent = iMemoriesServiceMemoriesService.createRootComponent(parentGroupScene, diContainer)) == null) {
                    return new C0S0E(parentGroupScene, diContainer);
                }
                return uIGroupLogicComponentCreateRootComponent;
            }
            return new C0S0E(parentGroupScene, diContainer);
        }
        if (C1920960zyl.LIZ(creationData)) {
            return new SolidInfiniBusinessRootComponent(parentGroupScene, diContainer, infiniComposer);
        }
        return new InfiniBusinessRootComponent(parentGroupScene, diContainer, infiniComposer);
    }
}
