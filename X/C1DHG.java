package X;

import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DHG, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHG {
    public final SdkMessage LIZ;
    public final Object LIZIZ;

    public final String LIZ() {
        String str = this.LIZ.method;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1DHG(SdkMessage sdkMessage, Object decodedPayload) {
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        Intrinsics.checkNotNullParameter(decodedPayload, "decodedPayload");
        this.LIZ = sdkMessage;
        this.LIZIZ = decodedPayload;
    }
}
