package X;

import com.ss.android.ugc.aweme.relation.follow.SRFollowType;

/* renamed from: X.0Er1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381640Er1 {
    public static SRFollowType LIZ(int i) {
        for (SRFollowType sRFollowType : SRFollowType.values()) {
            if (sRFollowType.getValue() == i) {
                return sRFollowType;
            }
        }
        return SRFollowType.Unknown;
    }
}
