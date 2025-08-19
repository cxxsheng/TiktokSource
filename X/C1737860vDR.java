package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737860vDR implements InterfaceC1737870vDS {
    public static final /* synthetic */ C1737860vDR LIZJ = new C1737860vDR();
    public static InterfaceC1737870vDS LIZIZ = new InterfaceC1737870vDS() { // from class: X.0vDQ
        @Override // X.InterfaceC1737870vDS
        public final void LIZ(Map<String, String> vmData, Map<String, String> taskData) {
            Intrinsics.checkNotNullParameter(vmData, "vmData");
            Intrinsics.checkNotNullParameter(taskData, "taskData");
        }

        @Override // X.InterfaceC1737870vDS
        public final void log(String tag, String info) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
    };

    @Override // X.InterfaceC1737870vDS
    public final void LIZ(Map<String, String> vmData, Map<String, String> taskData) {
        Intrinsics.checkNotNullParameter(vmData, "vmData");
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        LIZIZ.LIZ(vmData, taskData);
    }

    @Override // X.InterfaceC1737870vDS
    public final void log(String tag, String info) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        LIZIZ.log(tag, info);
    }
}
