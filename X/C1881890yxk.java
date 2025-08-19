package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881890yxk {
    public ShootPositionRecommend.SicilyImageStruct LIZIZ;
    public boolean LIZ = true;
    public List<ShootPositionCommon.ShootPosition> LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1881890yxk)) {
            return false;
        }
        C1881890yxk c1881890yxk = (C1881890yxk) obj;
        return this.LIZ == c1881890yxk.LIZ && Intrinsics.areEqual(this.LIZIZ, c1881890yxk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1881890yxk.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ShootPositionRecommend.SicilyImageStruct sicilyImageStruct = this.LIZIZ;
        int iHashCode = (i + (sicilyImageStruct == null ? 0 : sicilyImageStruct.hashCode())) * 31;
        List<ShootPositionCommon.ShootPosition> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cache(isLoading=");
        sb.append(this.LIZ);
        sb.append(", remoteImageInfo=");
        sb.append(this.LIZIZ);
        sb.append(", recommendData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1881890yxk(ShootPositionRecommend.SicilyImageStruct sicilyImageStruct) {
        this.LIZIZ = sicilyImageStruct;
    }
}
