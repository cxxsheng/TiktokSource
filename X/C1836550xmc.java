package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836550xmc {
    public final OtherPublicGroup LIZ;
    public final CheckMsgInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1836550xmc)) {
            return false;
        }
        C1836550xmc c1836550xmc = (C1836550xmc) obj;
        return Intrinsics.areEqual(this.LIZ, c1836550xmc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1836550xmc.LIZIZ);
    }

    public final int hashCode() {
        OtherPublicGroup otherPublicGroup = this.LIZ;
        int iHashCode = (otherPublicGroup == null ? 0 : otherPublicGroup.hashCode()) * 31;
        CheckMsgInfo checkMsgInfo = this.LIZIZ;
        return iHashCode + (checkMsgInfo != null ? checkMsgInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoToOpenLiveVipEvent(group=");
        sb.append(this.LIZ);
        sb.append(", checkMsgInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1836550xmc() {
        this(null, null);
    }

    public C1836550xmc(OtherPublicGroup otherPublicGroup, CheckMsgInfo checkMsgInfo) {
        this.LIZ = otherPublicGroup;
        this.LIZIZ = checkMsgInfo;
    }
}
