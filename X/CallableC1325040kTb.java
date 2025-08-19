package X;

import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class CallableC1325040kTb<V> implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;

    public CallableC1325040kTb(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
        long j = this.a;
        String strLIZIZ = C1324910kTO.LIZIZ();
        long j2 = this.b;
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        c1325050kTc.getClass();
        return C1325050kTc.LIZJ(j, j2, strLIZIZ, strLIZJ);
    }
}
