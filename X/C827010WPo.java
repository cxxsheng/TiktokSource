package X;

import com.bytedance.android.gamecp.business.GameAnnouncement;

/* renamed from: X.0WPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827010WPo {
    public static GameAnnouncement.GameAnnouncementType LIZ(Integer num) {
        for (GameAnnouncement.GameAnnouncementType gameAnnouncementType : GameAnnouncement.GameAnnouncementType.values()) {
            int type = gameAnnouncementType.getType();
            if (num != null && type == num.intValue()) {
                return gameAnnouncementType;
            }
        }
        return GameAnnouncement.GameAnnouncementType.UNKNOWN;
    }
}
