package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CSB, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CSB implements C1CSD, View.OnAttachStateChangeListener {
    public final C1CS6 a;
    public final ViewGroup b;
    public final int c;
    public final Rect d;
    public final Rect e;
    public final LinkedHashSet<View> f;
    public int[] g;
    public View[] h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f4638m;
    public final C1CSA n;

    @Override // X.C1CSD
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.C1CSD
    public final void LIZIZ() {
    }

    @Override // X.C1CSD
    public final /* synthetic */ void LIZJ() {
    }

    @Override // X.C1CSD
    public final boolean LJ(View view) {
        return true;
    }

    @Override // X.C1CSD
    public final void LJIIJ() {
    }

    @Override // X.C1CSD
    public final /* synthetic */ Object LJIILIIL() {
        return null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C1CSD
    public final void LJI() {
        if (this.i) {
            return;
        }
        this.l = true;
        this.i = true;
    }

    @Override // X.C1CSD
    public final void LJII() {
        this.l = true;
        if (this.i) {
            LIZLLL();
            LJI();
        }
    }

    @Override // X.C1CSD
    public final void LJIIL() {
        if (this.i) {
            LIZLLL();
            LJI();
        }
    }

    @Override // X.C1CSD
    public final void LIZLLL() {
        if (!this.i) {
            return;
        }
        if (this.j) {
            this.j = false;
            QmiHandler.removeCallbacks2(this.f4638m, this.n);
        }
        this.i = false;
        if (this.k) {
            this.k = false;
            this.b.invalidate();
        }
        this.l = true;
    }

    @Override // X.C1CSD
    public final void LJFF(boolean z) {
        if (!z) {
            LJI();
        }
        LJII();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        QmiHandler.removeCallbacks2(this.f4638m, this.n);
        this.i = false;
        this.k = false;
        this.l = true;
    }

    @Override // X.C1CSD
    public final boolean LJIIJJI(View view) {
        if (this.i && !this.k && !this.j) {
            this.j = true;
            this.f4638m.postDelayed(this.n, this.c);
        }
        if (!this.k || CollectionsKt___CollectionsKt.contains(this.f, view)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1CSA] */
    public C1CSB(C1CS6 viewPagerProxy, ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewPagerProxy, "viewPagerProxy");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = viewPagerProxy;
        this.b = viewGroup;
        this.c = i;
        this.d = new Rect();
        this.e = new Rect();
        this.f = new LinkedHashSet<>();
        this.g = new int[]{2};
        this.h = new View[2];
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewPagerSyncStrategyV2_<init>_handler");
        this.f4638m = transmitHandler;
        this.n = new Runnable() { // from class: X.1CSA
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 220
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CSA.run():void");
            }
        };
        viewGroup.addOnAttachStateChangeListener(this);
    }
}
