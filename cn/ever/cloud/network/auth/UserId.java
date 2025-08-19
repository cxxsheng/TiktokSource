package cn.ever.cloud.network.auth;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UserId {
    public final long epUid;
    public final String thirdPartySecUid;
    public final String thirdPartyUid;

    private Object[] getObjects() {
        return new Object[]{this.thirdPartyUid, this.thirdPartySecUid, Long.valueOf(this.epUid)};
    }

    public final UserId copy(String thirdPartyUid, String str, long j) {
        Intrinsics.checkNotNullParameter(thirdPartyUid, "thirdPartyUid");
        return new UserId(thirdPartyUid, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserId) {
            return CheckNpe.checkEqual(((UserId) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserId:%s,%s,%s", getObjects());
    }

    public final long getEpUid() {
        return this.epUid;
    }

    public final String getThirdPartySecUid() {
        return this.thirdPartySecUid;
    }

    public final String getThirdPartyUid() {
        return this.thirdPartyUid;
    }

    public UserId(String thirdPartyUid, String str, long j) {
        Intrinsics.checkNotNullParameter(thirdPartyUid, "thirdPartyUid");
        this.thirdPartyUid = thirdPartyUid;
        this.thirdPartySecUid = str;
        this.epUid = j;
    }
}
