package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683990toY extends AbstractC1685710trK implements InterfaceC2334408yZ {
    public final C2363381HWr d;
    public C2363361HWp e;
    public InterfaceC2363401HWt f;
    public final C2363381HWr g;
    public C2363361HWp h;

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJLJLI() {
        super.LJJLJLI();
        LJJIIZ();
        this.f = null;
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJIIZ() {
        super.LJJIIZ();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJII(this.a, "DGestureAbility", "releaseAbility", BuildConfig.BUILD_TYPE, null, 48);
        ((ArrayList) this.d.a).clear();
        ((ArrayList) this.g.a).clear();
        this.e = null;
        this.h = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1683990toY(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.d = new C2363381HWr();
        this.g = new C2363381HWr();
    }

    @Override // X.InterfaceC2334408yZ
    public final void LJJL(InterfaceC2363391HWs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2363381HWr c2363381HWr = this.g;
        c2363381HWr.getClass();
        if (!((ArrayList) c2363381HWr.a).contains(listener)) {
            ((ArrayList) c2363381HWr.a).add(listener);
        }
    }

    @Override // X.InterfaceC2334408yZ
    public final void LLFF(InterfaceC2363391HWs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJII(dClientConfig, "DGestureAbility", "removeGestureListener", StringBuilderCache.release(sb), null, 48);
        C2363381HWr c2363381HWr = this.d;
        c2363381HWr.getClass();
        ((ArrayList) c2363381HWr.a).remove(listener);
    }

    @Override // X.InterfaceC2334408yZ
    public final void LLILLJJLI(boolean z) {
        C2363361HWp c2363361HWp = this.e;
        if (c2363361HWp != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setIsLongPressEnabled = ");
            sb.append(z);
            StringBuilderCache.release(sb);
            c2363361HWp.LIZJ.setIsLongpressEnabled(z);
        }
        C2363361HWp c2363361HWp2 = this.h;
        if (c2363361HWp2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setIsLongPressEnabled = ");
            sb2.append(z);
            StringBuilderCache.release(sb2);
            c2363361HWp2.LIZJ.setIsLongpressEnabled(z);
        }
    }

    @Override // X.InterfaceC2334408yZ
    public final void LLILZ(C2333708yS interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptor = ");
        sb.append(C878700YSj.LIZIZ(interceptor.getClass()));
        DPlayerLogger.LJII(dClientConfig, "DGestureAbility", "setGestureInterceptor", StringBuilderCache.release(sb), null, 48);
        C2363361HWp c2363361HWp = this.e;
        if (c2363361HWp != null) {
            c2363361HWp.LJ = interceptor;
        } else {
            this.f = interceptor;
        }
    }

    @Override // X.InterfaceC2334408yZ
    public final void LL(InterfaceC2363391HWs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener = ");
        sb.append(C878700YSj.LIZIZ(listener.getClass()));
        DPlayerLogger.LJII(dClientConfig, "DGestureAbility", "addGestureListener", StringBuilderCache.release(sb), null, 48);
        C2363381HWr c2363381HWr = this.d;
        c2363381HWr.getClass();
        if (!((ArrayList) c2363381HWr.a).contains(listener)) {
            ((ArrayList) c2363381HWr.a).add(listener);
        }
    }
}
