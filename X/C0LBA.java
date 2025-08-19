package X;

import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LBA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBA implements IFlowControlUIEditor, InterfaceC680210QfQ {
    public final CreationData a;
    public final ObjectContainer b;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final String getUITag() {
        return "IMRecognizeSenseControlUIEditor";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final FlowControlUIEditor getView(Context context) {
        ComposerPassData composerPassData;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<PassDataType, ComposerPassData> composerPassData2 = this.a.getPassThroughData().getComposerPassData();
        if (composerPassData2 != null) {
            composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
        } else {
            composerPassData = null;
        }
        if (composerPassData instanceof InfiniIMShareModel) {
            this.a.setImShareModel((InfiniIMShareModel) composerPassData);
        }
        return new C539330Kym(this.a, this.b, context);
    }

    public C0LBA(CreationData creationData, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = creationData;
        this.b = diContainer;
    }
}
