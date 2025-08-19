package X;

import android.content.Context;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import java.util.Map;

/* renamed from: X.10To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19294110To {
    public Context LIZ;

    public static String LIZ(IdentityTagInfo identityTagInfo) {
        boolean z;
        Map mapLIZ;
        String str;
        String mobParams = identityTagInfo.getMobParams();
        if (mobParams != null && mobParams.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (mapLIZ = C552101ym.LIZ(identityTagInfo.getMobParams())) == null || (str = (String) mapLIZ.get("track_type")) == null) {
            return "";
        }
        return str;
    }
}
