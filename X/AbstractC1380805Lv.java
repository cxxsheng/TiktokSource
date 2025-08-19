package X;

import X.InterfaceC1381205Lz;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1380805Lv<T extends InterfaceC1381205Lz> extends RecyclerView.ViewHolder {
    public Function0<Unit> a;

    public abstract void h2(T t2);

    public abstract void i2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1380805Lv(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
