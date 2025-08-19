package X;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJX extends ContentObserver implements ByteXGenericLifecycleObserver {
    public AsyncContext _async_context;
    public final FragmentActivity a;
    public boolean b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZ();
    }

    public final void LIZ() {
        if (!this.b) {
            this.b = true;
            this.a.getLifecycle().removeObserver(this);
            ContentResolver contentResolver = this.a.getContentResolver();
            if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                Object[] objArr = {this};
                if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                    extraInfo.setHashTokenValue(319724584);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            contentResolver.unregisterContentObserver(this);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z);
            Window window = this.a.getWindow();
            WindowManager.LayoutParams attributes = this.a.getWindow().getAttributes();
            attributes.screenBrightness = 2.0f;
            window.setAttributes(attributes);
            LIZ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HJX(FragmentActivity activity, TransmitHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = activity;
        activity.getLifecycle().addObserver(this);
    }
}
