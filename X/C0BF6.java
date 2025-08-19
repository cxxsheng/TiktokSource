package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0BF6, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BF6<T> extends RecyclerView.ViewHolder {
    public boolean a;
    public final CompositeDisposable b;

    public abstract void bind(T t2, int i);

    public boolean h2() {
        return this instanceof C1EP1;
    }

    public void onViewAttachedToWindow() {
        this.a = true;
    }

    public void onViewDetachedFromWindow() {
        this.a = false;
    }

    public void unbind() {
        this.b.clear();
    }

    public final void i2(Disposable disposable) {
        this.b.add(disposable);
    }

    public C0BF6(View view) {
        super(view);
        this.b = new CompositeDisposable();
    }
}
