package X;

import Y.ACListenerS112S0300000_43;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649570sv2 {
    public final C0BVE LIZ;

    public final C1649570sv2 LJ() {
        ((LiveDialog.Builder) this.LIZ).LJ(16.0f);
        return this;
    }

    public final C1649570sv2 LJII() {
        ((LiveDialog.Builder) this.LIZ).LJI(R.string.__res_0x7f11a3f3);
        return this;
    }

    public final LiveDialog LJIIIZ() {
        LiveDialog liveDialogLJII = ((LiveDialog.Builder) this.LIZ).LJII();
        Intrinsics.checkNotNullExpressionValue(liveDialogLJII, "show(...)");
        return liveDialogLJII;
    }

    public C1649570sv2(LiveDialog.Builder original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    public final C1649570sv2 LIZJ(boolean z) {
        ((LiveDialog.Builder) this.LIZ).LIZ.LJIIJ = z;
        return this;
    }

    public final C1649570sv2 LIZLLL(View view) {
        ((LiveDialog.Builder) this.LIZ).LIZ.LJFF = view;
        return this;
    }

    public final C1649570sv2 LJFF(CharSequence charSequence) {
        ((LiveDialog.Builder) this.LIZ).LIZ.LIZLLL = charSequence;
        return this;
    }

    public final C1649570sv2 LJI(DialogInterface.OnDismissListener onDismissListener) {
        ((LiveDialog.Builder) this.LIZ).LIZ.LJIIIIZZ = onDismissListener;
        return this;
    }

    public final C1649570sv2 LJIIIIZZ(CharSequence charSequence) {
        ((LiveDialog.Builder) this.LIZ).LIZ.LIZJ = charSequence;
        return this;
    }

    public final C1649570sv2 LIZIZ(CharSequence charSequence, ACListenerS112S0300000_43 aCListenerS112S0300000_43) {
        ((LiveDialog.Builder) this.LIZ).LIZJ(0, charSequence, aCListenerS112S0300000_43);
        return this;
    }

    public final C1649570sv2 LIZ(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        ((LiveDialog.Builder) this.LIZ).LIZIZ(i, i2, onClickListener);
        return this;
    }
}
