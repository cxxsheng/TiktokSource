package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DZ9, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DZ9<R extends IReceiver, ITEM> extends JediViewHolder implements ViewModelFactoryOwner<C0BMU> {
    public final C0BMU a;

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final /* bridge */ /* synthetic */ ViewModelProvider.Factory getViewModelFactory() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DZ9(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = new C0BMU();
    }
}
