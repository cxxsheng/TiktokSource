package com.bytedance.android.live.room.api.screenrotation.rotate;

import X.C1139804Rd;
import X.C1EMJ;
import X.C1EMK;
import X.C1EML;
import X.C1EMM;
import X.C1EMN;
import X.C1EMO;
import X.C1EMP;
import X.C1EMQ;
import X.C1EMR;
import X.C1EMS;
import X.C1EMT;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class RotateInnerRequest<T> extends C1EMJ<T> {
    public static final C1EMT LJI = new Object() { // from class: X.1EMT
    };
    public final C1EMQ LIZLLL;
    public final C1EMK<T> LJ;
    public final Lazy LJFF;

    public final C1139804Rd LIZIZ() {
        int i;
        LJI.getClass();
        Intrinsics.checkNotNullParameter(this, "innerRequest");
        C1EMK<T> c1emk = this.LJ;
        C1EMQ c1emq = this.LIZLLL;
        int i2 = 2;
        if (Intrinsics.areEqual(c1emq, C1EMS.LIZ)) {
            i = 1;
        } else if (Intrinsics.areEqual(c1emq, C1EMR.LIZ)) {
            i = 2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C1139804Rd c1139804Rd = new C1139804Rd(i);
        C1EML c1eml = c1emk.LIZIZ;
        if (Intrinsics.areEqual(c1eml, C1EMM.LIZ)) {
            i2 = 1;
        } else if (Intrinsics.areEqual(c1eml, C1EMO.LIZ)) {
            i2 = 3;
        } else if (!Intrinsics.areEqual(c1eml, C1EMP.LIZ)) {
            if (Intrinsics.areEqual(c1eml, C1EMN.LIZ)) {
                i2 = 0;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        c1139804Rd.LJ = i2;
        c1139804Rd.LIZ = c1emk.LIZ;
        c1139804Rd.LIZJ = c1emk.LIZJ;
        c1139804Rd.LIZLLL = this;
        return c1139804Rd;
    }

    @JvmStatic
    public static final RotateInnerRequest LIZ(C1139804Rd event) {
        C1EMQ c1emq;
        C1EML c1eml;
        LJI.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        RotateInnerRequest rotateInnerRequest = event.LIZLLL;
        if ((rotateInnerRequest instanceof RotateInnerRequest) && rotateInnerRequest != null) {
            return rotateInnerRequest;
        }
        int i = event.LIZIZ;
        if (i == 1 || i != 2) {
            c1emq = C1EMS.LIZ;
        } else {
            c1emq = C1EMR.LIZ;
        }
        int i2 = event.LJ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        c1eml = C1EMN.LIZ;
                    } else {
                        c1eml = C1EMO.LIZ;
                    }
                } else {
                    c1eml = C1EMP.LIZ;
                }
            } else {
                c1eml = C1EMM.LIZ;
            }
        } else {
            c1eml = C1EMN.LIZ;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        C1EMK c1emk = new C1EMK();
        String source = event.LIZ;
        Intrinsics.checkNotNullExpressionValue(source, "source");
        c1emk.LIZ = source;
        Intrinsics.checkNotNullParameter(c1eml, "<set-?>");
        c1emk.LIZIZ = c1eml;
        c1emk.LIZJ = (T) event.LIZJ;
        return new RotateInnerRequest(strValueOf, c1emq, c1emk);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotateInnerRequest(String tag, C1EMQ orientation, C1EMK<T> builder) {
        super(orientation, builder.LIZ, builder.LIZIZ, builder.LIZJ);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = orientation;
        this.LJ = builder;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 77));
    }
}
