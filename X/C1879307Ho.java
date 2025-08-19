package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1879307Ho extends C0XF0<C1879407Hp, RecyclerView.ViewHolder> {
    public final boolean b;

    public C1879307Ho(boolean z) {
        this.b = z;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C952940anR(new TextView(parent.getContext()));
    }

    public static void LJIIIIZZ(RecyclerView.ViewHolder viewHolder, C1879407Hp c1879407Hp) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams != null) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(C1621630sBy.LIZJ(c1879407Hp.LIZLLL.left), C1621630sBy.LIZJ(c1879407Hp.LIZLLL.top), C1621630sBy.LIZJ(c1879407Hp.LIZLLL.right), C1621630sBy.LIZJ(c1879407Hp.LIZLLL.bottom));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
        }
    }

    @Override // X.C0XF0
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(final RecyclerView.ViewHolder holder, final C1879407Hp item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        if (this.b) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
        } else {
            textView.setTextColor(C1621630sBy.LJ(item.LIZIZ));
        }
        textView.setTextSize(1, item.LIZJ);
        textView.setText(item.LIZ);
        if (textView.getLayoutParams() != null) {
            LJIIIIZZ(holder, item);
        } else {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.07Hq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1879307Ho c1879307Ho = this.a;
                    RecyclerView.ViewHolder viewHolder = holder;
                    C1879407Hp c1879407Hp = item;
                    c1879307Ho.getClass();
                    C1879307Ho.LJIIIIZZ(viewHolder, c1879407Hp);
                }
            });
        }
    }
}
