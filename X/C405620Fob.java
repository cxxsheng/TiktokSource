package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405620Fob {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("msg_id")
    public final Long LIZIZ;

    @SerializedName("conv_short_id")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405620Fob)) {
            return false;
        }
        C405620Fob c405620Fob = (C405620Fob) obj;
        return Intrinsics.areEqual(this.LIZ, c405620Fob.LIZ) && Intrinsics.areEqual(this.LIZIZ, c405620Fob.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c405620Fob.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetMessageExtBody(scene=");
        sb.append(this.LIZ);
        sb.append(", msgId=");
        sb.append(this.LIZIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C405620Fob() {
        this("", null, null);
    }

    public C405620Fob(String str, Long l, Long l2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
