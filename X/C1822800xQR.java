package X;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822800xQR<T> {
    public final INetworkCallBack<ResultData<T>> LIZ;
    public final boolean LIZIZ;

    public C1822800xQR(INetworkCallBack<ResultData<T>> responseCallback, boolean z) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        this.LIZ = responseCallback;
        this.LIZIZ = z;
    }
}
