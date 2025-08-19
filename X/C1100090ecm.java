package X;

import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Add missing generic type declarations: [MSG_TYPE] */
/* renamed from: X.0ecm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100090ecm<MSG_TYPE> implements IOperationCallback<MSG_TYPE> {
    public final /* synthetic */ IOperationCallback<MSG_TYPE> LIZ;

    /* JADX INFO: Incorrect field signature: TMSG_TYPE; */
    public final /* synthetic */ IMessageModel LIZIZ;
    public final /* synthetic */ AbsMessageDataSource<CONV_TYPE, MSG_TYPE> LIZJ;

    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
    public final void onSuccess(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.onSuccess(data);
    }

    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
    public final void onFail(PigeonError error) throws JSONException {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZIZ.setStatus(3);
        this.LIZ.onFail(error);
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZJ;
        IMessageModel iMessageModel = this.LIZIZ;
        ILogDepend logDepend = absMessageDataSource.LJ().getDepContext().getLogDepend();
        if (logDepend != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            String logId = error.getLogId();
            String str = "";
            if (logId == null) {
                logId = "";
            }
            jSONObject3.put("logId", logId);
            String uid = absMessageDataSource.LJ().getUid();
            if (uid != null) {
                str = uid;
            }
            jSONObject3.put("toutiao_id", str);
            jSONObject3.put("message", iMessageModel.toString());
            jSONObject3.put("error", error.toString());
            logDepend.onMonitorEvent("im_messagesend_error", jSONObject, jSONObject2, jSONObject3);
        }
        PigeonLogger.ee("MessageServiceImpl#sendMessage#onFailure", error.toString());
    }

    /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ecom/pigeon/base/api/IOperationCallback<-TMSG_TYPE;>;TMSG_TYPE;Lcom/ss/android/ecom/pigeon/message/datasource/impl/AbsMessageDataSource<TCONV_TYPE;TMSG_TYPE;>;)V */
    public C1100090ecm(IOperationCallback iOperationCallback, IMessageModel iMessageModel, AbsMessageDataSource absMessageDataSource) {
        this.LIZ = iOperationCallback;
        this.LIZIZ = iMessageModel;
        this.LIZJ = absMessageDataSource;
    }
}
