package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.host_api.HostProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19596611ez implements InterfaceC19719611yp {
    public final InterfaceC19596711f0 LIZ;
    public final String LIZIZ;

    public C19596611ez(InterfaceC19596711f0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = HostProxy.getHostService().getHostContext().getAppContext().getPackageName();
    }

    @Override // X.InterfaceC19719611yp
    public boolean LIZ(C19596511ey checkInfo, StringBuilder stepStayStack, StringBuilder stepStayTime, int i) {
        Fragment fragment;
        int i2;
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        Intrinsics.checkNotNullParameter(stepStayStack, "stepStayStack");
        Intrinsics.checkNotNullParameter(stepStayTime, "stepStayTime");
        if (Intrinsics.areEqual(checkInfo.LIZ, this.LIZIZ)) {
            String str = checkInfo.LIZIZ;
            if (Intrinsics.areEqual(str, C19595711eq.class.getName())) {
                this.LIZ.LIZ(i, stepStayStack.toString(), stepStayTime.toString());
                return true;
            }
            if (Intrinsics.areEqual(str, C19591511eA.class.getName())) {
                this.LIZ.LIZIZ(i, stepStayStack.toString(), stepStayTime.toString());
                return true;
            }
            if (Intrinsics.areEqual(str, C19591611eB.class.getName())) {
                Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
                if (!(topActivity instanceof CustomInstallActivity)) {
                    if (topActivity instanceof NewCustomInstallActivity) {
                        if (topActivity instanceof NewCustomInstallActivity) {
                            fragment = ((NewCustomInstallActivity) topActivity).e;
                        } else {
                            fragment = null;
                        }
                    } else {
                        i2 = -12;
                        this.LIZ.onError(i, "fail install " + i2, stepStayStack.toString(), stepStayTime.toString());
                        return true;
                    }
                } else {
                    fragment = ((CustomInstallActivity) topActivity).e;
                }
                if (fragment instanceof C19591611eB) {
                    i2 = ((C19591611eB) fragment).f3979m;
                } else {
                    i2 = -11;
                }
                this.LIZ.onError(i, "fail install " + i2, stepStayStack.toString(), stepStayTime.toString());
                return true;
            }
            return false;
        }
        return false;
    }
}
