package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892816iZ {
    public static final long LIZ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        if (interfaceC20910516lQ.getPunishOptimizeOn()) {
            return 60L;
        }
        return 180L;
    }

    public static final boolean LIZJ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        if (interfaceC20910516lQ.getDisplayLastResult() && !interfaceC20910516lQ.getNeedCloseLinkmic()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        if (interfaceC20910516lQ.getPunishOptimizeOn() && interfaceC20910516lQ.getPunishDuration() < 0) {
            return true;
        }
        return false;
    }

    public static final long LIZIZ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        if (!interfaceC20910516lQ.getPunishOptimizeOn()) {
            return interfaceC20910516lQ.getPunishDuration();
        }
        if (interfaceC20910516lQ.getPunishDuration() < 0) {
            return 0L;
        }
        if (interfaceC20910516lQ.getPunishDuration() == 0) {
            return LIZ(interfaceC20910516lQ);
        }
        return interfaceC20910516lQ.getPunishDuration();
    }

    public static final String LJ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleSettings{battleId=");
        sb.append(interfaceC20910516lQ.getBattleId());
        sb.append(", battleType=");
        sb.append(interfaceC20910516lQ.getBattleType());
        sb.append(", mode=");
        sb.append(interfaceC20910516lQ.getMode());
        sb.append(", duration=");
        sb.append(interfaceC20910516lQ.getDuration());
        sb.append(", startTimeMs=");
        sb.append(interfaceC20910516lQ.getStartTimeMs());
        sb.append(", punishDuration=");
        sb.append(interfaceC20910516lQ.getPunishDuration());
        sb.append(", punishStartTimeMs=");
        sb.append(interfaceC20910516lQ.getPunishStartTimeMs());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
