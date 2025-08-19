package X;

import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1AYX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYX {
    public static boolean LIZ(Integer num) {
        int value = RedPacketType.GROUP_EXCLUSIVE.getValue();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Integer num) {
        int value = RedPacketType.SINGLE_F2F_PITAYA.getValue();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Integer num) {
        int value = RedPacketType.SHARE_C2C_RP.getValue();
        if (num != null && num.intValue() == value) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Integer num) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RedPacketType.GROUP_WISH_MANGO.getValue()), Integer.valueOf(RedPacketType.SINGLE_WISH_MANGO.getValue())}), num);
    }

    public static boolean LJFF(Integer num) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RedPacketType.WISH_GROUP_PITAYA.getValue()), Integer.valueOf(RedPacketType.GROUP_COMMAND_PITAYA.getValue()), Integer.valueOf(RedPacketType.WISH_SINGLE_FIXED_PITAYA.getValue()), Integer.valueOf(RedPacketType.SINGLE_COMMAND_PITAYA.getValue())}), num);
    }

    public static boolean LJI(Integer num) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RedPacketType.VIDEO_FIX.getValue()), Integer.valueOf(RedPacketType.VIDEO_RANDOM.getValue()), Integer.valueOf(RedPacketType.SPECIAL.getValue())}), num);
    }

    public static boolean LJII(Integer num) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RedPacketType.WISH_GROUP_PITAYA.getValue()), Integer.valueOf(RedPacketType.WISH_SINGLE_FIXED_PITAYA.getValue())}), num);
    }

    public static boolean LIZLLL(int i) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RedPacketType.GROUP_RANDOM.getValue()), Integer.valueOf(RedPacketType.VIDEO_RANDOM.getValue()), Integer.valueOf(RedPacketType.WISH_GROUP_PITAYA.getValue()), Integer.valueOf(RedPacketType.GROUP_COMMAND_PITAYA.getValue())}).contains(Integer.valueOf(i));
    }
}
