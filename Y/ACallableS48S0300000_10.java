package Y;

import X.C0I7G;
import X.C1784050wPw;
import X.C2267961Dj5;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes3.dex */
public class ACallableS48S0300000_10 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS48S0300000_10 aCallableS48S0300000_10) {
        ((FakeIconEventReactorWorkStatus) aCallableS48S0300000_10.l0).a.stopTimer();
        ((C0I7G) ((FakeIconEventReactorWorkStatus) aCallableS48S0300000_10.l0).b.getValue()).LIZ((Context) aCallableS48S0300000_10.l1, (ActionType) aCallableS48S0300000_10.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS48S0300000_10 aCallableS48S0300000_10) {
        InputStream inputStreamIn;
        try {
            byte[] bArr = new byte[4096];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStreamIn = ((TypedInput) ((SsResponse) aCallableS48S0300000_10.l0).body()).in();
            while (true) {
                try {
                    int i = inputStreamIn.read(bArr, 0, 4096);
                    if (i <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    th = th;
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed reason: ");
                        sb.append(th.getCause());
                        sb.append(th.getMessage());
                        StringBuilderCache.release(sb);
                        C1784050wPw.LIZIZ("BytebenchV2");
                        if (inputStreamIn != null) {
                            inputStreamIn.close();
                        }
                        return null;
                    } finally {
                        Call call = (Call) aCallableS48S0300000_10.l1;
                        if (call != null) {
                            call.cancel();
                        }
                        if (inputStreamIn != null) {
                            try {
                                inputStreamIn.close();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            ((C2267961Dj5) aCallableS48S0300000_10.l2).a.LIZ(byteArrayOutputStream.toString());
            Call call2 = (Call) aCallableS48S0300000_10.l1;
            if (call2 instanceof IMetricsCollect) {
                ((IMetricsCollect) call2).doCollect();
                HttpRequestInfo httpRequestInfo = (HttpRequestInfo) ((SsResponse) aCallableS48S0300000_10.l0).raw().getExtraInfo();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Request log: ");
                sb2.append(httpRequestInfo.requestLog);
                StringBuilderCache.release(sb2);
                C1784050wPw.LIZ("BytebenchV2");
            }
            Call call3 = (Call) aCallableS48S0300000_10.l1;
            if (call3 != null) {
                call3.cancel();
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamIn = null;
        }
        try {
            inputStreamIn.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    public ACallableS48S0300000_10(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
