package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710650uVY {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public ConstraintLayout LIZIZ;

    public C1710650uVY(int i) {
        this.LIZ = i;
    }

    public final ConstraintLayout LIZ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.LIZIZ == null) {
            LIZIZ(context, parent);
        }
        ConstraintLayout constraintLayout = this.LIZIZ;
        Intrinsics.checkNotNull(constraintLayout);
        return constraintLayout;
    }

    public final void LIZIZ(Context context, ViewGroup parent) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = this.LIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = R.layout.__res_0x7f0d1973;
                } else {
                    i = R.layout.__res_0x7f0d1951;
                }
            } else {
                i = R.layout.__res_0x7f0d1975;
            }
        } else {
            i = R.layout.__res_0x7f0d1974;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.LIZIZ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
