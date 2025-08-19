package X;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6A extends RecyclerView.ViewHolder {
    public final /* synthetic */ C0V69 a;

    public final void i2(C0V52 c0v52) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c0v52.LIZ());
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar));
        lightenImageRequestBuilderLoad.display();
    }

    public final void h2(View view) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view));
        constraintSet.clear(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_5_res_0x7f0a7879).getId(), 2);
        constraintSet.connect(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_5_res_0x7f0a7879).getId(), 2, view.getId(), 1);
        constraintSet.applyTo((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V6A(C0V69 c0v69, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = c0v69;
    }
}
