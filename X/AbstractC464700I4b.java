package X;

import android.content.Context;
import android.net.Network;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.0I4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC464700I4b {
    public abstract void LIZIZ(C0HQW c0hqw, C0I4Z c0i4z);

    public abstract String LIZJ();

    public static void LIZ(C0HQW c0hqw, final String str, final Map map, final NetworkMethodEnum networkMethodEnum, String str2, final String str3, final String str4, final InterfaceC464740I4f interfaceC464740I4f) {
        C0I5G.LIZ().LJII.LJ = str2;
        str2.getClass();
        if (!str2.equals("NETWORK_TYPE_MOBILE")) {
            if (!str2.equals("NETWORK_TYPE_WIFI_AND_MOBILE")) {
                C0HQY.LJFF("[uaid] ", "其他网络状态，开启监听~~~");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("网络状态异常 ");
                sb.append(str2);
                interfaceC464740I4f.LIZ(C0HO1.LIZIZ(new IllegalArgumentException(StringBuilderCache.release(sb))), WorkerStatusEnum.ERROR_MONITOR_NETWORK_STATUS);
                return;
            }
            C0HQY.LIZLLL("[uaid] ", "蜂窝和WIFI同时打开，执行强切~~~");
            Context context = c0hqw.LIZ;
            C464880I4t c464880I4tLIZ = c0hqw.LIZ();
            if (c464880I4tLIZ.LJIIIIZZ <= 0) {
                c464880I4tLIZ.LJIIIIZZ = 30L;
            }
            C0I5S.LIZ(context, new C0I5X() { // from class: X.0I4e
                @Override // X.C0I5X
                public final void onError(Exception exc) {
                    interfaceC464740I4f.LIZ(C0HO1.LIZIZ(exc), null);
                }

                @Override // X.C0I5X
                public final void LIZ(Network network) {
                    try {
                        interfaceC464740I4f.LIZIZ(C0I4S.LIZJ().LIZIZ(network, str3, map, networkMethodEnum, str, str4));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.AbsOperator$1", "ocom10", "java/lang/Exception", ProfileManager.VERSION);
                        interfaceC464740I4f.LIZ(C0HO1.LIZIZ(e), null);
                    }
                }
            });
            return;
        }
        C0HQY.LIZLLL("[uaid] ", "当前为蜂窝网络，直接请求~~~");
        C0HQY.LIZLLL("[uaid] ", "processCellular# start request......");
        try {
            interfaceC464740I4f.LIZIZ(C0I4S.LIZJ().LIZIZ(null, str3, map, networkMethodEnum, str, str4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.AbsOperator", "processCellular", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC464740I4f.LIZ(C0HO1.LIZIZ(e), null);
        }
    }
}
