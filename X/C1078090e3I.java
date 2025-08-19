package X;

import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078090e3I {
    public final TextView LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final View LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1078090e3I) {
            return CheckNpe.checkEqual(((C1078090e3I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeBehindCommentParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1078090e3I(TextView textView, String startText, String endText, boolean z, int i, int i2, View itemView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(startText, "startText");
        Intrinsics.checkNotNullParameter(endText, "endText");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = textView;
        this.LIZIZ = startText;
        this.LIZJ = endText;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = itemView;
    }
}
