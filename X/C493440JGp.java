package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import java.util.Vector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493440JGp extends ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> {
    public final ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> LIZ;
    public final Vector<AbstractC493420JGn> LIZIZ;
    public final ShareAppMessageEntity LIZJ;

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener, com.bytedance.bdp.appbase.context.service.operate.BaseOperateListener
    public final /* bridge */ /* synthetic */ void onCompleted(BaseOperateResult baseOperateResult) {
        onCompleted((ExtendDataFetchResult) baseOperateResult);
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public final void onSuccess(SandboxJsonObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public final void onCompleted(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        super.onCompleted((ExtendDataFetchResult) operateResult);
        this.LIZ.onCompleted((ExtendDataFetchResult<SandboxJsonObject, E>) operateResult);
        if (!this.LIZIZ.isEmpty()) {
            for (AbstractC493420JGn abstractC493420JGn : (AbstractC493420JGn[]) this.LIZIZ.toArray(new AbstractC493420JGn[0])) {
                abstractC493420JGn.onCompleted(this.LIZJ.LJIIZILJ, operateResult);
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
    }

    public C493440JGp(ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> originListener, Vector<AbstractC493420JGn> observerList, ShareAppMessageEntity shareAppMessageEntity) {
        Intrinsics.checkNotNullParameter(originListener, "originListener");
        Intrinsics.checkNotNullParameter(observerList, "observerList");
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        this.LIZ = originListener;
        this.LIZIZ = observerList;
        this.LIZJ = shareAppMessageEntity;
    }
}
