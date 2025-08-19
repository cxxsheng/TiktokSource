package X;

import Y.AObjectS338S0200000_33;
import Y.AObjectS499S0100000_19;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1672810tWW implements InterfaceC816400Vtb {
    public static volatile int LJIIIZ;
    public static final boolean LJIIJ;
    public final VideoItemParams LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final AdFeedUIControlVM LJI;
    public Function0<Unit> LJII;
    public Function0<Unit> LJIIIIZZ;

    static {
        BootHomeStyleService.LIZ.getClass();
        LJIIJ = BootHomeStyleService.Companion.LIZ().LIZLLL("interactive");
    }

    public final void LJIIIIZZ() {
        Function0<Unit> function0;
        if (!this.LIZJ && (function0 = this.LJII) != null) {
            LJIIJJI("executeInit");
            function0.invoke();
            this.LJII = null;
        }
    }

    public void LJIIIZ() {
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJII("interactive", "forceExecuteInitAndBind");
    }

    @Override // X.InterfaceC816400Vtb
    public final void LIZIZ() {
        if (LJIIJ(5)) {
            LJIIIZ();
            return;
        }
        LJIIIIZZ();
        if (this.LIZJ) {
            return;
        }
        LJIIIIZZ();
        Function0<Unit> function0 = this.LJIIIIZZ;
        if (function0 == null) {
            return;
        }
        LJIIJJI("executeBind");
        function0.invoke();
        this.LJIIIIZZ = null;
    }

    @Override // X.InterfaceC816400Vtb
    public boolean LJFF() {
        if (this.LJFF && Intrinsics.areEqual(this.LIZIZ.getEventType(), "homepage_hot")) {
            int i = this.LIZLLL;
            if ((i == 1 || i == 2) && !this.LJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean LJIIJ(int i) {
        BootHomeStyleService.LIZ.getClass();
        return BootHomeStyleService.Companion.LIZ().LJFF(i);
    }

    @Override // X.InterfaceC816400Vtb
    public final void LJ(AObjectS499S0100000_19 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LJIIIIZZ();
        if (this.LJIIIIZZ != null) {
            this.LJIIIIZZ = null;
        } else {
            block.invoke();
        }
    }

    public void LJI(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILJJIL(task, "interactive");
    }

    public void LJII(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(task, "interactive");
    }

    @Override // X.InterfaceC816400Vtb
    public final void LIZ(final AObjectS338S0200000_33 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BootHomeStyleService.LIZ.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LJFF(2) || (this.LJIIIIZZ == null && this.LJII == null)) {
            block.invoke();
        } else {
            LJI(new Runnable() { // from class: X.0t3c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJIIJJI("onNotifyRenderFirstFrame");
                    block.invoke();
                }
            });
        }
    }

    public final void LJIIJJI(String str) {
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZIZ.hashCode());
        sb.append("] ");
        sb.append(str);
        feedCommonLogger.i("VideoViewHolderDelayManager", StringBuilderCache.release(sb));
    }

    public final void LJIIL(boolean z) {
        C1673830tYA<C21401418iP> c1673830tYA;
        AdFeedUIControlVM adFeedUIControlVM = this.LJI;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.e) != null) {
            c1673830tYA.postValue(new C21401418iP(z, "boot_module_delay", 4));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCleanModeState ");
            sb.append(z);
            LJIIJJI(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    @Override // X.InterfaceC816400Vtb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(Y.AObjectS331S0200000_19 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r2.LJFF()
            if (r0 != 0) goto L19
            r0 = 5
            boolean r0 = r2.LJIIJ(r0)
            if (r0 == 0) goto L15
            r2.LIZIZ()
        L15:
            r3.invoke()
            return
        L19:
            r1 = 1
            boolean r0 = r2.LJIIJ(r1)
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData$Companion r0 = com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData.Companion
            r0.getClass()
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData.sExecutor
            if (r0 != 0) goto L30
            X.0tWZ r0 = new X.0tWZ
            r0.<init>()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData.sExecutor = r0
        L30:
            java.lang.String r0 = "onInit"
            r2.LJIIJJI(r0)
            int r0 = r2.LIZLLL
            if (r0 != r1) goto L5d
            com.ss.android.ugc.aweme.service.BootHomeStyleService$Companion r0 = com.ss.android.ugc.aweme.service.BootHomeStyleService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.service.BootHomeStyleService r0 = com.ss.android.ugc.aweme.service.BootHomeStyleService.Companion.LIZ()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L5d
            r2.LJIIL(r1)
            kotlin.jvm.internal.ALambdaS558S0200000_33 r1 = new kotlin.jvm.internal.ALambdaS558S0200000_33
            r0 = 14
            r1.<init>(r3, r2, r0)
            r2.LJII = r1
        L54:
            X.0tWa r0 = new X.0tWa
            r0.<init>()
            r2.LJII(r0)
            return
        L5d:
            r2.LJII = r3
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1672810tWW.LIZJ(Y.AObjectS331S0200000_19):void");
    }

    @Override // X.InterfaceC816400Vtb
    public final void LIZLLL(AObjectS499S0100000_19 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.LJIIIIZZ != null) {
            LJIIJJI("onBind, replace bind task");
            this.LJIIIIZZ = null;
            if (LJIIJ(5)) {
                LIZIZ();
            }
            LJIIIIZZ();
            block.invoke();
            return;
        }
        if (!LJFF()) {
            if (LJIIJ(5)) {
                LIZIZ();
            }
            block.invoke();
        } else {
            LJIIJJI("onBind");
            this.LJIIIIZZ = block;
            this.LJ = true;
            LJII(new Runnable() { // from class: X.0tWY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1672810tWW c1672810tWW = this.a;
                    if (!c1672810tWW.LIZJ) {
                        c1672810tWW.LJIIIIZZ();
                        Function0<Unit> function0 = c1672810tWW.LJIIIIZZ;
                        if (function0 != null) {
                            c1672810tWW.LJIIJJI("executeBind");
                            function0.invoke();
                            c1672810tWW.LJIIIIZZ = null;
                        }
                    }
                }
            });
        }
    }

    public C1672810tWW(Fragment lifecycleOwner, C1025120cfr c1025120cfr, VideoItemParams videoItemParams) {
        boolean z;
        AdFeedUIControlVM adFeedUIControlVMLIZ;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZIZ = videoItemParams;
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        this.LIZLLL = -1;
        this.LJFF = true;
        LJIIIZ++;
        this.LIZLLL = LJIIIZ;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0tWX
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    C1672810tWW c1672810tWW = this.a;
                    c1672810tWW.LIZJ = true;
                    c1672810tWW.LJII = null;
                    c1672810tWW.LJIIIIZZ = null;
                }
            }
        });
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LJ()) {
            if (c1025120cfr != null) {
                adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(c1025120cfr);
            } else {
                adFeedUIControlVMLIZ = null;
            }
            this.LJI = adFeedUIControlVMLIZ;
        }
    }
}
