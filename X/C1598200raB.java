package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598200raB implements InterfaceC1602180rgb {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1602180rgb
    public final void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveDanmaku", info);
    }
}
