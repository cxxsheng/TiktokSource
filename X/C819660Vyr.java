package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819660Vyr {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final OfflineInfo.Phone LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C819660Vyr)) {
            return false;
        }
        C819660Vyr c819660Vyr = (C819660Vyr) obj;
        return Intrinsics.areEqual(this.LIZ, c819660Vyr.LIZ) && this.LIZIZ == c819660Vyr.LIZIZ && this.LIZJ == c819660Vyr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c819660Vyr.LIZLLL) && Intrinsics.areEqual(this.LJ, c819660Vyr.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OfflineInfo.Phone phone = this.LJ;
        return iHashCode2 + (phone != null ? phone.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallPhoneData(callPhoneNumber=");
        sb.append(this.LIZ);
        sb.append(", getBySmartPhoneSdk=");
        sb.append(this.LIZIZ);
        sb.append(", isSmart=");
        sb.append(this.LIZJ);
        sb.append(", callInfoStr=");
        sb.append(this.LIZLLL);
        sb.append(", phone=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C819660Vyr(String callPhoneNumber, boolean z, boolean z2, String str, OfflineInfo.Phone phone) {
        Intrinsics.checkNotNullParameter(callPhoneNumber, "callPhoneNumber");
        this.LIZ = callPhoneNumber;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = phone;
    }
}
