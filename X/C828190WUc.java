package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828190WUc extends RecyclerView.ViewHolder {
    public HSImageView a;
    public TextView b;
    public View c;
    public String d;

    public final void i2() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setBackgroundResource(R.drawable.__res_0x7f08220d);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C828190WUc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void h2(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setBackgroundResource(R.drawable.__res_0x7f08220b);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
