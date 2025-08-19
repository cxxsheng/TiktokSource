package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;

/* renamed from: X.18U6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18U6 {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public Long LJIILJJIL;
    public boolean LJIILL;
    public InterfaceC1569450qpo LJIILLIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashPickModel(isRealtimeV1=");
        sb.append(this.LIZ);
        sb.append(", isNormalSplash=");
        sb.append(this.LJIIIZ);
        sb.append(", isTopView=");
        sb.append(this.LJIIJ);
        sb.append(", adId=");
        sb.append(this.LIZIZ);
        sb.append("splashShowType=");
        sb.append(this.LJI);
        sb.append(", topViewId=");
        sb.append(this.LIZJ);
        sb.append(", splashAdCreativeId=");
        sb.append(this.LJ);
        sb.append(", splashAdLoadType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18U6(boolean z, String str, String str2, String str3, Long l, Integer num, Integer num2, boolean z2, boolean z3) {
        boolean z4;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        int i = 0;
        if (num2 != null && (num2.intValue() == 0 || num2.intValue() == -101)) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJIIIZ = z4;
        this.LJIIJ = StringExtKt.isNotNullOrEmpty(str2);
        if (num2 != null && num2.intValue() == -1) {
            i = 1;
        }
        this.LJIIJJI = i;
    }
}
