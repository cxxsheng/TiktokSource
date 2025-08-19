package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeEntranceStyleOptExp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.159n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205160159n {
    public static int LIZ = C10W6.LIZJ().getFansCount();
    public static User LIZIZ = C10W6.LIZJ();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();

    @JvmStatic
    public static final boolean LIZLLL() {
        return !LIZIZ();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        IExternalUtilService utilService;
        IIMService iIMService = IMProxy.get();
        if (iIMService == null || (utilService = iIMService.getUtilService()) == null || !utilService.LJII()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZ() {
        if (LIZIZ.getUid() != null && StringsKt__StringsJVMKt.equals$default(LIZIZ.getUid(), C10W6.LIZJ().getUid(), false, 2, null)) {
            return LIZ;
        }
        User userLIZJ = C10W6.LIZJ();
        LIZIZ = userLIZJ;
        int fansCount = userLIZJ.getFansCount();
        LIZ = fansCount;
        return fansCount;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (((Boolean) NoticeEntranceStyleOptExp.LIZ.getValue()).booleanValue()) {
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ.getUid() == null) {
                return C205159159m.LIZIZ.is2EntranceByUser(false);
            }
            Map<String, Boolean> map = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userLIZJ.getUid());
            sb.append('_');
            sb.append(false);
            String strRelease = StringBuilderCache.release(sb);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object objValueOf = linkedHashMap.get(strRelease);
            if (objValueOf == null) {
                objValueOf = Boolean.valueOf(C205159159m.LIZIZ.is2EntranceByUser(false));
                linkedHashMap.put(strRelease, objValueOf);
            }
            return ((Boolean) objValueOf).booleanValue();
        }
        return C205159159m.LIZIZ.is2EntranceByUser(false);
    }
}
