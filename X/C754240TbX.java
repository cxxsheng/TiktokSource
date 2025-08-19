package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754240TbX {
    public final int LIZ;
    public final boolean LIZIZ;
    public long LIZJ;

    public /* synthetic */ C754240TbX() {
        this(1000, true);
    }

    public C754240TbX(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }

    public static void LIZ(C754240TbX c754240TbX, Function0 action) {
        boolean z;
        int i = c754240TbX.LIZ;
        c754240TbX.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - c754240TbX.LIZJ > i) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allow:");
        sb.append(z);
        sb.append(" gap:");
        sb.append(jCurrentTimeMillis - c754240TbX.LIZJ);
        sb.append(" filterGap:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            if (c754240TbX.LIZIZ) {
                c754240TbX.LIZJ = jCurrentTimeMillis;
            }
            action.invoke();
        } else {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("InvokeFilter ");
            sb2.append(strRelease);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        }
    }
}
