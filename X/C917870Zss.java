package X;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917870Zss {
    public String LIZ;
    public final List<C20034513Ki> LIZIZ;
    public final float[] LIZJ;

    public C917870Zss() {
        this(null);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        List<C20034513Ki> list = this.LIZIZ;
        int iHashCode3 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode2 + iHashCode) * 31;
        float[] fArr = this.LIZJ;
        if (fArr != null) {
            iHashCode3 = Arrays.hashCode(fArr);
        }
        return i + iHashCode3;
    }

    public C917870Zss(Object obj) {
        this.LIZ = "{}";
        this.LIZIZ = null;
        this.LIZJ = null;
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
        if (!Intrinsics.areEqual(C917870Zss.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livehostapi.business.depend.ai.LiveAiPackageExtraParam");
        C917870Zss c917870Zss = (C917870Zss) obj;
        if (!Intrinsics.areEqual(this.LIZ, c917870Zss.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c917870Zss.LIZIZ)) {
            return false;
        }
        float[] fArr = this.LIZJ;
        if (fArr != null) {
            float[] fArr2 = c917870Zss.LIZJ;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (c917870Zss.LIZJ != null) {
            return false;
        }
        return true;
    }
}
