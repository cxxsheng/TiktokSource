package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20108113fI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String subtag, Function0 msgSupplier) {
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        Intrinsics.checkNotNullParameter(msgSupplier, "msgSupplier");
        if (!PlayerLog.LIZ && !PlayerSettingCenter.isEnableKtnLogStringAppendOpt().booleanValue()) {
            msgSupplier.invoke();
        }
    }

    public static void LIZIZ(String subtag, String msg) {
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(subtag);
        sb.append("] ");
        sb.append(msg);
        SimRadar.keyScan("PSMV3", StringBuilderCache.release(sb), new Object[0]);
    }
}
