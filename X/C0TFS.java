package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFS {
    public final Drawable LIZ;
    public final String LIZIZ;
    public final CharSequence LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final float LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TFS) {
            return CheckNpe.checkEqual(((C0TFS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionAlertDialogParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0TFS(Drawable icon, String title, CharSequence desc, String cancelTxt, String confirmTxt) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(cancelTxt, "cancelTxt");
        Intrinsics.checkNotNullParameter(confirmTxt, "confirmTxt");
        this.LIZ = icon;
        this.LIZIZ = title;
        this.LIZJ = desc;
        this.LIZLLL = cancelTxt;
        this.LJ = confirmTxt;
        this.LJFF = 0.5f;
    }
}
