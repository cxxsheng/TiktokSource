package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.gamecp.business.gamedetail.asyncinflate.GameAsyncInflate;

/* renamed from: X.0WAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC822990WAc extends LifecycleObserver {
    View getView(int i, ViewGroup viewGroup, boolean z);

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void onDestroy();

    GameAsyncInflate.AsyncInflaterImpl.InflateTransactionImpl r11();
}
