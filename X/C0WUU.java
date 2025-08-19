package X;

import android.app.Dialog;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WUU {
    public final TextView LIZ;
    public final TextView LIZIZ;
    public final Button LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final Dialog LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WUU)) {
            return false;
        }
        C0WUU c0wuu = (C0WUU) obj;
        return Intrinsics.areEqual(this.LIZ, c0wuu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wuu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wuu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wuu.LIZLLL) && Intrinsics.areEqual(this.LJ, c0wuu.LJ) && Intrinsics.areEqual(this.LJFF, c0wuu.LJFF);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        TextView textView2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (textView2 == null ? 0 : textView2.hashCode())) * 31;
        Button button = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (button == null ? 0 : button.hashCode())) * 31;
        View view = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (view2 == null ? 0 : view2.hashCode())) * 31;
        Dialog dialog = this.LJFF;
        return iHashCode5 + (dialog != null ? dialog.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CFOnboardingUI(titleTv=");
        sb.append(this.LIZ);
        sb.append(", descriptionTv=");
        sb.append(this.LIZIZ);
        sb.append(", nextBtn=");
        sb.append(this.LIZJ);
        sb.append(", invitePullView=");
        sb.append(this.LIZLLL);
        sb.append(", leftCloseView=");
        sb.append(this.LJ);
        sb.append(", dialog=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0WUU(TextView textView, DmtTextView dmtTextView, DuxButton duxButton, View view, View view2, Dialog dialog) {
        this.LIZ = textView;
        this.LIZIZ = dmtTextView;
        this.LIZJ = duxButton;
        this.LIZLLL = view;
        this.LJ = view2;
        this.LJFF = dialog;
    }
}
