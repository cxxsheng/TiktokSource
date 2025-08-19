package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1046550dEQ<T> extends C0G80<T> {
    public final C1046320dE3 a = new C1046320dE3();

    public abstract void LJIIJJI(T t2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(T t2) {
        super.handleData(t2);
        if (t2 instanceof BaseResponse) {
            this.a.LIZ((BaseResponse) t2);
        }
        LJIIJJI(t2);
    }

    @Override // X.C0G80
    public boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1046320dE3 c1046320dE3 = this.a;
        c1046320dE3.LIZ.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1046320dE3.LIZIZ = jCurrentTimeMillis;
        c1046320dE3.LIZ.put("TimeStamp", String.valueOf(jCurrentTimeMillis));
        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
            return false;
        }
        return true;
    }
}
