package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267060iy5 {
    public static final long LIZ = System.currentTimeMillis();
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        SimRadar.keyScan("SnapShotLogger", msg, new Object[0]);
    }

    @JvmStatic
    public static final void LIZIZ(String stageName) {
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stageName);
        sb.append(" : ");
        sb.append(jCurrentTimeMillis);
        SimRadar.keyScan("SnapShotLogger", StringBuilderCache.release(sb), new Object[0]);
    }
}
