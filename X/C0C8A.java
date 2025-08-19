package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;

/* renamed from: X.0C8A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8A {
    public static final LinkApplyType LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 8) {
                                if (i != 32) {
                                    if (i != 256) {
                                        if (i != 512) {
                                            if (i != 1024) {
                                                if (i != 2048) {
                                                    if (i != 4096) {
                                                        return LinkApplyType.NORMAL;
                                                    }
                                                    return LinkApplyType.LINK_FROM_LINK_RESULT;
                                                }
                                                return LinkApplyType.REAL_TIME_CHORUS_INVITE;
                                            }
                                            return LinkApplyType.GUEST_LINK_AGAIN;
                                        }
                                        return LinkApplyType.KTV_MULTI_CHORUS;
                                    }
                                    return LinkApplyType.PUBLIC_AREA_COMMENT;
                                }
                                return LinkApplyType.PREPARE_APPLY;
                            }
                            return LinkApplyType.STRONG_REACH;
                        }
                        return LinkApplyType.CITYSONG;
                    }
                    return LinkApplyType.CITY;
                }
                return LinkApplyType.MATCH;
            }
            return LinkApplyType.SONG;
        }
        return LinkApplyType.NORMAL;
    }
}
