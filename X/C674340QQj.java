package X;

import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674340QQj implements IFlowControlService {
    public final ShortVideoContext a;
    public final Function0<Unit> b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "RecordBackFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b.invoke();
        IFlowResultCallback.DefaultImpls.onResult$default(callback, this.a.getEditReportModel().getShootWay(), FlowPage.CAMERA, "RecordBackFlowControl", true, 0, null, null, 64, null);
        return true;
    }

    public C674340QQj(ShortVideoContext shortVideoContext, FlowControl control, Function0<Unit> directBack) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(directBack, "directBack");
        this.a = shortVideoContext;
        this.b = directBack;
    }
}
