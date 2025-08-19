package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.log.error.API_REQUEST_CLIENT_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_OTHER_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_SERVER_ERROR;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913500zmj {
    public final InterfaceC1913580zmr LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Throwable LIZLLL;

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZ, API_REQUEST_ERROR.LIZ) && !Intrinsics.areEqual(this.LIZ, API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ) && !Intrinsics.areEqual(this.LIZ, API_REQUEST_CLIENT_ERROR.LIZ) && !Intrinsics.areEqual(this.LIZ, API_REQUEST_SERVER_ERROR.LIZ) && !Intrinsics.areEqual(this.LIZ, API_REQUEST_OTHER_ERROR.LIZ) && !Intrinsics.areEqual(this.LIZ, API_REQUEST_NETWORK_ERROR.LIZ)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getType());
        sb.append(" : msg = ");
        sb.append(this.LIZIZ);
        sb.append(" :params = ");
        sb.append(this.LIZJ);
        sb.append(" :throwable = ");
        sb.append(this.LIZLLL);
        sb.append(" :");
        return StringBuilderCache.release(sb);
    }

    public C1913500zmj(InterfaceC1913580zmr exception, String str, Map<String, String> params, Throwable th) {
        String str2;
        Throwable targetException;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = exception;
        this.LIZIZ = str;
        this.LIZJ = params;
        this.LIZLLL = th;
        params.put("dito_type", exception.getType());
        params.put("dito_msg", str == null ? "" : str);
        params.put("dito_exception_level", exception.LIZIZ().name());
        if (exception.LIZ()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        params.put("dito_exception_type", str2);
        if ((th instanceof InvocationTargetException) && (targetException = ((InvocationTargetException) th).getTargetException()) != null) {
            th = targetException;
        } else if (th == null) {
            return;
        }
        params.put("dito_throwable", th.toString());
    }
}
