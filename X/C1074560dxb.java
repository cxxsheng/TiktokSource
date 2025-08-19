package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074560dxb extends RecyclerView.ViewHolder {
    public final LinearLayout a;
    public final DuxTextView b;
    public final DuxImageView c;
    public final /* synthetic */ C1074550dxa d;

    public final void h2(String str) {
        if (str != null) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            DuxTextView duxTextView = this.b;
            if (duxTextView != null) {
                duxTextView.setText(str);
            }
        }
        DuxImageView duxImageView = this.c;
        if (duxImageView != null) {
            int i = this.d.b.f8634t;
            ViewUtilsKt.LJIIJJI(i, i, duxImageView);
        }
        DuxTextView duxTextView2 = this.b;
        if (duxTextView2 != null) {
            duxTextView2.setTextSize(0, this.d.b.u);
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 != null) {
            int i2 = this.d.b.v;
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), i2, linearLayout2.getPaddingRight(), i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1074560dxb(C1074550dxa c1074550dxa, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = c1074550dxa;
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pq6);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._286_res_0x7f0abd96);
        this.c = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nhp);
    }
}
