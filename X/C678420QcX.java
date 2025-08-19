package X;

import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678420QcX extends AbstractC678440QcZ {
    public final InterfaceC683350QkU c;
    public final ShortVideoContext d;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "RecordPhotoFlowConfig";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    public C678420QcX(InterfaceC683350QkU exitApiComponent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(exitApiComponent, "exitApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.c = exitApiComponent;
        this.d = shortVideoContext;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.a.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IFlowResultCallback.DefaultImpls.onResult$default(callback, this.d.getEditReportModel().getShootWay(), FlowPage.CAMERA, "RecordPhotoFlowConfig", true, 0, new RecordPhotoResult(this.a, this.b), null, 64, null);
            this.c.WC0();
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, true, 9));
            this.a = "";
        } else {
            IFlowResultCallback.DefaultImpls.onResult$default(callback, this.d.getEditReportModel().getShootWay(), FlowPage.CAMERA, "RecordPhotoFlowConfig", false, -1, null, null, 64, null);
            this.c.WC0();
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, false, 9));
        }
        this.b = "";
        return true;
    }
}
