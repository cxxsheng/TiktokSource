package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;

/* renamed from: X.0QI6, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0QI6 extends LiveWidget {
    public boolean a;
    public InterfaceC639450Ovs b;
    public C0QI7 c;

    public void LLIILII() {
        this.a = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        if (this.a) {
            LLIILII();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        if (!this.a) {
            this.a = true;
        }
        C0QI7 c0qi7 = this.c;
        if (c0qi7 != null) {
            c0qi7.onCreated();
        }
    }

    public C0QI6(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.b = interfaceC639450Ovs;
    }
}
