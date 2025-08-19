package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10FC, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10FC<T> extends C10KU<T> {
    public final C10FB<T> LIZ;

    @Override // X.C10KU
    public boolean LIZLLL() {
        return true;
    }

    public C10FC(C10F4 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    @Override // X.C10KU
    public final void LIZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LIZ(holder);
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        if (view.getVisibility() == 8) {
            if (view.getTag(R.id.kmw) == null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                view.setTag(R.id.kmw, Integer.valueOf(layoutParams.height));
                view.setTag(R.id._4_8_res_0x7f0acab1, Integer.valueOf(layoutParams.width));
                layoutParams.height = 0;
                layoutParams.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            return;
        }
        if (view.getTag(R.id.kmw) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Object tag = view.getTag(R.id.kmw);
            if (tag != null) {
                layoutParams2.height = ((Integer) tag).intValue();
                Object tag2 = view.getTag(R.id._4_8_res_0x7f0acab1);
                if (tag2 != null) {
                    layoutParams2.width = ((Integer) tag2).intValue();
                    view.setTag(R.id.kmw, null);
                    view.setTag(R.id._4_8_res_0x7f0acab1, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 != null && layoutParams3.height == 0) {
            return;
        }
        view.getLayoutParams();
    }

    @Override // X.C10KU
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, C2180481AFf<T, ?, ?> manager, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(manager, "manager");
        return this.LIZ.LIZ(parent, manager);
    }

    @Override // X.C10KU
    public final void LIZIZ(List<? extends T> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.LIZ.LIZIZ(items, holder, payloads);
    }
}
