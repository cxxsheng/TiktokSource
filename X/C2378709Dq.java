package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.09Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2378709Dq {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        if (C1693080u3D.LJIIJJI(aweme)) {
            String str = aweme.libfinsertTaskId;
            if (str != null && str.length() != 0) {
                return "force";
            }
            String str2 = aweme.boostHistoryId;
            if (str2 != null && str2.length() != 0) {
                return "boost";
            }
            return "nature";
        }
        return "";
    }
}
