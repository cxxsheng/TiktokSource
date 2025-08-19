package X;

import com.bytedance.kmp.live.commonui.feed.FlexDuxStatusInfo;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;

/* renamed from: X.0ExH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385520ExH {
    public final C385720Exb LIZ = new C385720Exb(new InterfaceC385540ExJ() { // from class: X.0ExI
        public final int LIZ = 2;

        public final int hashCode() {
            return -this.LIZ;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof C385530ExI) && this.LIZ == ((C385530ExI) obj).LIZ) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC385540ExJ
        public final int[] LIZ(int i, int i2) {
            int i3;
            int i4 = this.LIZ;
            int i5 = i - (i2 * (i4 - 1));
            int i6 = i5 / i4;
            int i7 = i5 % i4;
            int[] iArr = new int[i4];
            for (int i8 = 0; i8 < i4; i8++) {
                if (i8 < i7) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                iArr[i8] = i3 + i6;
            }
            return iArr;
        }
    });
    public FlexDuxStatusInfo LIZIZ;
    public FlexListFooterStatusInfo LIZJ;
}
