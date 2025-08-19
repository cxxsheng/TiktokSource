package X;

import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QV1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QV1 {
    public final InterfaceC674470QQw LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;

    public C0QV1(InterfaceC674470QQw flowControlManagerService) {
        Intrinsics.checkNotNullParameter(flowControlManagerService, "flowControlManagerService");
        this.LIZ = flowControlManagerService;
        this.LIZIZ = new LinkedHashSet();
        this.LIZJ = new LinkedHashSet();
    }

    public final void LIZ(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ.registerFlowControlService(service);
        this.LIZIZ.add(service.getActionTag());
    }

    public final void LIZIZ(IFlowControlUIEditor uiEditor) {
        Intrinsics.checkNotNullParameter(uiEditor, "uiEditor");
        this.LIZ.LJIIJ(uiEditor);
        this.LIZJ.add(uiEditor.getUITag());
    }
}
