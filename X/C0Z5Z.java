package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.bandage.ISearchBandageReporter;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z5Z, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z5Z implements C0Z5Y {
    public InterfaceC898110Z5a LIZ;

    @Override // X.C0Z5Y
    public final void LIZJ(Throwable e) throws Throwable {
        Intrinsics.checkNotNullParameter(e, "e");
        throw e;
    }

    @Override // X.C0Z5Y
    public final void LIZ(Throwable e) {
        List<ISearchBandageReporter> listLIZ;
        Map<String, Object> mapLIZJ;
        InterfaceC898110Z5a interfaceC898110Z5a;
        WeakReference<AbstractC897200Z1n<?, ?>> weakReferenceLIZIZ;
        AbstractC897200Z1n<?, ?> abstractC897200Z1n;
        Intrinsics.checkNotNullParameter(e, "e");
        if (C180300fu.LIZ == 1 && (interfaceC898110Z5a = this.LIZ) != null && (weakReferenceLIZIZ = interfaceC898110Z5a.LIZIZ()) != null && (abstractC897200Z1n = weakReferenceLIZIZ.get()) != null) {
            abstractC897200Z1n.LJJLJ();
        }
        Keva keva = C898130Z5c.LIZ;
        long j = keva.getLong("next_upload_time", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nextUploadTime = ");
        sb.append(j);
        sb.append(", currentTime = ");
        sb.append(System.currentTimeMillis());
        C1181120gjT.LIZLLL("MixSearchBandageHandler", StringBuilderCache.release(sb));
        if (j == 0 || System.currentTimeMillis() >= j) {
            keva.storeLong("next_upload_time", System.currentTimeMillis() + 30000);
            InterfaceC898110Z5a interfaceC898110Z5a2 = this.LIZ;
            if (interfaceC898110Z5a2 != null && (listLIZ = interfaceC898110Z5a2.LIZ()) != null) {
                for (ISearchBandageReporter iSearchBandageReporter : listLIZ) {
                    InterfaceC898110Z5a interfaceC898110Z5a3 = this.LIZ;
                    if (interfaceC898110Z5a3 != null) {
                        interfaceC898110Z5a3.getReportKey();
                        InterfaceC898110Z5a interfaceC898110Z5a4 = this.LIZ;
                        if (interfaceC898110Z5a4 != null) {
                            mapLIZJ = interfaceC898110Z5a4.LIZJ();
                        } else {
                            mapLIZJ = null;
                        }
                        iSearchBandageReporter.report("search_exception_bandage_report", mapLIZJ, e);
                    }
                }
            }
        }
    }
}
