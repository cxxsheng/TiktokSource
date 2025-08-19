package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JTA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTA implements C1C5U {
    public final /* synthetic */ UNBridgeContext LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.C1C5U
    public final void LIZ(CpUploadService.UploadState uploadState) throws JSONException {
        Intrinsics.checkNotNullParameter(uploadState, "uploadState");
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZIZ;
        jSONObject.put("taskId", uploadState.getTaskId());
        Intrinsics.checkNotNull(str);
        jSONObject.put("progressCallbackId", str);
        jSONObject.put("progress", uploadState.getProgress());
        jSONObject.put("totalBytesSent", uploadState.getTotalBytesSent());
        jSONObject.put("totalBytesExpectedToSend", uploadState.getTotalBytesExpectedToSend());
        UNBridge.call("onDyCloudDownloadUploadProgressUpdate", jSONObject);
    }

    @Override // X.C1C5U
    public final void LIZIZ(CpUploadService.UploadResult uploadResult) throws JSONException {
        String errMsg;
        Intrinsics.checkNotNullParameter(uploadResult, "uploadResult");
        if (!uploadResult.isSuccess()) {
            if (uploadResult.getThrowable() != null) {
                errMsg = AbsApiHandler.Companion.nativeExceptionExtraInfo(uploadResult.getThrowable());
            } else {
                errMsg = uploadResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
            }
            UNBridgeContext uNBridgeContext = this.LIZ;
            C0JND c0jnd = C0JNF.LJII;
            int i = c0jnd.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0jnd.LIZIZ);
            sb.append(" errMsg = ");
            sb.append(errMsg);
            uNBridgeContext.callBackFailed(i, StringBuilderCache.release(sb));
            return;
        }
        UNBridgeContext uNBridgeContext2 = this.LIZ;
        HashMap map = new HashMap();
        map.put("taskId", Integer.valueOf(uploadResult.getTaskId()));
        map.put("state", "success");
        uNBridgeContext2.callBackResult(map);
    }

    public C0JTA(UNBridgeContext uNBridgeContext, String str) {
        this.LIZ = uNBridgeContext;
        this.LIZIZ = str;
    }

    public final void LIZJ(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        UNBridgeContext uNBridgeContext = this.LIZ;
        C0JND c0jnd = C0JNF.LJII;
        int i2 = c0jnd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0jnd.LIZIZ);
        sb.append(" inner code=");
        sb.append(i);
        sb.append(" errMsg = ");
        sb.append(errMsg);
        uNBridgeContext.callBackFailed(i2, StringBuilderCache.release(sb));
    }
}
