package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19500911Bc {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("push_tip")
    public final C19500711Ba LIZIZ;

    @SerializedName("publish_guide_tip")
    public final C11ET LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19500911Bc)) {
            return false;
        }
        C19500911Bc c19500911Bc = (C19500911Bc) obj;
        return this.LIZ == c19500911Bc.LIZ && Intrinsics.areEqual(this.LIZIZ, c19500911Bc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19500911Bc.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C19500711Ba c19500711Ba = this.LIZIZ;
        int iHashCode = (i + (c19500711Ba == null ? 0 : c19500711Ba.hashCode())) * 31;
        C11ET c11et = this.LIZJ;
        return iHashCode + (c11et != null ? c11et.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileTip(type=");
        sb.append(this.LIZ);
        sb.append(", pushTip=");
        sb.append(this.LIZIZ);
        sb.append(", publishGuideTip=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C11ET LIZ() {
        return this.LIZJ;
    }

    public final C19500711Ba LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C19500911Bc() {
        this(0, null, null);
    }

    public C19500911Bc(int i, C19500711Ba c19500711Ba, C11ET c11et) {
        this.LIZ = i;
        this.LIZIZ = c19500711Ba;
        this.LIZJ = c11et;
    }
}
