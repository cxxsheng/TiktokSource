package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CN {
    public static void LIZ(String key, OrderMessage message) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            HashMap map = (HashMap) GsonUtil.getGson().fromJson(Keva.getRepo("CommercePreferences").getString(key, ""), new TypeToken<HashMap<String, OrderMessage>>() { // from class: X.08CO
            }.getType());
            if (map == null) {
                map = new HashMap();
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            String str = null;
            if (curUserId != null && curUserId.length() > 0) {
                map.put(curUserId, message);
                Keva.getRepo("CommercePreferences").storeString(key, GsonUtil.toJson(map));
                str = curUserId;
            }
            Result.m1866constructorimpl(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord9", "wrme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
