package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordVideoResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678410QcW extends AbstractC678440QcZ implements InterfaceC678460Qcb {
    public final InterfaceC683350QkU c;
    public final ShortVideoContext d;
    public String e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "RecordPhotoVideoFlowConfig";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    @Override // X.InterfaceC678460Qcb
    public final void setVideoPath(String str) {
        this.e = str;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        String shootWay;
        EditReportModel editReportModel;
        String shootWay2;
        EditReportModel editReportModel2;
        String shootWay3;
        EditReportModel editReportModel3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!TextUtils.isEmpty(this.e)) {
            ShortVideoContext shortVideoContext = this.d;
            if (shortVideoContext == null || (editReportModel3 = shortVideoContext.getEditReportModel()) == null || (shootWay3 = editReportModel3.getShootWay()) == null) {
                shootWay3 = "";
            }
            FlowPage flowPage = FlowPage.CAMERA;
            String str = this.e;
            Intrinsics.checkNotNull(str);
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay3, flowPage, "RecordPhotoVideoFlowConfig", true, 0, new RecordVideoResult(str), null, 64, null);
            InterfaceC683350QkU interfaceC683350QkU = this.c;
            if (interfaceC683350QkU != null) {
                interfaceC683350QkU.WC0();
            }
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, true, 18));
            this.e = null;
        } else if (this.a.length() > 0) {
            ShortVideoContext shortVideoContext2 = this.d;
            if (shortVideoContext2 == null || (editReportModel2 = shortVideoContext2.getEditReportModel()) == null || (shootWay2 = editReportModel2.getShootWay()) == null) {
                shootWay2 = "";
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.CAMERA, "RecordPhotoVideoFlowConfig", true, 0, new RecordPhotoResult(this.a, this.b), null, 64, null);
            InterfaceC683350QkU interfaceC683350QkU2 = this.c;
            if (interfaceC683350QkU2 != null) {
                interfaceC683350QkU2.WC0();
            }
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, true, 18));
            this.a = "";
        } else {
            ShortVideoContext shortVideoContext3 = this.d;
            if (shortVideoContext3 == null || (editReportModel = shortVideoContext3.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
                shootWay = "";
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, FlowPage.CAMERA, "RecordPhotoVideoFlowConfig", false, -1, null, null, 64, null);
            InterfaceC683350QkU interfaceC683350QkU3 = this.c;
            if (interfaceC683350QkU3 != null) {
                interfaceC683350QkU3.WC0();
            }
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, false, 18));
        }
        this.b = "";
        return true;
    }

    public C678410QcW(FragmentActivity activity, InterfaceC683350QkU interfaceC683350QkU, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = interfaceC683350QkU;
        this.d = shortVideoContext;
    }
}
