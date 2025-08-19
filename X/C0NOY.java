package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOY, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NOY<T extends QModel> extends RecyclerView.ViewHolder {
    public abstract void h2(T t2);

    public Rect i2(int i) {
        return new Rect(0, 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NOY(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
