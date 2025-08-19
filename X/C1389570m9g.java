package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "tracking")
/* renamed from: X.0m9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389570m9g extends AbstractC1389580m9h {

    @SerializedName("extra_track_status")
    public final String LIZ;

    @SerializedName("track_status")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389570m9g)) {
            return false;
        }
        C1389570m9g c1389570m9g = (C1389570m9g) obj;
        return Intrinsics.areEqual(this.LIZ, c1389570m9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389570m9g.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackingData(extrackStatus=");
        sb.append(this.LIZ);
        sb.append(", defaultBizTrackStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1389570m9g(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
