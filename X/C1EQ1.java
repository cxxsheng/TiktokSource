package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQ1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQ1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final String LJI;
    public final Map<String, Object> LJII;

    public C1EQ1(String tabId, String componentId, boolean z, Map map, int i, String leftText, long j, String rightText, String enterFrom) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = tabId;
        this.LIZIZ = leftText;
        this.LIZJ = rightText;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = i;
        this.LJI = enterFrom;
        this.LJII = map;
    }
}
