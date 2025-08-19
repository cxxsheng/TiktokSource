package X;

import Y.AObjectS151S0100000_13;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Laf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549860Laf extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final Fragment b;
    public final Lazy c;
    public final AObjectS151S0100000_13 d;
    public final AvatarImageView e;
    public final TextView f;
    public final ImageView g;
    public C550860LcH h;

    public final void h2(C550860LcH c550860LcH, C550860LcH c550860LcH2) {
        String strLIZIZ;
        if (c550860LcH2 != null) {
            String strLIZIZ2 = c550860LcH2.LIZIZ();
            if (c550860LcH != null) {
                strLIZIZ = c550860LcH.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ2, strLIZIZ)) {
                this.g.setVisibility(0);
                return;
            }
        }
        this.g.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C549860Laf(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = itemView;
        this.b = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 450));
        this.d = new AObjectS151S0100000_13(this, 79);
        this.e = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.right);
    }
}
