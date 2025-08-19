package X;

import Y.ACListenerS540S0100000_12;
import Y.ADListenerS705S0100000_16;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703710RcE implements InterfaceC704870Re6 {
    public static final C703710RcE LIZ = new C703710RcE();

    @Override // X.InterfaceC704870Re6
    public final void LIZ(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f110f69);
        c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f110f68);
        c1drd.LIZ(activity.getString(R.string.__res_0x7f110cca), new ACListenerS540S0100000_12(activity, 31));
        c1drd.LIZ.LJIJJ = new ADListenerS705S0100000_16(activity, 1);
        CreativeStyleDialogFactory.LIZ(activity, 1405, c1drd).show();
    }
}
