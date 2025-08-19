package X;

import android.view.View;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.lynx.hybrid.base.IKitView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0qez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562740qez {
    public static final CopyOnWriteArraySet<InterfaceC1563390qg2> LIZ = new CopyOnWriteArraySet<>();

    public static void LIZIZ(String str, CustomInfo customInfo) {
        IKitView iKitViewLIZIZ;
        InterfaceC1563390qg2 interfaceC1563390qg2 = null;
        if (str != null) {
            iKitViewLIZIZ = C1562700qev.LIZIZ(str);
        } else {
            iKitViewLIZIZ = null;
        }
        Iterator<InterfaceC1563390qg2> it = LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1563390qg2 next = it.next();
            if (next.LIZIZ(iKitViewLIZIZ)) {
                interfaceC1563390qg2 = next;
                break;
            }
        }
        InterfaceC1563390qg2 interfaceC1563390qg22 = interfaceC1563390qg2;
        if (interfaceC1563390qg22 != null) {
            interfaceC1563390qg22.LIZ(iKitViewLIZIZ, customInfo);
        } else {
            HybridMultiMonitor.getInstance().customReport(customInfo);
        }
    }

    public static void LIZ(String str, String str2, long j) {
        ContainerStandardApi.INSTANCE.collectLong(str, str2, j);
    }

    public static void LIZJ(View view, String str, ContainerError containerError) {
        ContainerStandardApi.INSTANCE.reportContainerError(view, str, containerError);
    }
}
