package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899712mm {
    public int LIZ;
    public final String LIZIZ;
    public int LIZJ;

    public C19899712mm() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19899712mm) {
            return CheckNpe.checkEqual(((C19899712mm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditTipAreaUi:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C19899712mm(int i) {
        this(0, "", 8);
    }

    public static C19899712mm LIZ(C19899712mm c19899712mm, String editContentTipContent, int i) {
        int i2 = c19899712mm.LIZ;
        c19899712mm.getClass();
        Intrinsics.checkNotNullParameter(editContentTipContent, "editContentTipContent");
        return new C19899712mm(i2, editContentTipContent, i);
    }

    public C19899712mm(int i, String editContentTipContent, int i2) {
        Intrinsics.checkNotNullParameter(editContentTipContent, "editContentTipContent");
        this.LIZ = i;
        this.LIZIZ = editContentTipContent;
        this.LIZJ = i2;
    }
}
