package X;

import com.bytedance.android.live.browser.jsbridge.base.MuteLiveRoomResultModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421250mym extends AbstractC1412000mjr<C1421260myn, MuteLiveRoomResultModel> {
    public final InterfaceC1421270myo a;

    public C1421250mym(InterfaceC1421270myo control) {
        Intrinsics.checkNotNullParameter(control, "control");
        this.a = control;
    }

    public C1421250mym(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = (InterfaceC1421270myo) contextProviderFactory.provideInstance(InterfaceC1421270myo.class);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        C1421260myn params = (C1421260myn) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZIZ() == null) {
            MuteLiveRoomResultModel muteLiveRoomResultModel = new MuteLiveRoomResultModel();
            muteLiveRoomResultModel.LIZ(MuteLiveRoomResultModel.Code.Failed);
            finishWithResult(muteLiveRoomResultModel);
            return;
        }
        InterfaceC1421270myo interfaceC1421270myo = this.a;
        if (interfaceC1421270myo != null) {
            Boolean boolLIZIZ = params.LIZIZ();
            boolean zBooleanValue2 = false;
            if (boolLIZIZ != null) {
                zBooleanValue = boolLIZIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolLIZ = params.LIZ();
            if (boolLIZ != null) {
                zBooleanValue2 = boolLIZ.booleanValue();
            }
            interfaceC1421270myo.setMuteStatus(zBooleanValue, zBooleanValue2);
        }
        MuteLiveRoomResultModel muteLiveRoomResultModel2 = new MuteLiveRoomResultModel();
        muteLiveRoomResultModel2.LIZ(MuteLiveRoomResultModel.Code.Success);
        finishWithResult(muteLiveRoomResultModel2);
    }
}
