package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1593310rSI {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1593310rSI() {
        int i = 0;
        this(i, i, 15);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeightInfo(expectedHeight=");
        sb.append(this.LIZ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1593310rSI(int i, int i2, int i3) {
        String str;
        i = (i3 & 1) != 0 ? -10086 : i;
        i2 = (i3 & 2) != 0 ? -10086 : i2;
        if ((i3 & 8) != 0) {
            str = "default";
        } else {
            str = null;
        }
        this(i, i2, 0, str);
    }

    public C1593310rSI(int i, int i2, int i3, String platformStrategyLevel) {
        Intrinsics.checkNotNullParameter(platformStrategyLevel, "platformStrategyLevel");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = platformStrategyLevel;
    }
}
