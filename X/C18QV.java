package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18QV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QV {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("is_private")
    public final Boolean LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C18QV() {
        this("no_one", null);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + (Intrinsics.areEqual(this.LIZIZ, Boolean.TRUE) ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C18QV.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagParams");
        C18QV c18qv = (C18QV) obj;
        if (Intrinsics.areEqual(this.LIZ, c18qv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18qv.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C18QV(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
