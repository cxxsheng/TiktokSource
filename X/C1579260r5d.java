package X;

import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579260r5d {
    public static final <T extends C1580640r7r> T LIZ(WRDSManager wRDSManager, Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(wRDSManager, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        T tInvoke = factory.invoke();
        tInvoke.Yk1(wRDSManager);
        return tInvoke;
    }
}
