package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0Hvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461150Hvy implements InterfaceC461100Hvt {
    public final /* synthetic */ CountDownLatch LIZ;
    public final /* synthetic */ C461120Hvv LIZIZ;

    public C461150Hvy(C461120Hvv c461120Hvv, CountDownLatch countDownLatch) {
        this.LIZIZ = c461120Hvv;
        this.LIZ = countDownLatch;
    }

    @Override // X.InterfaceC461100Hvt
    public final void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doGetUnionValue() DataUnionProviderUtils 获取回调; onCallback 结束; value = ");
        sb.append(str2);
        C461510HwY.LIZIZ("DataUnionHelper", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2)) {
            this.LIZIZ.LIZLLL(str, str2);
            this.LIZ.countDown();
        }
        this.LIZ.countDown();
    }
}
