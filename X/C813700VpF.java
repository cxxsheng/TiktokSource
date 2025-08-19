package X;

import Y.AContinuationS684S0100000_39;
import bolts.Task;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.lang.reflect.Type;
import java.util.List;

/* renamed from: X.0VpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C813700VpF<R> implements CallAdapter<R, Task> {
    public final CallAdapter<R, Task<SsResponse>> LIZ;

    @Override // com.bytedance.retrofit2.CallAdapter
    public final Type responseType() {
        return this.LIZ.responseType();
    }

    public C813700VpF(CallAdapter<R, Task<SsResponse>> callAdapter) {
        this.LIZ = callAdapter;
    }

    @Override // com.bytedance.retrofit2.CallAdapter
    public final Task adapt(Call call) {
        return this.LIZ.adapt(call).continueWith(new AContinuationS684S0100000_39(this, 0));
    }

    public final String LIZ(List<Header> list) {
        if (list == null) {
            return null;
        }
        for (Header header : list) {
            if ("X-TT-LOGID".equalsIgnoreCase(header.getName())) {
                return header.getValue();
            }
        }
        return null;
    }
}
