package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use com.ss.android.ugc.aweme.filter.view.internal.main.FilterView")
/* renamed from: X.0SXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727260SXx {
    public final AppCompatActivity LIZ;
    public FrameLayout LIZIZ;
    public C0SY4 LIZJ;
    public C0GX3 LIZLLL;
    public C0SYB LJ;
    public EditContextModel LJFF;
    public EditReportModel LJI;
    public boolean LJII;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterParams:%s", this.LIZ);
    }

    public C727260SXx(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJII = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C727260SXx)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C727260SXx) obj).LIZ}, new Object[]{this.LIZ});
    }
}
