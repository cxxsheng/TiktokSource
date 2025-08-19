package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04s9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1275404s9 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final DuxTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1275404s9(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (DuxTextView) view;
    }

    public final void h2(int i, String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!z2) {
            this.a.setBackground(null);
            this.a.setPadding(0, 0, 0, 0);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        } else if (z) {
            this.a.setPadding(i, 0, i, 0);
            this.a.setBackgroundResource(R.drawable.__res_0x7f080c77);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060180));
        } else {
            this.a.setPadding(i, 0, i, 0);
            this.a.setBackgroundResource(R.drawable.__res_0x7f080c76);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        }
        this.a.setText(text);
    }
}
