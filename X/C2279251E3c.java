package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.1E3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279251E3c extends C1E3V<InterfaceC2279271E3e> {
    public final C1E41 LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279251E3c(C1E41 config) {
        super("KwsEngine");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJII = config;
    }

    @Override // X.C1E3V
    public final void LJI(int i, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJI(i, data);
        if (i == 1100) {
            try {
                JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
                String string = JSONObjectProtectorUtils.getString(jSONObject, "kw");
                long jOptLong = jSONObject.optLong("traceback", 0L);
                InterfaceC2279271E3e interfaceC2279271E3e = (InterfaceC2279271E3e) this.LJFF;
                if (interfaceC2279271E3e != null) {
                    Intrinsics.checkNotNull(string);
                    interfaceC2279271E3e.LIZLLL(jOptLong, string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.eng.kw", "ores", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere("AnchorAsr parse kws result error", null, e);
            }
        }
    }
}
