package X;

import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;

/* renamed from: X.0u4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693810u4O {
    public static final boolean LIZ(int i) {
        if (i != OrderType.MULTIPLE_CONTENT.getType() && i != OrderType.ALL_CONTENT.getType() && i != OrderType.OPEN_SERIES_VIP.getType() && i != OrderType.PLAY_AHEAD.getType() && i != OrderType.OPEN_VIP.getType() && i != OrderType.SHARE_TICKET.getType() && i != OrderType.PUBLIC_SHARE_TICKET.getType() && i != OrderType.LONG_VIDEO_VIP.getType()) {
            return false;
        }
        return true;
    }
}
