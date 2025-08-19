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
import com.bytedance.android.live.broadcast.widget.util.KeyBoardHeightSp;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC568900MCv extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final View b;
    public InterfaceC568920MCx c;
    public int d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestory();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestory() {
        if (this.e) {
            this.e = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        if (!this.e) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.b, rect);
        int i2 = rect.bottom;
        if (i2 > this.d) {
            this.d = i2;
        }
        if (this.d - i2 > 200) {
            Object value = KeyBoardHeightSp.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            i = ((Keva) value).getInt("height", 800);
        } else {
            i = 0;
        }
        InterfaceC568920MCx interfaceC568920MCx = this.c;
        if (interfaceC568920MCx != null) {
            Intrinsics.checkNotNull(interfaceC568920MCx);
            interfaceC568920MCx.onSoftInputHeightChanged(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnGlobalLayoutListenerC568900MCv(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        View view = new View(activity);
        this.b = view;
        setContentView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        activity.getLifecycle().addObserver(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth(1);
        setHeight(-1);
        setSoftInputMode(16);
        setInputMethodMode(1);
    }
}
