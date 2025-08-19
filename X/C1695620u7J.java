package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.api.IPaymentMonitor;
import com.ss.android.ugc.aweme.payment.service.PaymentMonitorService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695620u7J implements IPaymentMonitor {
    public static final C1695620u7J LIZIZ = new C1695620u7J();
    public final /* synthetic */ IPaymentMonitor LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZ(Aweme aweme, Object obj, long j) {
        this.LIZ.LIZ(aweme, obj, j);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZIZ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LIZIZ(str, aweme, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZJ(String str, String str2, String str3) {
        this.LIZ.LIZJ(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LIZLLL(Aweme aweme, String str, String str2) {
        this.LIZ.LIZLLL(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJ(Aweme aweme, VideoItemParams videoItemParams) {
        this.LIZ.LJ(aweme, videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJFF(Aweme aweme, C1693640u47 result, Map map) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LJFF(aweme, result, map);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJI(Aweme aweme, Object obj, String source, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJI(aweme, obj, source, map);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJII(String str, String str2, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        this.LIZ.LJII(str, str2, logMap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIIIZZ(Aweme aweme, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIIIIZZ(aweme, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIIZ(Aweme aweme, Object obj, String source, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJIIIZ(aweme, obj, source, map);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIJ(Aweme aweme, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIIJ(aweme, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final boolean LJIIJJI(Aweme aweme, FeedParam feedParam) {
        return this.LIZ.LJIIJJI(aweme, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final boolean LJIIL(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return this.LIZ.LJIIL(aweme, feedParam, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILIIL(Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIILIIL(aweme, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILJJIL(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this.LIZ.LJIILJJIL(aweme, iBaseListFragmentPanel);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILL(Aweme aweme, String str, String str2, Long l, Long l2, String str3) {
        this.LIZ.LJIILL(aweme, str, str2, l, l2, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIILLIIL(String str, String str2, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIILLIIL(str, str2, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIIZILJ(Aweme aweme, String str, String str2, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIIZILJ(aweme, str, str2, extra);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJ(Aweme aweme, boolean z, boolean z2) {
        this.LIZ.LJIJ(aweme, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJI(Aweme aweme, Map<String, String> extraMap) {
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ.LJIJI(aweme, extraMap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJJ(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this.LIZ.LJIJJ(aweme, iBaseListFragmentPanel);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIJJLI(Aweme aweme, Object obj, String source, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJIJJLI(aweme, obj, source, map);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
    public final void LJIL(C1693640u47 result, String source) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJIL(result, source);
    }

    public C1695620u7J() {
        IPaymentMonitor iPaymentMonitorLJJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentMonitor.class, false);
        if (serviceFromMap != null) {
            iPaymentMonitorLJJ = (IPaymentMonitor) serviceFromMap;
        } else {
            iPaymentMonitorLJJ = PaymentMonitorService.LJJ();
        }
        this.LIZ = iPaymentMonitorLJJ == null ? new IPaymentMonitor() { // from class: X.0u4n
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LIZ(Aweme aweme, Object obj, long j) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LIZIZ(String str, Aweme aweme, Map extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LIZJ(String str, String str2, String str3) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LIZLLL(Aweme aweme, String str, String str2) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJ(Aweme aweme, VideoItemParams videoItemParams) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJFF(Aweme aweme, C1693640u47 result, Map map) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJI(Aweme aweme, Object obj, String source, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJII(String str, String str2, Map<String, String> logMap) {
                Intrinsics.checkNotNullParameter(logMap, "logMap");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIIIIZZ(Aweme aweme, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIIIZ(Aweme aweme, Object obj, String source, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIIJ(Aweme aweme, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final boolean LJIIJJI(Aweme aweme, FeedParam feedParam) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final boolean LJIIL(Aweme aweme, FeedParam feedParam, Map extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIILIIL(Aweme aweme, Map extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIILJJIL(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIILL(Aweme aweme, String str, String str2, Long l, Long l2, String str3) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIILLIIL(String str, String str2, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIIZILJ(Aweme aweme, String str, String str2, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIJ(Aweme aweme, boolean z, boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIJI(Aweme aweme, Map<String, String> extraMap) {
                Intrinsics.checkNotNullParameter(extraMap, "extraMap");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIJJ(Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIJJLI(Aweme aweme, Object obj, String source, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentMonitor
            public final void LJIL(C1693640u47 result, String source) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(source, "source");
            }
        } : iPaymentMonitorLJJ;
    }
}
