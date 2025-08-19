package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Cxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2251531Cxg extends AbstractC2251541Cxh {
    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ");
        sb.append(this.LIZ.getLong(this.LIZIZ, 0L));
        sb.append(" → ");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        this.LIZ.edit().putLong(this.LIZIZ, jCurrentTimeMillis).apply();
    }

    public final boolean LIZ() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.getLong(this.LIZIZ, 0L);
        C2251521Cxf c2251521Cxf = (C2251521Cxf) this;
        if (jCurrentTimeMillis >= c2251521Cxf.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExecutable = ");
        sb.append(z);
        sb.append(", now - lastTime = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", maxTimestamp = ");
        sb.append(c2251521Cxf.LIZJ);
        sb.append(", isNegative = ");
        sb.append(false);
        StringBuilderCache.release(sb);
        return z;
    }

    public AbstractC2251531Cxg(String str, C2251561Cxj c2251561Cxj, Context context) {
        super(str, c2251561Cxj, context);
    }
}
