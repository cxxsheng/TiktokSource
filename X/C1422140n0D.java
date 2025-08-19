package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.CloseSocketResultModel;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0n0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422140n0D extends AbstractC1411090miO<C1422130n0C, CloseSocketResultModel> {
    public final IHybridComponent a;

    public C1422140n0D(IHybridComponent iHybridComponent) {
        this.a = iHybridComponent;
    }

    public C1422140n0D(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strContainerId;
        String strLIZ;
        C1422130n0C params = (C1422130n0C) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHybridComponent iHybridComponent = this.a;
        if (iHybridComponent != null && (strContainerId = iHybridComponent.containerId()) != null && !StringsKt__StringsKt.isBlank(strContainerId) && (strLIZ = params.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map = SocketManager.LIZ;
            SocketManager socketManagerLIZ = C1422160n0F.LIZ();
            IHybridComponent iHybridComponent2 = this.a;
            Intrinsics.checkNotNull(iHybridComponent2);
            String strContainerId2 = iHybridComponent2.containerId();
            String strLIZ2 = params.LIZ();
            Intrinsics.checkNotNull(strLIZ2);
            socketManagerLIZ.getClass();
            if (SocketManager.LIZ(strContainerId2, strLIZ2) != null) {
                finishWithFailure();
                return;
            }
            CloseSocketResultModel closeSocketResultModel = new CloseSocketResultModel();
            closeSocketResultModel.LIZ(CloseSocketResultModel.Code.Success);
            finishWithResult(closeSocketResultModel);
            return;
        }
        finishWithFailure();
    }
}
