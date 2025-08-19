package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575420qzR {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final C1575710qzu LIZJ;
    public static final int LIZLLL;
    public static final float LJ;
    public static final int LJFF;

    static {
        Boolean value = C957500aun.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        Boolean value2 = new SettingKey<Boolean>() { // from class: X.082S
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.booleanValue();
        C1575710qzu value3 = new SettingKey<C1575710qzu>() { // from class: X.0qzw
            {
                new C1575710qzu();
                new C1575710qzu();
            }
        }.getValue();
        LIZJ = value3;
        LIZLLL = value3.LIZLLL();
        LJ = C1621630sBy.LJJIJ(C1621630sBy.LJJI());
        LJFF = value3.LIZ();
    }

    public static boolean LIZ(IRoom iRoom, boolean z) {
        IRoomAuthStatus roomAuthStatus;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
            ICommunityRoomAuthStatus iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) roomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class);
            if (iCommunityRoomAuthStatus != null) {
                long myLiveEntrance = iCommunityRoomAuthStatus.getMyLiveEntrance();
                if (myLiveEntrance != 1 && myLiveEntrance != 0) {
                    return false;
                }
            }
            if (LIZ && z) {
                return true;
            }
            return false;
        }
        return false;
    }
}
