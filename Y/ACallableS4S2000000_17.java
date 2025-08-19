package Y;

import X.C0S6S;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACallableS4S2000000_17 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS4S2000000_17 aCallableS4S2000000_17) {
        boolean z;
        String str = aCallableS4S2000000_17.s0;
        Intrinsics.checkNotNull(str);
        String str2 = aCallableS4S2000000_17.s1;
        Intrinsics.checkNotNull(str2);
        if (VEUtils.getMusicDefaultAlgorithm(str, str2) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$1(ACallableS4S2000000_17 aCallableS4S2000000_17) {
        boolean z;
        String str = aCallableS4S2000000_17.s0;
        Intrinsics.checkNotNull(str);
        String str2 = aCallableS4S2000000_17.s1;
        Intrinsics.checkNotNull(str2);
        int musicDefaultAlgorithm = VEUtils.getMusicDefaultAlgorithm(str, str2);
        C0S6S c0s6s = C0S6S.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMusicDefaultAlgorithm ve ");
        sb.append(musicDefaultAlgorithm);
        C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
        if (musicDefaultAlgorithm == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public ACallableS4S2000000_17(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
