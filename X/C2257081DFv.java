package X;

import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257081DFv {
    public static final ILogger LIZ;

    static {
        MessagePlatform.LJIIJ.getClass();
        LIZ = MessagePlatform.LIZLLL().LJIIIIZZ();
    }

    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZ.log("PlatformMessageTracer", info);
    }
}
