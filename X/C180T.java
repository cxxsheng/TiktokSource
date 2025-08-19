package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;

/* renamed from: X.180T, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C180T<T extends AbsPanel<?>> extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public int a;

    public abstract void h2(T t2);

    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    public C180T(View view) {
        super(view);
        view.addOnAttachStateChangeListener(this);
    }
}
