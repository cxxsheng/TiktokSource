package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LrL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560200LrL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(long j) {
        UserCertInfo certInfo;
        Integer numIsBizAccount;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(j);
        c0ff8.LIZ.LJ = "isB";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
        if (iMUserLJJIFFI != null && (certInfo = iMUserLJJIFFI.getCertInfo()) != null && (numIsBizAccount = certInfo.isBizAccount()) != null && numIsBizAccount.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        Long longOrNull;
        if (!PlatformAbility.LIZIZ.getRelation().LJIJI() || str == null) {
            return false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 4 && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2))) != null) {
            long jLongValue = longOrNull.longValue();
            Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(3));
            if (longOrNull2 != null) {
                Pair pair = TuplesKt.to(Long.valueOf(jLongValue), Long.valueOf(longOrNull2.longValue()));
                if (pair != null) {
                    long jLongValue2 = ((Number) pair.getFirst()).longValue();
                    long jLongValue3 = ((Number) pair.getSecond()).longValue();
                    if (!LIZIZ(jLongValue2) && !LIZIZ(jLongValue3)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
