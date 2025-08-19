package X;

import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;

/* renamed from: X.0qzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575520qzb {
    public static final boolean LIZIZ(IRoomAuthStatus iRoomAuthStatus) {
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        if (iRoomAuthStatus != null && (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) iRoomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class)) != null && iCommunityRoomAuthStatus.getFixedChat() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(IRoomAuthStatus iRoomAuthStatus) {
        Number numberValueOf;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        if (iRoomAuthStatus != null && (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) iRoomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class)) != null) {
            numberValueOf = Long.valueOf(iCommunityRoomAuthStatus.getEnableAudioComment());
        } else {
            numberValueOf = 2;
        }
        if (numberValueOf.longValue() == 2) {
            return true;
        }
        return false;
    }
}
