package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21443018p7 {

    @SerializedName("image")
    public final C21442618p3 LIZ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C21442518p2 LIZIZ;

    @SerializedName("object")
    public final C21442718p4 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21443018p7)) {
            return false;
        }
        C21443018p7 c21443018p7 = (C21443018p7) obj;
        return Intrinsics.areEqual(this.LIZ, c21443018p7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21443018p7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21443018p7.LIZJ);
    }

    public final int hashCode() {
        C21442618p3 c21442618p3 = this.LIZ;
        int iHashCode = (c21442618p3 == null ? 0 : c21442618p3.hashCode()) * 31;
        C21442518p2 c21442518p2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c21442518p2 == null ? 0 : c21442518p2.hashCode())) * 31;
        C21442718p4 c21442718p4 = this.LIZJ;
        return iHashCode2 + (c21442718p4 != null ? c21442718p4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDUploadConfig(imageConfig=");
        sb.append(this.LIZ);
        sb.append(", videoConfig=");
        sb.append(this.LIZIZ);
        sb.append(", objectConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21442618p3 LIZ() {
        return this.LIZ;
    }

    public final C21442718p4 LIZIZ() {
        return this.LIZJ;
    }

    public final C21442518p2 LIZJ() {
        return this.LIZIZ;
    }

    public C21443018p7() {
        this(new C21442618p3("i.snssdk.com", 2, 10, 1, 2, 5, 1, 0), new C21442518p2("vas-lf-x.douyin.com", 2, 1, 40, 524288, 2, 30, 6, 40, 10000, 1, 1, 0, true), new C21442718p4("vas-lf-x.douyin.com", 2, 1, 40, 1048576, 524288, 2, 30, 6, 40, 10000, 1, 1, 0));
    }

    public C21443018p7(C21442618p3 c21442618p3, C21442518p2 c21442518p2, C21442718p4 c21442718p4) {
        this.LIZ = c21442618p3;
        this.LIZIZ = c21442518p2;
        this.LIZJ = c21442718p4;
    }
}
