package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618190s6Q {
    public static final boolean LIZIZ(IMessage isWRDS) {
        Intrinsics.checkNotNullParameter(isWRDS, "$this$isWRDS");
        if ((isWRDS instanceof IWRDSSupportMessage) && ((IWRDSSupportMessage) isWRDS).isWRDSMessage()) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(ILogger trace, String msg) {
        Intrinsics.checkNotNullParameter(trace, "$this$trace");
        Intrinsics.checkNotNullParameter(msg, "msg");
        trace.log("MessageManagerV2", msg);
    }

    public static final void LIZ(ILogger debug, String msg) {
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (debug.supportDebugInfo()) {
            debug.log("MessageManagerV2", msg);
        }
    }
}
