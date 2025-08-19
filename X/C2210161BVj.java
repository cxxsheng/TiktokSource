package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210161BVj {
    public final C1BV7 LIZ;

    public C2210161BVj(C1BV7 tabViewManager) {
        Intrinsics.checkNotNullParameter(tabViewManager, "tabViewManager");
        this.LIZ = tabViewManager;
    }

    public final boolean LIZ(String str, int i, int i2, int i3) {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRightIconSize, tabId: ");
        sb.append(str);
        sb.append(", iconWidth: ");
        sb.append(i);
        sb.append(", iconHeight: ");
        sb.append(i2);
        sb.append(", iconMarginStart: ");
        sb.append(i3);
        c1btg.LIZLLL("SideIconManager", StringBuilderCache.release(sb));
        C1BVU c1bvuLJJLIIIJLLLLLLLZ = this.LIZ.LJJLIIIJLLLLLLLZ(str);
        if (c1bvuLJJLIIIJLLLLLLLZ == null) {
            return false;
        }
        if (8 <= i && i < 15 && 8 <= i2 && i2 < 15 && i3 >= 0 && i3 < 3) {
            c1bvuLJJLIIIJLLLLLLLZ.D4(i, i2, i3);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setRightIconSize, tabId: ");
        sb2.append(str);
        sb2.append(", size invalid.");
        c1btg.LIZ("SideIconManager", StringBuilderCache.release(sb2));
        return false;
    }
}
