package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* renamed from: X.12j2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19876512j2 extends AbstractFuture<Object> {
    public final /* synthetic */ ListenableFuture h;
    public final /* synthetic */ C19875112io i;

    public C19876512j2(C19875112io c19875112io, ListenableFuture listenableFuture) {
        this.i = c19875112io;
        this.h = listenableFuture;
        Futures.LIZ(listenableFuture, new FutureCallback<SsResponse>() { // from class: X.12j3
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable th) {
                this.LIZ.LJIIL(th);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(SsResponse ssResponse) {
                Response responseRaw;
                String value;
                SsResponse ssResponse2 = ssResponse;
                if (ssResponse2 != null && ssResponse2.isSuccessful()) {
                    if (!SettingsManager.getInstance().getBooleanValue("unify_retrofit_adapter_pre_processors_downgrade", false)) {
                        C19876712j4.LIZIZ(ssResponse2);
                        this.LIZ.LJIIJJI(ssResponse2.body());
                        return;
                    }
                    Object objBody = ssResponse2.body();
                    if (objBody instanceof InterfaceC1331780keT) {
                        InterfaceC1331780keT interfaceC1331780keT = (InterfaceC1331780keT) objBody;
                        C19875112io c19875112io2 = this.LIZ.i;
                        List<Header> listHeaders = ssResponse2.headers();
                        c19875112io2.getClass();
                        if (listHeaders != null) {
                            for (Header header : listHeaders) {
                                if ("X-TT-LOGID".equalsIgnoreCase(header.getName())) {
                                    value = header.getValue();
                                    break;
                                }
                            }
                            value = null;
                            interfaceC1331780keT.setRequestId(value);
                        } else {
                            value = null;
                            interfaceC1331780keT.setRequestId(value);
                        }
                    }
                    if ((objBody instanceof InterfaceC1167540gNZ) && (responseRaw = ssResponse2.raw()) != null) {
                        Object extraInfo = responseRaw.getExtraInfo();
                        if (extraInfo instanceof BaseHttpRequestInfo) {
                            ((InterfaceC1167540gNZ) objBody).setRequestInfo((BaseHttpRequestInfo) extraInfo);
                        }
                    }
                    if (objBody instanceof BaseResponse) {
                        BaseResponse baseResponse = (BaseResponse) objBody;
                        if (ssResponse2.raw() != null) {
                            C1295930jie.LIZ(baseResponse.status_code, ssResponse2.raw().getUrl(), baseResponse.toString());
                        }
                    }
                    this.LIZ.LJIIJJI(objBody);
                    return;
                }
                this.LIZ.LJIIL(new RuntimeException("HttpException"));
            }
        });
    }
}
