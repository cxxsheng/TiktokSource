package X;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18431073q implements C07VH, InterfaceC18421073g {
    @Override // X.InterfaceC18421073g
    public final String LIZIZ() {
        return "ttlive_room";
    }

    @Override // X.InterfaceC18421073g
    public final String LIZJ() {
        return "ttlive_msg";
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18421073g
    public final void LIZ(StackTraceElement[] traceElements) {
        Intrinsics.checkNotNullParameter(traceElements, "traceElements");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIILJJIL(traceElements, 6);
    }

    @Override // X.InterfaceC18421073g
    public final void LIZLLL(String tag, Map<String, ?> data) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(data, "data");
        LiveTraceLogger.inst().LJIIJJI(tag, data);
    }

    @Override // X.InterfaceC18421073g
    public final void d(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void e(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZLLL(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void i(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void logV3(String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("feed_enter_room", map);
    }
}
