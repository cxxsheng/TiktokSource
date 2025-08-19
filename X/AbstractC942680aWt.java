package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0aWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC942680aWt {
    public String LIZ = "";
    public final Thread LIZIZ = ThreadMethodProxy.currentThread();

    public String LIZJ() {
        return "";
    }

    public void LIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EventBus.getDefault().post(new HandleSuccessEvent(1, 0, data.LIZJ, 2, null));
    }

    public boolean LIZIZ(ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        C942670aWs.LIZ(O.C("AbstractSchemaAction schemaType:", data.LJFF, "  objectId:", data.LJI));
        this.LIZ = data.LJI;
        try {
            Integer.parseInt(data.LJFF);
            return false;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.sca1.act1.abs74", "doact", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return false;
        }
    }
}
