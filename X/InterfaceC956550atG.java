package X;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* renamed from: X.0atG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC956550atG {
    void LJFF(long j, IBaseUser iBaseUser);

    String changeMode2String(int i);

    Boolean chatRoomIsOpen();

    C1478530oTA getAudioTalkService();

    String getCurrentFunctionType();

    int getCurrentScene();

    String getFunctionType2();

    String getLinkConnectionType();

    C1458150nwI getLinkUserInfoCenter();

    C1478520oT9 getVideoTalkService();

    boolean isAnonymousUser(String str);

    boolean isInLinkMicGameAnchorLinkMode();

    boolean isMicRoomHost(String str);

    C1478540oTB linkRoomFightService();
}
