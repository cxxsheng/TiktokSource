package X;

import com.bytedance.im.core.model.Message;

/* renamed from: X.0uQG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707370uQG {
    public static final String LIZ(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.getMsgType())) != null && numValueOf.intValue() == 108) {
            return "close_friends_moment";
        }
        return "share_video";
    }
}
