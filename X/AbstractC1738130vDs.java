package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1738130vDs {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public void LIZ() {
        String str;
        String str2;
        Map<String, String> map = this.LIZIZ;
        IPrivateConfig.LIZ.getClass();
        String str3 = "0";
        if (!C1754710vec.LIZ(C1754710vec.LIZIZ)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("big_account", str);
        long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
        this.LIZIZ.put("memory_rate", String.valueOf((r2 - j) / DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ));
        Map<String, String> map2 = this.LIZIZ;
        C20437814rN.LJII();
        if (!WsDependImpl.a.LIZLLL()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map2.put("frontier_status", str2);
        if (this.LIZJ != -1) {
            this.LIZIZ.put("gc_count", String.valueOf(C1262180iqD.LJ() - this.LIZJ));
            this.LIZJ = -1L;
        }
        if (this.LIZLLL != -1) {
            this.LIZIZ.put("block_gc_count", String.valueOf(C1262180iqD.LIZIZ() - this.LIZLLL));
            this.LIZLLL = -1L;
        }
        try {
            this.LIZIZ.put("net_level", String.valueOf(TTNetInit.getEffectiveConnectionType()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.i.fp.Env", "fil1p", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Map<String, String> map3 = this.LIZIZ;
        if (PlatformAbility.LIZIZ.getFont().LJII()) {
            str3 = ProfileManager.VERSION;
        }
        map3.put("big_font_mode", str3);
    }

    public AbstractC1738130vDs(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LIZJ = C1262180iqD.LJ();
        this.LIZLLL = C1262180iqD.LIZIZ();
    }
}
