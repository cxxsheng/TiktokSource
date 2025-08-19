package X;

import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399600mPr {
    public final long LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final InterfaceC1036180cxh LIZLLL;
    public final DuxPopover.OnBubbleDismissListener LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1399600mPr)) {
            return false;
        }
        C1399600mPr c1399600mPr = (C1399600mPr) obj;
        return this.LIZ == c1399600mPr.LIZ && Intrinsics.areEqual(this.LIZIZ, c1399600mPr.LIZIZ) && this.LIZJ == c1399600mPr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1399600mPr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1399600mPr.LJ) && this.LJFF == c1399600mPr.LJFF;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        InterfaceC1036180cxh interfaceC1036180cxh = this.LIZLLL;
        int iHashCode2 = (i2 + (interfaceC1036180cxh == null ? 0 : interfaceC1036180cxh.hashCode())) * 31;
        DuxPopover.OnBubbleDismissListener onBubbleDismissListener = this.LJ;
        return ((iHashCode2 + (onBubbleDismissListener != null ? onBubbleDismissListener.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeekBarPopParam(position=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", autoDismissDelayMills=");
        sb.append(this.LIZJ);
        sb.append(", showListener=");
        sb.append(this.LIZLLL);
        sb.append(", dismissListener=");
        sb.append(this.LJ);
        sb.append(", ignoreWhenShowing=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1399600mPr(long j, String str, long j2, InterfaceC1036180cxh interfaceC1036180cxh, DuxPopover.OnBubbleDismissListener onBubbleDismissListener, boolean z) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = j2;
        this.LIZLLL = interfaceC1036180cxh;
        this.LJ = onBubbleDismissListener;
        this.LJFF = z;
    }
}
