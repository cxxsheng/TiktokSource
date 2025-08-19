package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;

/* renamed from: X.0BY4, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BY4 extends C0BV9<C0BY3> {
    public abstract void Ig(boolean z);

    public abstract void Jg(boolean z);

    public abstract void Kg(List<? extends ILinkPlayerInfoBridge> list);

    public abstract void Lg(List<? extends ILinkPlayerInfoBridge> list);

    public abstract void onFailed(Throwable th);

    @Override // X.C0BV9, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void th(List<? extends ILinkPlayerInfoBridge> list, long j, boolean z, String str, String str2, boolean z2, int i, boolean z3, boolean z4);

    public abstract void uh(C0A92 c0a92);
}
