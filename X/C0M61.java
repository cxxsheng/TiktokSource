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
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M61, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M61 extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final View a;
    public int b;
    public final int c;
    public final Rect d;
    public boolean e;
    public int f;
    public InterfaceC556020Lkb g;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a, this.d);
        if (this.a.getMeasuredHeight() != this.d.height()) {
            return;
        }
        int i = this.d.bottom;
        if (i > this.b) {
            this.b = i;
        }
        int i2 = this.b - i;
        if (i2 >= this.c) {
            if (!this.e || i2 != this.f) {
                this.e = true;
                this.f = i2;
                InterfaceC556020Lkb interfaceC556020Lkb = this.g;
                if (interfaceC556020Lkb != null) {
                    interfaceC556020Lkb.LIZ(i2, true);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        InterfaceC556020Lkb interfaceC556020Lkb2 = this.g;
        if (interfaceC556020Lkb2 == null) {
            return;
        }
        interfaceC556020Lkb2.LIZ(0, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M61(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        View view = new View(activity);
        this.a = view;
        this.d = new Rect();
        setContentView(view);
        this.c = (int) UIUtils.dip2Px(activity, 100.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth(0);
        setHeight(-1);
        setSoftInputMode(16);
        setInputMethodMode(1);
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0M62
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        });
    }
}
