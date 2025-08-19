package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279980jIv implements InterfaceC1689870ty2 {
    public final String LIZ;

    public C1279980jIv(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CrashlyticsWrapper.log(4, this.LIZ, message);
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (th != null) {
            CrashlyticsWrapper.logException(th);
        } else {
            CrashlyticsWrapper.log(6, this.LIZ, message);
        }
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZJ(String msg, Map map, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            if (map == null) {
                EnsureManager.ensureNotReachHere(msg);
                return;
            } else {
                EnsureManager.ensureNotReachHere(msg, (Map<String, String>) map);
                return;
            }
        }
        if (map == null) {
            EnsureManager.ensureNotReachHere(th, msg);
        } else {
            EnsureManager.ensureNotReachHere(th, msg, map);
        }
    }
}
