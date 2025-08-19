package X;

import com.bytedance.android.formatimpl.typer.BaseTypeWriter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1E2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279131E2q extends BaseTypeWriter {
    public final boolean LJIL;
    public final long LJJ;
    public final long LJJI;
    public final long LJJIFFI;
    public final double LJJII;
    public long LJJIII;
    public Long LJJIIJ;

    @Override // com.bytedance.android.formatimpl.typer.BaseTypeWriter
    public final Object LIZJ() {
        Pair pair;
        boolean z;
        int i = this.LJIIJ + 1;
        long jExp = (long) (this.LJJIII * Math.exp((-(this.LJIIL.length() - i)) / 100.0d));
        if (jExp == 0) {
            jExp = this.LJJ;
        }
        long j = this.LJJI;
        if (jExp <= j) {
            pair = new Pair(Long.valueOf(this.LJJI), Integer.valueOf((int) Math.round(j / jExp)));
        } else {
            long j2 = this.LJJIFFI;
            if (jExp >= j2) {
                pair = new Pair(Long.valueOf(j2), 1);
            } else {
                double d = jExp;
                double d2 = this.LJJII;
                if (d >= d2) {
                    pair = new Pair(Long.valueOf(jExp), 1);
                } else {
                    pair = new Pair(Long.valueOf((long) this.LJJII), Integer.valueOf((int) Math.round(d2 / d)));
                }
            }
        }
        ALogger.i("DynamicTypeWriter", "seedDelay:" + this.LJJIII + " tempDelay:" + jExp + " trueDelay:" + ((Number) pair.getFirst()).longValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" 剩余待输出字符数: ");
        sb.append(this.LJIIL.length() - i);
        sb.append("， ");
        sb.append(pair);
        sb.append("， content ");
        sb.append(this.LJIIL);
        ALogger.i("DynamicTypeWriter", StringBuilderCache.release(sb));
        int iIntValue = ((Number) pair.getSecond()).intValue();
        int i2 = 0;
        while (true) {
            if (i >= this.LJIIJJI) {
                break;
            }
            String strValueOf = String.valueOf(this.LJIIL.charAt(i));
            if (this.LJIILLIIL.contains(strValueOf) && this.LJIL) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
            byte[] bytes = strValueOf.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            i2 += length;
            if (iIntValue <= 1 || i + iIntValue >= this.LJIIJJI) {
                if (length > 2 || i2 >= this.LJIILJJIL || this.LIZLLL) {
                    break;
                }
                if (iIntValue <= 1) {
                    continue;
                }
                i++;
            }
            int i3 = i + iIntValue;
            if (i3 < this.LJIIJJI) {
                i = i3;
                break;
            }
            i++;
        }
        this.LJIIJ = i;
        return pair.getFirst();
    }

    @Override // com.bytedance.android.formatimpl.typer.BaseTypeWriter
    public final void LIZIZ(boolean z) {
        long j;
        if (!z) {
            Long l = this.LJJIIJ;
            if (l != null) {
                long jLongValue = l.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int length = this.LJIIL.length();
                if (length > 0) {
                    j = (jCurrentTimeMillis - jLongValue) / length;
                    if (j >= this.LJJIFFI) {
                        j = this.LJJ;
                    }
                } else {
                    j = this.LJJ;
                }
            } else {
                j = this.LJJ;
            }
            this.LJJIII = j;
            return;
        }
        this.LJJIII = this.LJJ;
        this.LJJIIJ = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279131E2q(C2278741E1d config, C2279151E2s delayConfig) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delayConfig, "delayConfig");
        this.LJJII = 16.666666666666668d;
        this.LJIL = false;
        this.LJJ = delayConfig.LIZIZ();
        this.LJJI = delayConfig.LIZLLL();
        this.LJJIFFI = delayConfig.LIZJ();
        this.LIZJ = delayConfig.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279131E2q(C2278741E1d config, C1719880ukR delayConfig) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delayConfig, "delayConfig");
        this.LJJII = 16.666666666666668d;
        this.LJIL = true;
        this.LJJ = delayConfig.LIZIZ();
        this.LJJI = delayConfig.LIZLLL();
        this.LJJIFFI = delayConfig.LIZJ();
        this.LJ = delayConfig.LJFF();
        this.LIZJ = delayConfig.LIZ();
    }
}
