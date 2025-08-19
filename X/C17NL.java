package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.time.Instant;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NL {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final Lazy LIZJ;
    public final CompositeDisposable LIZLLL;
    public C17NM LJ;

    public final void LIZJ() {
        C17NN c17nn;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        C17NM c17nm = this.LJ;
        if (c17nm != null && (c17nn = c17nm.LIZJ) != null) {
            c17nn.LIZLLL();
        }
        this.LIZLLL.clear();
    }

    public C17NL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new FrameLayout(context);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(275));
        this.LIZLLL = new CompositeDisposable();
    }

    public final void LIZ(C17NM config) {
        double dCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJ == null) {
            this.LJ = config;
            if (config.LJ == 0.0d) {
                if (Build.VERSION.SDK_INT >= 26) {
                    Instant instantNow = Instant.now();
                    dCurrentTimeMillis = (instantNow.getEpochSecond() * 1000.0d) + (((int) (instantNow.getNano() / 1000.0d)) / 1000.0d);
                } else {
                    dCurrentTimeMillis = System.currentTimeMillis();
                }
                config.LJ = dCurrentTimeMillis;
            }
            DisposableKt.bind(((InterfaceC21068717Qc) this.LIZJ.getValue()).z50(this.LIZ, config).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(config, this, 39), 509), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(config, this, 40), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)), this.LIZLLL);
            C1640980shB c1640980shB = new C1640980shB();
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
            c406200FpX.LIZ("url", config.LIZ);
            c406200FpX.LIZ("allowFallback", Boolean.valueOf(config.LIZLLL));
            new C406200FpX(c1640980shB.LIZIZ).LIZ("startTime", Double.valueOf(config.LJ));
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi("ttlive_shareview_card_load", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            return;
        }
        throw new Error("the ShareViewCard has loaded");
    }

    public static void LIZIZ(C17NM c17nm, String str) {
        C1640980shB c1640980shB = new C1640980shB();
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        c406200FpX.LIZ("url", c17nm.LIZ);
        c406200FpX.LIZ(MiPushCommandMessage.KEY_REASON, str);
        new C406200FpX(c1640980shB.LIZIZ).LIZ("startTime", Double.valueOf(c17nm.LJ));
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_shareview_card_fallback_fail", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }
}
