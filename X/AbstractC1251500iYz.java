package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0iYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1251500iYz {
    public final String LIZ = "OnPageChangeHelper";
    public int LIZIZ = -1;
    public int LIZJ = -1;

    public abstract void LIZ();

    public abstract int LIZIZ();

    public abstract void LIZLLL(float f, int i, int i2);

    public abstract void LJ(int i);

    public final void LIZJ(float f, int i) {
        float f2 = i + f;
        float fLIZIZ = LIZIZ() - 1;
        int i2 = 0;
        if (f2 == fLIZIZ) {
            f2 = fLIZIZ - 1.0E-4f;
        }
        int i3 = (int) f2;
        int i4 = i3 + 1;
        if (i4 > fLIZIZ) {
            LIZ();
        } else if (i3 != -1) {
            i2 = i4;
        } else {
            return;
        }
        try {
            LIZLLL(f2 % 1, i3, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ind1.OnPageChangeListenerHelper", "opagscr3", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof IndexOutOfBoundsException) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DuxIndicator: ");
                sb.append(e.getMessage());
                C1EI9.LIZIZ(str, StringBuilderCache.release(sb), e);
            } else {
                C1EI9.LIZIZ(this.LIZ, "抓住了一个Exception并ignore", e);
            }
        }
        int i5 = this.LIZIZ;
        if (i5 != -1) {
            if (i3 > i5) {
                Iterator<Integer> it = RangesKt___RangesKt.until(i5, i3).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    if (iNextInt != i2) {
                        try {
                            LJ(iNextInt);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.du.ind1.OnPageChangeListenerHelper", "opagscr3", "java/lang/Exception", ProfileManager.VERSION);
                            if (e2 instanceof IndexOutOfBoundsException) {
                                String str2 = this.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DuxIndicator: ");
                                sb2.append(e2.getMessage());
                                C1EI9.LIZIZ(str2, StringBuilderCache.release(sb2), e2);
                            } else {
                                C1EI9.LIZIZ(this.LIZ, "抓住了一个Exception并ignore", e2);
                            }
                        }
                    }
                }
            }
            int i6 = this.LIZJ;
            if (i2 < i6 && i6 <= fLIZIZ) {
                Iterator<Integer> it2 = new IntRange(i2 + 1, this.LIZJ).iterator();
                while (it2.hasNext()) {
                    int iNextInt2 = ((IntIterator) it2).nextInt();
                    if (iNextInt2 != i3) {
                        try {
                            LJ(iNextInt2);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.du.ind1.OnPageChangeListenerHelper", "opagscr3", "java/lang/Exception", ProfileManager.VERSION);
                            if (e3 instanceof IndexOutOfBoundsException) {
                                String str3 = this.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("DuxIndicator: ");
                                sb3.append(e3.getMessage());
                                C1EI9.LIZIZ(str3, StringBuilderCache.release(sb3), e3);
                            } else {
                                C1EI9.LIZIZ(this.LIZ, "抓住了一个Exception并ignore", e3);
                            }
                        }
                    }
                }
            }
        }
        this.LIZIZ = i3;
        this.LIZJ = i2;
    }
}
