package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593320rSJ extends C1593310rSI {
    public final int LJ;

    @Override // X.C1593310rSI
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtendsHeightInfo(roomChannelHeight=");
        sb.append(this.LJ);
        sb.append(", expectedHeight=");
        sb.append(this.LIZ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1593320rSJ(int i, int i2, int i3, int i4, String platformStrategyLevel, int i5) {
        i3 = (i5 & 4) != 0 ? -10086 : i3;
        i4 = (i5 & 8) != 0 ? 0 : i4;
        platformStrategyLevel = (i5 & 16) != 0 ? "default" : platformStrategyLevel;
        Intrinsics.checkNotNullParameter(platformStrategyLevel, "platformStrategyLevel");
        super(i2, i3, i4, platformStrategyLevel);
        this.LJ = i;
    }
}
