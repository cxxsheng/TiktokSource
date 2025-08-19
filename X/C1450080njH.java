package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0njH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450080njH extends AbstractC304870BqU {
    public final WeakHandler b;
    public final InterfaceC304790BqM c;
    public int d;
    public Room e;
    public Disposable f;

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.e = (Room) this.dataCenter.get("data_room");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            this.f.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1450080njH(InterfaceC304790BqM interfaceC304790BqM, WeakHandler weakHandler) {
        int i;
        this.c = interfaceC304790BqM;
        this.b = weakHandler;
        Fragment fragment = (Fragment) interfaceC304790BqM;
        fragment.getClass();
        if (fragment.getContext().getResources().getConfiguration() != null) {
            Fragment fragment2 = (Fragment) interfaceC304790BqM;
            fragment2.getClass();
            i = fragment2.getContext().getResources().getConfiguration().screenWidthDp;
        } else {
            i = 0;
        }
        this.d = i;
    }
}
