package X;

import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749810TMq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(int i, String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        if (!ArraysKt___ArraysKt.contains(RedPacketSettings.LIZ().getBannedActivityTypes(), i) && !ArraysKt___ArraysKt.contains(RedPacketSettings.LIZ().getBannedShootWays(), shootWay)) {
            return false;
        }
        return true;
    }
}
