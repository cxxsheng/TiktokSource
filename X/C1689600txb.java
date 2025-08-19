package X;

import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689600txb extends DPlayBaseProvider implements InterfaceC1689640txf {
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3650m;
    public Pair<Long, Long> n;
    public volatile Surface o;
    public InterfaceC1685040tqF p;
    public PlayRequest q;
    public final TransmitHandler r;
    public final RunnableC1689610txc s;

    @Override // X.InterfaceC1689640txf
    public final Surface LJLILLLLZI() {
        return this.o;
    }

    @Override // X.InterfaceC1689640txf
    public final boolean LLFZ() {
        return this.f3650m;
    }

    @Override // X.InterfaceC1689640txf
    public final InterfaceC1685040tqF LLI() {
        return this.p;
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJIFFI() {
        this.p = null;
        this.q = null;
        Surface surface = this.o;
        if (surface != null) {
            surface.release();
        }
        this.o = null;
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJLIIJ() {
        LJJIFFI();
        this.k = false;
        this.l = false;
        this.f3650m = false;
        this.n = null;
        this.o = null;
    }

    @Override // X.InterfaceC1689640txf
    public final void LLIILII(boolean z) {
        this.l = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0txc] */
    public C1689600txb(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DPlayTempVarProvider_<init>_mainHandler");
        this.r = transmitHandler;
        this.s = new Runnable() { // from class: X.0txc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f3650m = false;
            }
        };
    }
}
