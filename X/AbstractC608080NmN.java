package X;

import X.AbstractC608220Nmb;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC608080NmN<T extends AbstractC608220Nmb> extends RecyclerView.ViewHolder {
    public final QUIManager a;

    public abstract void h2(T t2);

    public abstract void i2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC608080NmN(View view, QUIManager qUIManager) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = qUIManager;
    }
}
