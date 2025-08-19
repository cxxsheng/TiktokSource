package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20849316bY {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Runnable LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20849316bY) {
            return CheckNpe.checkEqual(((C20849316bY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImBottomPhoneClickDialog$Builder$DialogItemInformation:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20849316bY(String dialogItemName, float f, float f2, Runnable dialogItemClick) {
        Intrinsics.checkNotNullParameter(dialogItemName, "dialogItemName");
        Intrinsics.checkNotNullParameter(dialogItemClick, "dialogItemClick");
        this.LIZ = dialogItemName;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = R.color.__res_0x7f061022;
        this.LJ = 17;
        this.LJFF = R.drawable.im_dialog_textview_frame;
        this.LJI = dialogItemClick;
    }
}
