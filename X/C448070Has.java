package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.client.intelligence.ClientIntelligenceServiceImpl;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0Has, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C448070Has implements InterfaceC448830Hc6 {
    public final /* synthetic */ CountDownLatch LIZ;
    public final /* synthetic */ ClientIntelligenceServiceImpl LIZIZ;

    public C448070Has(ClientIntelligenceServiceImpl clientIntelligenceServiceImpl, CountDownLatch countDownLatch) {
        this.LIZIZ = clientIntelligenceServiceImpl;
        this.LIZ = countDownLatch;
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        boolean z4;
        ClientIntelligenceServiceImpl clientIntelligenceServiceImpl = this.LIZIZ;
        if ((z || z2) && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        clientIntelligenceServiceImpl.mCurIsHighCtr = z4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onFeatureCallback] mCurIsHighCtr is ");
        sb.append(this.LIZIZ.mCurIsHighCtr);
        sb.append(" because isUsingEarPhone: ");
        sb.append(z);
        sb.append(" isScreenOn:");
        sb.append(z2);
        sb.append(" isMusicActive:");
        sb.append(z3);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        this.LIZ.countDown();
    }
}
