package com.bytedance.android.ec.hybrid.card.impl;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridKitLifeCycleImpl extends IHybridKitLifeCycle {
    public final IECLynxCardLifeCycle LIZ;
    public final List<IECLynxCardLifeCycle> LIZIZ;
    public final Long LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    static {
        new Object() { // from class: X.0NBl
        };
    }

    public final void LIZIZ() {
        Long l = this.LIZJ;
        if (l != null) {
            l.longValue();
            QmiHandler.removeCallbacks2((Handler) this.LJ.getValue(), (Runnable) this.LIZLLL.getValue());
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFinish(IKitView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ();
    }

    public HybridKitLifeCycleImpl(IECLynxCardLifeCycle iECLynxCardLifeCycle, Long l) {
        this.LIZ = iECLynxCardLifeCycle;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        if (iECLynxCardLifeCycle != null) {
            arrayList.add(iECLynxCardLifeCycle);
        }
        this.LIZJ = l;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Runnable>() { // from class: com.bytedance.android.ec.hybrid.card.impl.HybridKitLifeCycleImpl$timeoutNotifier$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Runnable invoke() {
                final HybridKitLifeCycleImpl hybridKitLifeCycleImpl = this.this$0;
                return new Runnable() { // from class: X.0NBk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IECLynxCardLifeCycle iECLynxCardLifeCycle2 = hybridKitLifeCycleImpl.LIZ;
                        if (iECLynxCardLifeCycle2 != null) {
                            ECLynxCardErrorType eCLynxCardErrorType = ECLynxCardErrorType.TIMEOUT;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load timeout after ");
                            sb.append(hybridKitLifeCycleImpl.LIZJ);
                            sb.append(" ms");
                            iECLynxCardLifeCycle2.onLoadFailed(eCLynxCardErrorType, -1001, StringBuilderCache.release(sb));
                        }
                    }
                };
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy((HybridKitLifeCycleImpl$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.hybrid.card.impl.HybridKitLifeCycleImpl$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HybridKitLifeCycleImpl$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadStart(IKitView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Long l = this.LIZJ;
        if (l != null) {
            ((Handler) this.LJ.getValue()).postDelayed((Runnable) this.LIZLLL.getValue(), l.longValue());
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadStart();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        LIZIZ();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadFailed(ECLynxCardErrorType.FAILED, -1, "");
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView view, String url, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        LIZIZ();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadFailed(ECLynxCardErrorType.FAILED, -1, str);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView view, String url, HybridKitError hybridKitError) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hybridKitError, "hybridKitError");
        LIZIZ();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((IECLynxCardLifeCycle) it.next()).onLoadFailed(ECLynxCardErrorType.FAILED, hybridKitError.getErrorCode(), hybridKitError.getErrorReason());
        }
    }
}
