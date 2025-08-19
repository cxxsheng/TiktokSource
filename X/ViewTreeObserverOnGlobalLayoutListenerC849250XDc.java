package X;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;

/* renamed from: X.0XDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC849250XDc extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final View b;
    public InterfaceC849260XDd c;
    public int d;
    public Boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestory();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onActivityDestory() {
        if (this.e.booleanValue()) {
            this.e = Boolean.FALSE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        if (!this.e.booleanValue()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int keyBoardHeightInPx;
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.b, rect);
        int i = rect.bottom;
        if (i > this.d) {
            this.d = i;
        }
        if (this.d - i > 200) {
            keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
        } else {
            keyBoardHeightInPx = 0;
        }
        InterfaceC849260XDd interfaceC849260XDd = this.c;
        if (interfaceC849260XDd != null) {
            interfaceC849260XDd.onSoftInputHeightChanged(keyBoardHeightInPx);
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC849250XDc(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.e = Boolean.FALSE;
        this.a = fragmentActivity;
        View view = new View(fragmentActivity);
        this.b = view;
        setContentView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        fragmentActivity.getLifecycle().addObserver(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth(1);
        setHeight(-1);
        setSoftInputMode(16);
        setInputMethodMode(1);
    }
}
