package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2238508j6<T> extends RecyclerView.ViewHolder {
    public final View a;

    public abstract void h2(T t2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2238508j6(SmartImageView itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }
}
