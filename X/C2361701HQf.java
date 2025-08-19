package X;

import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.UTurnParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361701HQf {
    public final boolean LIZ;
    public final C1HR2 LIZIZ;
    public C2361891HQy LIZJ;
    public C2361891HQy LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final C2361881HQx LJIIJ;
    public final C20017613Dv LJIIJJI;
    public final List<InterfaceC20017713Dw> LJIIL;
    public final MotionConfig LJIILIIL;

    public final String LIZ() {
        long j;
        C2361891HQy c2361891HQy = this.LIZLLL;
        long j2 = 0;
        if (c2361891HQy != null) {
            j = c2361891HQy.LIZ;
        } else {
            j = 0;
        }
        C2361891HQy c2361891HQy2 = this.LIZJ;
        if (c2361891HQy2 != null) {
            j2 = c2361891HQy2.LIZ;
        }
        long j3 = (j - j2) / 1000000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queue, sampleCount:");
        sb.append(this.LJ);
        sb.append(",acceleratingCount:");
        sb.append(this.LJFF);
        sb.append(", uturnCount:");
        sb.append(this.LJII);
        sb.append(", timeDiff:");
        sb.append(j3);
        return StringBuilderCache.release(sb);
    }

    public C2361701HQf(MotionConfig configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LJIILIIL = configs;
        boolean zIsCheckUTurn = configs.isCheckUTurn();
        this.LIZ = zIsCheckUTurn;
        this.LIZIZ = new C1HR2();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.LJIIIIZZ = timeUnit.toNanos(configs.getSensitivityParam().getMinWindowSize());
        this.LJIIIZ = timeUnit.toNanos(configs.getSensitivityParam().getMaxWindowSize());
        C2361881HQx c2361881HQx = new C2361881HQx(configs.getSensitivityParam());
        this.LJIIJ = c2361881HQx;
        UTurnParam uTurnParam = configs.getSensitivityParam().getUTurnParam();
        C20017613Dv c20017613Dv = new C20017613Dv(uTurnParam == null ? new UTurnParam() : uTurnParam);
        this.LJIIJJI = c20017613Dv;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c2361881HQx);
        if (zIsCheckUTurn) {
            arrayList.add(c20017613Dv);
        }
        this.LJIIL = arrayList;
    }
}
