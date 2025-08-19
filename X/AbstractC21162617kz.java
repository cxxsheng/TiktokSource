package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21162617kz<T extends RechargeItem> extends RecyclerView.ViewHolder {
    public T a;

    public abstract void i2();

    public abstract void j2();

    public void h2(T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21162617kz(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
