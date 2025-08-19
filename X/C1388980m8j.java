package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.FlashbackSubtype;

/* renamed from: X.0m8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388980m8j {
    public static FlashbackSubtype LIZ(Integer num) {
        for (FlashbackSubtype flashbackSubtype : FlashbackSubtype.values()) {
            int subtype = flashbackSubtype.getSubtype();
            if (num != null && subtype == num.intValue()) {
                return flashbackSubtype;
            }
        }
        return null;
    }
}
