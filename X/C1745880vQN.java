package X;

import android.net.Uri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745880vQN {
    public final ImDynamicPatch LIZ;
    public final ClientData LIZIZ;
    public final Map<String, ? extends Object> LIZJ;
    public final Uri LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final HunterDynamicData LJI;
    public boolean LJII;

    public C1745880vQN() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1745880vQN)) {
            return false;
        }
        C1745880vQN c1745880vQN = (C1745880vQN) obj;
        return Intrinsics.areEqual(this.LIZ, c1745880vQN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1745880vQN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1745880vQN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1745880vQN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1745880vQN.LJ) && Intrinsics.areEqual(this.LJFF, c1745880vQN.LJFF) && Intrinsics.areEqual(this.LJI, c1745880vQN.LJI) && this.LJII == c1745880vQN.LJII;
    }

    public final int hashCode() {
        ImDynamicPatch imDynamicPatch = this.LIZ;
        int iHashCode = (imDynamicPatch == null ? 0 : imDynamicPatch.hashCode()) * 31;
        ClientData clientData = this.LIZIZ;
        int iHashCode2 = (iHashCode + (clientData == null ? 0 : clientData.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Uri uri = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HunterDynamicData hunterDynamicData = this.LJI;
        return ((iHashCode6 + (hunterDynamicData != null ? hunterDynamicData.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBulletParams(imDynamicPatch=");
        sb.append(this.LIZ);
        sb.append(", clientData=");
        sb.append(this.LIZIZ);
        sb.append(", ext=");
        sb.append(this.LIZJ);
        sb.append(", url=");
        sb.append(this.LIZLLL);
        sb.append(", bundle=");
        sb.append(this.LJ);
        sb.append(", channel=");
        sb.append(this.LJFF);
        sb.append(", preCreateData=");
        sb.append(this.LJI);
        sb.append(", isSampleLoad=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1745880vQN(ImDynamicPatch imDynamicPatch, ClientData clientData, Map map, Uri uri, String str, String str2, HunterDynamicData hunterDynamicData, int i) {
        uri = (i & 8) != 0 ? null : uri;
        str = (i & 16) != 0 ? null : str;
        str2 = (i & 32) != 0 ? null : str2;
        hunterDynamicData = (i & 64) != 0 ? null : hunterDynamicData;
        this.LIZ = imDynamicPatch;
        this.LIZIZ = clientData;
        this.LIZJ = map;
        this.LIZLLL = uri;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = hunterDynamicData;
        this.LJII = false;
    }
}
