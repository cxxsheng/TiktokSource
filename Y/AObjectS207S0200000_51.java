package Y;

import X.AnonymousClass0974;
import X.C0FA5;
import X.C0WGB;
import X.C1GNS;
import X.C1GNX;
import X.C1GNZ;
import X.C326830Cko;
import X.C385940Exx;
import X.InterfaceC2360121HKd;
import com.bytedance.kmp.performance.KPerfFrameRateMonitor$start$1;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.PerformanceMetrics;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class AObjectS207S0200000_51 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS207S0200000_51 aObjectS207S0200000_51, Object obj) {
        final ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aObjectS207S0200000_51.l0;
        final InterfaceC2360121HKd interfaceC2360121HKd = (InterfaceC2360121HKd) aObjectS207S0200000_51.l1;
        IExternalService iExternalService = (IExternalService) obj;
        scanQRCodeActivityV2.getClass();
        if (interfaceC2360121HKd == null) {
            iExternalService.asyncServiceWithOutPanel("ScanQRCodeActivityV2#null", new SimpleServiceLoadCallback() { // from class: X.1HL4
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService asyncAVService, long j) {
                    scanQRCodeActivityV2.Z3(null);
                }
            });
            return null;
        }
        iExternalService.asyncService(scanQRCodeActivityV2, "ScanQRCodeActivityV2", new SimpleServiceLoadCallback() { // from class: X.1HL2
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                super.onFailed();
                scanQRCodeActivityV2.finish();
            }

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                super.onOK();
                scanQRCodeActivityV2.finish();
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                scanQRCodeActivityV2.Z3(interfaceC2360121HKd);
            }
        });
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.bytedance.kmp.performance.model.KPerfFrameTraceData] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, X.1GNQ] */
    public static final Object invoke$0(AObjectS207S0200000_51 aObjectS207S0200000_51, Object obj) throws Exception {
        int i;
        int i2;
        C1GNZ c1gnz = (C1GNZ) aObjectS207S0200000_51.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS207S0200000_51.l1;
        C326830Cko it = (C326830Cko) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            if (c1gnz.f == null) {
                c1gnz.d = new PerformanceMetrics(null);
                c1gnz.h = System.nanoTime() / 1000;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                final C1GNX c1gnx = new C1GNX(objectRef2, objectRef);
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = new KPerfFrameTraceData(0);
                objectRef2.element = C1GNS.LIZ(new Function1() { // from class: X.1GNU
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0WGB] */
                    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.kmp.performance.model.KPerfFrameTraceData] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) throws Exception {
                        Ref.ObjectRef objectRef4 = objectRef;
                        Ref.ObjectRef objectRef5 = objectRef3;
                        C1GNX c1gnx2 = c1gnx;
                        C390470FCo frameData = (C390470FCo) obj2;
                        Intrinsics.checkNotNullParameter(frameData, "frameData");
                        AutoCloseable autoCloseable = (AutoCloseable) objectRef4.element;
                        if (autoCloseable != null) {
                            autoCloseable.close();
                        }
                        KPerfFrameTraceData kPerfFrameTraceData = (KPerfFrameTraceData) objectRef5.element;
                        kPerfFrameTraceData.LIZ = frameData.LIZJ;
                        objectRef4.element = C824520WFz.LIZ(kPerfFrameTraceData);
                        c1gnx2.LIZ(new C1GNT(frameData, (KPerfFrameTraceData) objectRef5.element));
                        objectRef5.element = new KPerfFrameTraceData(0);
                        return Unit.INSTANCE;
                    }
                });
                c1gnz.i = c1gnx;
                c1gnz.f = c1gnx.LIZIZ(new KPerfFrameRateMonitor$start$1(c1gnz));
            }
        } else {
            PerformanceMetrics performanceMetrics = c1gnz.d;
            if (performanceMetrics.LJJIIZ > 1 && (i = c1gnz.c) > 0) {
                double d = i / 1000000.0d;
                String str = c1gnz.b;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                performanceMetrics.LJJIII = str;
                PerformanceMetrics performanceMetrics2 = c1gnz.d;
                List<KPerfFrameTraceData> list = performanceMetrics2.LJJIIJ;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it2 = list.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((KPerfFrameTraceData) it2.next()).LJJI > 0 && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                float f = i2;
                PerformanceMetrics performanceMetrics3 = c1gnz.d;
                int i3 = performanceMetrics3.LJJIIZ;
                performanceMetrics2.LJJIL = f / i3;
                performanceMetrics3.LJJIIJZLJL = i3 / d;
                performanceMetrics3.LJJIJIL = (performanceMetrics3.LJJIJL / 1000.0f) / d;
            }
            c1gnz.LIZ(c1gnz.d);
            C1GNX c1gnx2 = c1gnz.i;
            if (c1gnx2 != null) {
                c1gnx2.close();
            }
            C0WGB c0wgb = c1gnz.f;
            if (c0wgb != null) {
                c0wgb.close();
            }
            c1gnz.f = null;
            c1gnz.i = null;
            c1gnz.c = 0;
            c1gnz.e = 0;
            c1gnz.g = 0L;
        }
        boolean z = it.LIZ;
        C385940Exx c385940Exx = C0FA5.LIZ;
        anonymousClass0974.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public AObjectS207S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
