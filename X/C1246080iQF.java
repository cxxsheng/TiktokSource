package X;

import android.os.Parcel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0iQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246080iQF implements InterfaceC1248090iTU {
    public static final C1246080iQF LIZJ = new C1246080iQF();
    public static final C1246060iQD LIZ = C1246060iQD.LIZJ;
    public static final ConcurrentHashMap<String, C02VW> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1248090iTU
    public final Parcel LIZIZ(int i, Parcel parcel, String str) {
        Method methodLIZ;
        C02VW c02vw = LIZIZ.get(str);
        if (c02vw != null && (methodLIZ = c02vw.LIZ(i)) != null) {
            try {
                LIZ.getClass();
                C1246060iQD.LIZIZ(str, methodLIZ, parcel);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim13.cal1.tim14", "gned", "java/lang/Throwable", ProfileManager.VERSION);
                TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getNewData";
                }
                tMDataCollector.reportException("TimonTransactionCallback", th, message, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pipeline_mame", "BinderReplacePipeline")), false);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1248090iTU
    public final boolean LIZ(String str, int i, Parcel parcel, Parcel parcel2) {
        Method methodLIZ;
        C02VW c02vw = LIZIZ.get(str);
        if (c02vw != null && (methodLIZ = c02vw.LIZ(i)) != null) {
            try {
                LIZ.getClass();
                C1246060iQD.LIZJ(str, methodLIZ, parcel);
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim13.cal1.tim14", "betra28", "java/lang/Throwable", ProfileManager.VERSION);
                TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "beforeTransact";
                }
                tMDataCollector.reportException("TimonTransactionCallback", th, message, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pipeline_mame", "BinderInterceptPipeline")), false);
                return false;
            }
        }
        return false;
    }
}
