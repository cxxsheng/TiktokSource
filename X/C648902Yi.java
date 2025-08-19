package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C648902Yi {
    public static String LIZ = "";
    public static final ConcurrentHashMap<String, List<C649402Yn>> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ() {
        if (!AccountProxyService.get().userService().isLogin()) {
            LIZ = "";
            LIZIZ.clear();
            return;
        }
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId != null && !TextUtils.equals(curUserId, LIZ)) {
            LIZ = curUserId;
            LIZIZ.clear();
        }
    }
}
