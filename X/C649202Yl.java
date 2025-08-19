package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.02Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649202Yl {
    public static String LIZ = "";
    public static final HashMap<String, Set<Integer>> LIZIZ = new HashMap<>();
    public static final HashSet<String> LIZJ = new HashSet<>();

    public static void LIZ() {
        String curUserId;
        if (AccountProxyService.get().userService().isLogin() && (curUserId = AccountProxyService.get().userService().getCurUserId()) != null && !TextUtils.equals(curUserId, LIZ)) {
            LIZIZ.clear();
            LIZJ.clear();
            LIZ = curUserId;
        }
    }
}
