package X;

import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabLogHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KO implements InterfaceC1886907Km {
    public static final C07KO LIZ = new C07KO();

    @Override // X.InterfaceC1886907Km
    public final void LIZ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TabLogHelper.LIZIZ("livesdk_live_tab_duration", logMap);
    }

    @Override // X.InterfaceC1886907Km
    public final void LIZJ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TabLogHelper.LIZIZ("livesdk_live_tab_show", logMap);
    }

    @Override // X.InterfaceC1886907Km
    public final void LIZIZ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("is_replay", "0");
        TabLogHelper.LIZIZ("livesdk_live_tab_entrance_show", logMap);
    }
}
