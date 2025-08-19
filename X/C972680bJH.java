package X;

import com.ss.ugc.aweme.HangoutCard;

/* renamed from: X.0bJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972680bJH {
    public static String LIZ(HangoutCard hangoutCard) {
        String id = hangoutCard.getId();
        if (id != null && id.length() > 0) {
            return id;
        }
        return String.valueOf(hangoutCard.hashCode());
    }
}
