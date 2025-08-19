package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CY {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iIntValue = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode2 + iHashCode) * 31;
        Integer num = this.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i + iIntValue;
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
        if (!Intrinsics.areEqual(C14CY.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.service.UserCheckInfo");
        C14CY c14cy = (C14CY) obj;
        if (Intrinsics.areEqual(this.LIZ, c14cy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14cy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14cy.LIZJ)) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C14CY(String str, String str2, Integer num, String str3) {
        this(str, str2, num, str3, "");
    }

    public C14CY(String sceneType, String str, Integer num, String str2, String uid) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = sceneType;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = uid;
    }
}
