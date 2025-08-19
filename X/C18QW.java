package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18QW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QW {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("is_private")
    public boolean LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C18QW() {
        this("", true);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + (this.LIZIZ ? 1 : 0);
    }

    public final void LIZJ(boolean z) {
        this.LIZIZ = z;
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
        if (!Intrinsics.areEqual(C18QW.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.recommend.LocalHashTag");
        C18QW c18qw = (C18QW) obj;
        if (Intrinsics.areEqual(this.LIZ, c18qw.LIZ) && this.LIZIZ == c18qw.LIZIZ) {
            return true;
        }
        return false;
    }

    public C18QW(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
