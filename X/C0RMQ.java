package X;

import androidx.fragment.app.FragmentActivity;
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

/* renamed from: X.0RMQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RMQ implements IScanView, ByteXGenericLifecycleObserver {
    public FragmentActivity a;
    public final InterfaceC698560RLn b;
    public LifecycleOwner c;
    public InterfaceC694490R5w d;
    public InterfaceC679930Qey e;
    public boolean f;
    public ScanFrom g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void TK() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" startScanAnimation");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void YU() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" continueScan");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void startScan() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" startScan");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void stopCamera() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" stopCamera");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        LLLJL();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void vq() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" stopScanAnimation");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void LLLJL() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" dismissLoadingDialog");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        InterfaceC679930Qey interfaceC679930Qey = this.e;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void finish() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" finish");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        LLLJL();
        InterfaceC694490R5w interfaceC694490R5w = this.d;
        if (interfaceC694490R5w != null) {
            interfaceC694490R5w.mo975getActivityDelegate().finish((C0R12) interfaceC694490R5w);
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        fragmentActivity.finish();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        FragmentActivity fragmentActivity;
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" onCreate");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        if (this.e == null && (fragmentActivity = this.a) != null) {
            Intrinsics.checkNotNull(fragmentActivity);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZLLL = true;
            this.e = CreativeStyleProgressFactory.LIZ(fragmentActivity, 1503, creativeStyleProgressBuilder);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" onDestroy");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner != null || (lifecycleOwner = this.a) != null) && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.a = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void showLoadingDialog() {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" showLoadingDialog");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
        InterfaceC679930Qey interfaceC679930Qey = this.e;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void O4(ScanFrom scanFrom) {
        this.g = scanFrom;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    public final void mq(boolean z) {
        InterfaceC698560RLn interfaceC698560RLn = this.b;
        if (interfaceC698560RLn != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimpleIScanViewImpl");
            sb.append(" changeStateAnimation");
            interfaceC698560RLn.d(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IScanView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ni(int r4) {
        /*
            r3 = this;
            X.0RLn r2 = r3.b
            if (r2 == 0) goto L1c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SimpleIScanViewImpl"
            r1.append(r0)
            java.lang.String r0 = " finishAfterJump: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r0)
        L1c:
            r3.LLLJL()
            X.0R5w r1 = r3.d
            r2 = 1
            if (r1 == 0) goto L50
            X.1DtD r0 = r1.mo975getActivityDelegate()
            X.0R12 r1 = (X.C0R12) r1
            r0.finish(r1)
        L2d:
            boolean r0 = r3.f
            if (r0 != 0) goto L49
            r3.f = r2
            com.ss.android.ugc.aweme.qrcode.handler.ScanFrom r0 = r3.g
            if (r0 == 0) goto L4d
            int[] r1 = X.C0RMP.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L4a
            r0 = 2
            if (r1 != r0) goto L4d
            java.lang.String r0 = "qrcode_camera"
        L46:
            com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper.LJIIL(r0, r2)
        L49:
            return
        L4a:
            java.lang.String r0 = "qrcode_album"
            goto L46
        L4d:
            java.lang.String r0 = "others"
            goto L46
        L50:
            androidx.fragment.app.FragmentActivity r0 = r3.a
            if (r0 == 0) goto L2d
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L2d
            androidx.fragment.app.FragmentActivity r0 = r3.a
            if (r0 == 0) goto L2d
            r0.finish()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RMQ.Ni(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RMQ(FragmentActivity fragmentActivity, InterfaceC698560RLn interfaceC698560RLn, LifecycleOwner lifecycleOwner, InterfaceC694490R5w interfaceC694490R5w) {
        this.a = fragmentActivity;
        this.b = interfaceC698560RLn;
        this.c = lifecycleOwner;
        this.d = interfaceC694490R5w;
        if (lifecycleOwner == 0) {
            if (fragmentActivity == null) {
                return;
            }
        } else {
            fragmentActivity = lifecycleOwner;
        }
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }
}
