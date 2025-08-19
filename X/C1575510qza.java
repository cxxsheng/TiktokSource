package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;

/* renamed from: X.0qza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575510qza {
    public static final String LIZJ(IRoom iRoom) {
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle chatStyle;
        String content;
        if (iRoom == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) == null || (chatStyle = roomAuthSpecialStyle.getChatStyle()) == null || (content = chatStyle.getContent()) == null) {
            return "";
        }
        return content;
    }

    public static final boolean LIZ(IRoom iRoom) {
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle chatStyle;
        String content;
        boolean z = false;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (chatStyle = roomAuthSpecialStyle.getChatStyle()) != null && (content = chatStyle.getContent()) != null && content.length() > 0) {
            z = true;
        }
        return !z;
    }

    public static final boolean LIZIZ(IRoom iRoom, boolean z) {
        IRoomAuthStatus roomAuthStatus;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
            return roomAuthStatus.isEnableChat();
        }
        return z;
    }
}
