package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.push.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194888116l implements InterfaceC1490310omA, InterfaceC20654215lB, ByteXGenericLifecycleObserver {
    public final boolean a;
    public final LifecycleOwner b;
    public boolean c;
    public boolean d;
    public Function0<Unit> e;
    public Function0<Unit> f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        release();
    }

    @Override // X.InterfaceC20654215lB
    public final void release() {
        RelationLog.i("qr_log_shot", BuildConfig.BUILD_TYPE);
        this.d = true;
        this.e = null;
        this.b.getLifecycle().removeObserver(this);
        PoiServiceImpl.LLJJJJLIIL().LJJIJ(this);
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
        this.f = null;
    }

    public C194888116l(LifecycleOwner lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = z;
        this.b = lifecycleOwner;
    }

    public final void LIZJ(Function0<Unit> onScreenShot, Function0<Unit> onRelease) {
        Intrinsics.checkNotNullParameter(onScreenShot, "onScreenShot");
        Intrinsics.checkNotNullParameter(onRelease, "onRelease");
        if (!this.c && C1381380lwT.LIZ()) {
            this.c = true;
            this.b.getLifecycle().addObserver(this);
            RelationLog.i("qr_log_shot", "init QRScreenShotObserver");
            PoiServiceImpl.LLJJJJLIIL().LJJJI(this);
        }
        this.e = onScreenShot;
        this.f = onRelease;
    }

    @Override // X.InterfaceC1490310omA
    public final void LIZIZ(int i, long j, String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
    }

    @Override // X.InterfaceC1490310omA
    public final void LIZ(int i, long j, String absolutePath, String relativePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (this.d) {
            RelationLog.i("qr_log_shot", "onShot, already cancel");
            return;
        }
        if (!this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            RelationLog.i("qr_log_shot", "onShot not resume");
            return;
        }
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShot, ");
        sb.append(absolutePath);
        RelationLog.i("qr_log_shot", StringBuilderCache.release(sb));
        if (this.a) {
            release();
        }
    }
}
