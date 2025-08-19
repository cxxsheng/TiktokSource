package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.client.intelligence.ClientIntelligenceServiceImpl;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0Han, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C448020Han implements InterfaceC448840Hc7 {
    public final /* synthetic */ CountDownLatch LIZ;
    public final /* synthetic */ ClientIntelligenceServiceImpl LIZIZ;

    public C448020Han(ClientIntelligenceServiceImpl clientIntelligenceServiceImpl, CountDownLatch countDownLatch) {
        this.LIZIZ = clientIntelligenceServiceImpl;
        this.LIZ = countDownLatch;
    }

    public final void LIZ(boolean z, boolean z2, float f, boolean z3, float f2, float f3, float f4) {
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (z2 && f >= 0.0f && f < 5.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 && (f2 >= 5.0f || f3 < 0.0f || (Math.abs(f4) > 9.0f && Math.abs(f2) < 1.0f && Math.abs(f3) < 1.0f))) {
            z5 = true;
        } else {
            z5 = false;
        }
        ClientIntelligenceServiceImpl clientIntelligenceServiceImpl = this.LIZIZ;
        if (!z && !z4 && !z5) {
            z6 = false;
        }
        clientIntelligenceServiceImpl.mCurIsLowCtr = z6;
        if (!z2 || !z3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("client feature collect failed , distanceCollectSuccess:");
            sb.append(z2);
            sb.append(" accelerometerCollectSuccess:");
            sb.append(z3);
            C0HZA.LJ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onFeatureCallback] curIsLowCtr is ");
        sb2.append(this.LIZIZ.mCurIsLowCtr);
        sb2.append(" because isMusicActive: ");
        sb2.append(z);
        sb2.append(" isLowCtrDistance:");
        sb2.append(z4);
        sb2.append(" distanceCollectSuccess:");
        sb2.append(z2);
        sb2.append(" distance:");
        sb2.append(f);
        sb2.append(" isLowCtrAc:");
        sb2.append(z5);
        sb2.append(" accelerometerCollectSuccess:");
        sb2.append(z3);
        sb2.append(" xAc:");
        sb2.append(f2);
        sb2.append(" yAc:");
        sb2.append(f3);
        sb2.append(" zAc:");
        sb2.append(f4);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", StringBuilderCache.release(sb2));
        this.LIZ.countDown();
    }
}
