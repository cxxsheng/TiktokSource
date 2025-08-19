package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.05BX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05BX extends C0BF6<Object> {
    public final ViewGroup c;

    public C05BX(ViewGroup viewGroup) {
        super(new View(viewGroup.getContext()));
        this.c = viewGroup;
    }

    @Override // X.C0BF6
    public final void bind(Object obj, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new RecyclerView.LayoutParams(this.c.getMeasuredWidth(), 1));
    }
}
