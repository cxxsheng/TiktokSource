package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RW {
    public final ReportConstant$BusinessSource LIZ;
    public IBaseUser LIZIZ;
    public IRoom LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public C076L LJI;
    public C1955507eY LJII;
    public ReportObject LJIIIIZZ;
    public Map<String, String> LJIIIZ;

    public C07RW(ReportConstant$BusinessSource businessSource) {
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        this.LIZ = businessSource;
    }

    public final void LIZ(String str) {
        if (str != null) {
            try {
                this.LJIIIIZZ = ReportObject.valueOf(str);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.rep1.rep43", "rob", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                ALogger.e(C07RW.class.getName(), e.getMessage());
            }
        }
    }
}
