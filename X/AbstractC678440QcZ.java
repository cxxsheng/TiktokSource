package X;

import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0QcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC678440QcZ implements IFlowControlService {
    public String a = "";
    public String b = "";

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }
}
