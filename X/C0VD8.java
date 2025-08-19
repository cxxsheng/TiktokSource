package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VD8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VD8 implements ViewTreeObserver.OnGlobalLayoutListener, ByteXGenericLifecycleObserver {
    public final View a;
    public final Fragment b;
    public int c;
    public final Rect d;
    public boolean e;
    public boolean f;
    public int g;
    public C0VDD h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            startListen();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            stopListen();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void startListen() {
        ViewTreeObserver viewTreeObserver;
        View view = this.a;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void stopListen() {
        ViewTreeObserver viewTreeObserver;
        View view = this.a;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        boolean z = false;
        if (this.f) {
            this.f = false;
            return;
        }
        this.d.setEmpty();
        FragmentActivity activity = this.b.getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this.d);
        }
        int i = this.c;
        int i2 = i - this.d.bottom;
        if (i2 != this.g) {
            this.g = i2;
            C0VDD c0vdd = this.h;
            if (c0vdd != null) {
                c0vdd.onKeyboardHeightChanged(i2, i - i2);
            }
        }
        if (this.d.bottom < this.c) {
            z = true;
        }
        if (z != this.e) {
            this.e = z;
            if (z) {
                C0VDD c0vdd2 = this.h;
                if (c0vdd2 != null) {
                    c0vdd2.HF();
                    return;
                }
                return;
            }
            C0VDD c0vdd3 = this.h;
            if (c0vdd3 == null) {
                return;
            }
            c0vdd3.Rz();
        }
    }

    public C0VD8(Fragment fragment, View view) {
        int i;
        Resources resources;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = view;
        this.b = fragment;
        this.d = new Rect();
        this.f = true;
        fragment.getLifecycle().addObserver(this);
        Context context = fragment.getContext();
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            i = displayMetrics.heightPixels;
        } else {
            i = 0;
        }
        this.c = i;
    }
}
