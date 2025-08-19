package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.service.AccountService;
import java.util.HashMap;

/* renamed from: X.0co5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030220co5 {
    public static HashMap LIZIZ() {
        try {
            InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC1042510d7uLIZ != null) {
                HashMap map = (HashMap) new Gson().fromJson(interfaceC1042510d7uLIZ.getShouldShowLawHintMap(""), new TypeToken<HashMap<String, Boolean>>() { // from class: X.01mn
                }.getType());
                if (map == null) {
                    return new HashMap();
                }
                return map;
            }
            return new HashMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ver.sho29", "gshoslawhinma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public static String LIZ(long j) {
        String strLIZ;
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        if (C1030140cnx.LIZJ(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xiaodian");
            sb.append(curUserId);
            return StringBuilderCache.release(sb);
        }
        C1042550d7y c1042550d7yLIZ = C1042590d82.LIZ(j);
        if (c1042550d7yLIZ != null) {
            strLIZ = c1042550d7yLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return "unknown_type";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZ);
        sb2.append(curUserId);
        return StringBuilderCache.release(sb2);
    }
}
