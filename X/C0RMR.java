package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RMR, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RMR implements IScanView, ByteXGenericLifecycleObserver {
    public Activity a;
    public InterfaceC694490R5w b;
    public InterfaceC679930Qey c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" dismissLoadingDialog");
        C0RMU.LIZ(StringBuilderCache.release(sb));
        InterfaceC679930Qey interfaceC679930Qey = this.c;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" startScanAnimation");
        C0RMU.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" continueScan");
        C0RMU.LIZ(StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        Activity activity;
        if (this.c == null && (activity = this.a) != null) {
            Intrinsics.checkNotNull(activity);
            this.c = CreativeStyleProgressFactory.LIZ(activity, 1503, new CreativeStyleProgressBuilder());
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" showLoadingDialog");
        C0RMU.LIZ(StringBuilderCache.release(sb));
        InterfaceC679930Qey interfaceC679930Qey = this.c;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" startScan");
        C0RMU.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" stopCamera");
        C0RMU.LIZ(StringBuilderCache.release(sb));
        LLLJL();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" stopScanAnimation");
        C0RMU.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void finish() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" finish");
        C0RMU.LIZ(StringBuilderCache.release(sb));
        LLLJL();
        InterfaceC694490R5w interfaceC694490R5w = this.b;
        if (interfaceC694490R5w != null) {
            interfaceC694490R5w.mo975getActivityDelegate().finish((C0R12) interfaceC694490R5w);
            return;
        }
        Activity activity = this.a;
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
        IScanView.DefaultImpls.setFinishScanFrom(this, scanFrom);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" changeStateAnimation");
        C0RMU.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void Ni(int i) {
        Activity activity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleIScanViewImpl");
        sb.append(" finishAfterJump: ");
        sb.append(i);
        C0RMU.LIZ(StringBuilderCache.release(sb));
        LLLJL();
        InterfaceC694490R5w interfaceC694490R5w = this.b;
        if (interfaceC694490R5w != null) {
            interfaceC694490R5w.mo975getActivityDelegate().finish((C0R12) interfaceC694490R5w);
            return;
        }
        Activity activity2 = this.a;
        if (activity2 == null || activity2.isFinishing() || (activity = this.a) == null) {
            return;
        }
        activity.finish();
    }

    public C0RMR(Activity activity, InterfaceC694490R5w interfaceC694490R5w) {
        this.a = activity;
        this.b = interfaceC694490R5w;
    }
}
