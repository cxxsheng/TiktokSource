package X;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.inner.IALogWriter;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.ALogHandlerThreadV2;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1F0E, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0E implements IALogWriter {
    public static final C1F0E LIZ = new C1F0E();

    @Override // com.bytedance.android.btm.api.inner.IALogWriter
    public final void logAsync(String str, boolean z, Function0<? extends Object> function0) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZLLL().LJIILL() == 1) {
            if (btmSetting.LIZIZ().LIZLLL().LIZIZ() != 2) {
                C1F0S.d.getClass();
                C1F0S.LJFF(str, function0);
                return;
            } else {
                if (!C2302891EyK.LIZ()) {
                    return;
                }
                C2303921Ezz.LIZ(new ALambdaS224S1100000_50(str, function0, 0));
                return;
            }
        }
        IALogWriter.DefaultImpls.log$default(this, str, z, function0, null, 8, null);
    }

    @Override // com.bytedance.android.btm.api.inner.IALogWriter
    public final void log(String str, boolean z, Function0<? extends Object> function0, Integer num) {
        ILogDepend logDepend;
        if (z) {
            if (C2302891EyK.LIZ()) {
                try {
                    Object objInvoke = null;
                    if (TypeIntrinsics.isFunctionOfArity(function0, 0) && function0 != null) {
                        objInvoke = function0.invoke();
                    }
                    String strValueOf = String.valueOf(objInvoke);
                    BtmHostDependManager btmHostDependManager = BtmHostDependManager.INSTANCE;
                    IALogDepend aLogDepend = btmHostDependManager.getALogDepend();
                    if (aLogDepend != null) {
                        aLogDepend.d(str, strValueOf);
                    }
                    if (btmHostDependManager.getDebug() && (logDepend = btmHostDependManager.getLogDepend()) != null) {
                        logDepend.d(str, strValueOf);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.ALogWriterImpl", "logSync", "java/lang/Exception", ProfileManager.VERSION);
                    IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogWriterImpl#logSync", null, e, false, 20, null);
                    return;
                }
            }
            return;
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LIZIZ() != 2) {
            C1F0S.d.getClass();
            C1F0S.LJFF(str, function0);
        } else {
            ALogHandlerThreadV2.v.getClass();
            ALogHandlerThreadV2.LJ(str, num, function0);
        }
    }
}
