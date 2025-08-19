package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;

/* renamed from: X.0DYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345290DYu {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ() {
        try {
            HashMap map = (HashMap) new Gson().fromJson(ECSPService.INSTANCE.getString("law_remote_authorized_map", ""), new TypeToken<HashMap<String, Boolean>>() { // from class: X.01lF
            }.getType());
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.sho29", "glawrem1aut7ma", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new HashMap();
        }
    }

    public static HashMap LIZJ() {
        try {
            HashMap map = (HashMap) new Gson().fromJson(ECSPService.INSTANCE.getString("law_hint_map", ""), new TypeToken<HashMap<String, Boolean>>() { // from class: X.01lG
            }.getType());
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.sho29", "gshoslawhinma", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new HashMap();
        }
    }

    public static String LIZIZ(long j) {
        String strLIZ;
        String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
        SourceType.Companion companion = SourceType.Companion;
        if (!companion.isSelfGood(j) && !companion.isLiveRoom(j)) {
            C345260DYr c345260DYrLIZ = C345270DYs.LIZ(j);
            if (c345260DYrLIZ != null) {
                strLIZ = c345260DYrLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            if (TextUtils.isEmpty(strLIZ)) {
                return "unknown_type";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(currentUserId);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xiaodian");
        sb2.append(currentUserId);
        return StringBuilderCache.release(sb2);
    }
}
