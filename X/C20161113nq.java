package X;

import android.os.Bundle;
import android.ss.com.vboost.EventType;
import android.ss.com.vboost.VboostListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20161113nq implements VboostListener.SystemListener {
    public static final C20161113nq LIZ = new C20161113nq();

    @Override // android.ss.com.vboost.VboostListener.SystemListener
    public final void onSystemEvent(int i, int i2, Bundle bundle) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (i == EventType.EVENT_NET.getIndex() && i2 == 0) {
            if (ProfileManager.VERSION.equals(bundle.getString("sysAccelSupported", "0"))) {
                C20123313hk.LJI("Vivo 支持数据加速");
                if (NetworkUtils.LJFF(AppContextManager.INSTANCE.getApplicationContext()) && ((Boolean) ABConfig.LJIIIZ.getValue()).booleanValue()) {
                    C2059307vI.LIZ = true;
                }
                if (((Boolean) ABConfig.LJIIJ.getValue()).booleanValue()) {
                    try {
                        int i3 = Integer.parseInt(bundle.getString("event_type"));
                        if (i3 > 0) {
                            C20123313hk.LJI("收到切换通知，完成切换清理: event:" + i3);
                            C13U1.LIZ().LJJJJJ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.vvw", "hcal1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            C20123313hk.LJI("vivo加速接收：" + bundle.toString());
        }
    }
}
