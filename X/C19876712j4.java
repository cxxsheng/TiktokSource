package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.12j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19876712j4 {
    public static final String LIZ(List<Header> list) {
        Object next;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("X-TT-LOGID", ((Header) next).getName(), true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }

    public static final <R> void LIZIZ(final SsResponse<R> ssResponse) {
        Intrinsics.checkNotNullParameter(ssResponse, "<this>");
        R rBody = ssResponse.body();
        Response responseRaw = ssResponse.raw();
        if (rBody instanceof BaseResponse) {
            C1295930jie.LIZ(((BaseResponse) rBody).status_code, responseRaw.getUrl(), ssResponse.toString());
        }
        if (rBody instanceof InterfaceC1167540gNZ) {
            Object extraInfo = responseRaw.getExtraInfo();
            if (extraInfo instanceof BaseHttpRequestInfo) {
                ((InterfaceC1167540gNZ) rBody).setRequestInfo((BaseHttpRequestInfo) extraInfo);
            }
        } else if (rBody instanceof ChunkDataStream) {
            final Object extraInfo2 = responseRaw.getExtraInfo();
            if (extraInfo2 instanceof BaseHttpRequestInfo) {
                ((ChunkDataStream) rBody).LIZ(InterfaceC1167540gNZ.class, new InterfaceC1201120hFj() { // from class: X.12j6
                    @Override // X.InterfaceC1201120hFj
                    public final void LIZ(Object bean) {
                        Intrinsics.checkNotNullParameter(bean, "bean");
                        ((InterfaceC1167540gNZ) bean).setRequestInfo((BaseHttpRequestInfo) extraInfo2);
                    }
                });
            }
        }
        if (rBody instanceof InterfaceC1331780keT) {
            ((InterfaceC1331780keT) rBody).setRequestId(LIZ(ssResponse.headers()));
        } else if (rBody instanceof ChunkDataStream) {
            ((ChunkDataStream) rBody).LIZ(InterfaceC1331780keT.class, new InterfaceC1201120hFj() { // from class: X.12j5
                @Override // X.InterfaceC1201120hFj
                public final void LIZ(Object bean) {
                    Intrinsics.checkNotNullParameter(bean, "bean");
                    ((InterfaceC1331780keT) bean).setRequestId(C19876712j4.LIZ(ssResponse.headers()));
                }
            });
        }
        if (rBody instanceof InterfaceC19877412jB) {
            ((InterfaceC19877412jB) rBody).LJIJJLI(new C898540Z6r(responseRaw.getUrl(), RetrofitUtils.getHeaderValueIgnoreCase(responseRaw.getHeaders(), "X-TT-LOGID")));
        } else {
            if (!(rBody instanceof ChunkDataStream)) {
                return;
            }
            final C898540Z6r c898540Z6r = new C898540Z6r(responseRaw.getUrl(), RetrofitUtils.getHeaderValueIgnoreCase(responseRaw.getHeaders(), "X-TT-LOGID"));
            ChunkDataStream chunkDataStream = (ChunkDataStream) rBody;
            chunkDataStream.LIZ(InterfaceC19877412jB.class, new InterfaceC1201120hFj() { // from class: X.12j7
                @Override // X.InterfaceC1201120hFj
                public final void LIZ(Object bean) {
                    Intrinsics.checkNotNullParameter(bean, "bean");
                    ((InterfaceC19877412jB) bean).LJIJJLI(c898540Z6r);
                }
            });
            chunkDataStream.LIZLLL.LIZ = ssResponse;
        }
    }
}
