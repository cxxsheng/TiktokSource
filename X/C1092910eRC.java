package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.share.ShareItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092910eRC {
    public final String LIZ;
    public final ShareItemType LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092910eRC)) {
            return false;
        }
        C1092910eRC c1092910eRC = (C1092910eRC) obj;
        return Intrinsics.areEqual(this.LIZ, c1092910eRC.LIZ) && this.LIZIZ == c1092910eRC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1092910eRC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ShareItemType shareItemType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (shareItemType == null ? 0 : shareItemType.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommonInfo(itemId=");
        sb.append(this.LIZ);
        sb.append(", shareItemType=");
        sb.append(this.LIZIZ);
        sb.append(", imEventbusId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1092910eRC(String str, ShareItemType shareItemType, Integer num) {
        this.LIZ = str;
        this.LIZIZ = shareItemType;
        this.LIZJ = num;
    }
}
