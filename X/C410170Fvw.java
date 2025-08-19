package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410170Fvw {
    public static final HashMap<String, Aweme> LIZ = new HashMap<>();

    @JvmStatic
    public static final void LIZ(Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            HashMap<String, Aweme> map = LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put(aid, aweme);
        }
    }

    public static Aweme LIZJ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        HashMap<String, Aweme> map = LIZ;
        if (map.get(awemeId) != null) {
            return map.get(awemeId);
        }
        return LIZIZ(awemeId);
    }

    @JvmStatic
    public static final Aweme LIZIZ(String str) {
        if (str != null) {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
            if (awemeById != null) {
                return awemeById;
            }
            Aweme awemeLJI = AwemeService.LJIJI().LJI(str);
            if (awemeLJI != null) {
                return awemeLJI;
            }
            return LIZ.get(str);
        }
        return null;
    }
}
