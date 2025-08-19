package X;

import com.bytedance.sdk.xbridge.cn.websocket.utils.SocketManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518470KEw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String containerID, String str, C518460KEv c518460KEv) {
        String str2;
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        SocketManager.LIZIZ.getValue().getClass();
        List listLIZ = SocketManager.LIZ(containerID, str);
        if (listLIZ != null) {
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC518480KEx) it.next()).LIZ();
            }
            if (Unit.INSTANCE != null) {
                if (c518460KEv != null) {
                    c518460KEv.LIZIZ();
                    return;
                }
                return;
            }
        }
        if (str != null) {
            str2 = "The socketTaskID doesn't exist";
        } else {
            str2 = "The containerID doesn't exist";
        }
        if (c518460KEv != null) {
            c518460KEv.LIZ(str2);
        }
    }
}
