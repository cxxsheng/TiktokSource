package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;

/* renamed from: X.0JJR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JJR implements JoinChatGroupCallback {
    public final /* synthetic */ C0JJP LIZ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback
    public final void onSucceed() {
        this.LIZ.callbackOk();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback
    public final void onFailed() {
        C0JJP c0jjp = this.LIZ;
        c0jjp.callbackData(ApiCallbackData.Builder.createFail(c0jjp.getApiName(), "user join chat group failed", 21100, 2, "F").build());
    }

    public C0JJR(C0JJP c0jjp) {
        this.LIZ = c0jjp;
    }
}
