package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.IMABSessionExpired;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.IMABSessionMaxLoginRecord;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.NotReadMultiDayExpiredHandler;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858300yLh {
    public static Map LIZIZ() {
        return NotReadMultiDayExpiredHandler.LIZIZ.getValue();
    }

    public final synchronized void LIZ() {
        List listLJ = LJ();
        if (listLJ != null) {
            LIZLLL("private", IMABSessionExpired.LIZIZ().LIZJ(), listLJ);
            LIZLLL("fans", IMABSessionExpired.LIZIZ().LIZ(), listLJ);
            LIZLLL("group", IMABSessionExpired.LIZIZ().LIZIZ(), listLJ);
        }
    }

    public static List LJ() {
        List<Long> arrayList;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLJIIJJI = null;
        if (!platformAbility.getAccount().isLogin()) {
            return null;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String curUserId = platformAbility.getAccount().getCurUserId();
        c1754050vdYLJ.getClass();
        if (TextUtils.isEmpty(curUserId)) {
            arrayList = null;
        } else {
            HashMap<String, List<Long>> mapLJJIJL = c1754050vdYLJ.LJJIJL();
            if (mapLJJIJL.get(curUserId) == null) {
                arrayList = new ArrayList<>();
            } else {
                arrayList = mapLJJIJL.get(curUserId);
            }
        }
        if (arrayList == null) {
            return null;
        }
        Long l = (Long) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
        long jLIZLLL = SessionExpiredHelper.LIZLLL();
        if (l == null || l.longValue() != jLIZLLL) {
            if (arrayList.size() > ((Number) IMABSessionMaxLoginRecord.LIZ.getValue()).intValue()) {
                arrayList = arrayList.subList((arrayList.size() - ((Number) r3.getValue()).intValue()) - 1, arrayList.size());
            }
            arrayList.add(Long.valueOf(SessionExpiredHelper.LIZLLL()));
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            String curUserId2 = platformAbility.getAccount().getCurUserId();
            c1754050vdYLJ2.getClass();
            if (!TextUtils.isEmpty(curUserId2)) {
                HashMap<String, List<Long>> mapLJJIJL2 = c1754050vdYLJ2.LJJIJL();
                mapLJJIJL2.put(curUserId2, arrayList);
                try {
                    strLJIIJJI = GsonUtil.LJIIJJI(mapLJJIJL2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "ulogrec", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e("setLoginTime", e.getMessage());
                }
                c1754050vdYLJ2.LIZ.storeString("demote_session_login_time_record", strLJIIJJI);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static void LIZJ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII == null) {
            return;
        }
        SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
        ConversationExtKt.LLLII(conversationLJII, "conversation_visit_time_key", String.valueOf(SessionExpiredHelper.LIZLLL()), true);
    }

    public static void LIZLLL(String str, C1858320yLj c1858320yLj, List list) {
        if (c1858320yLj == null) {
            C1858300yLh c1858300yLh = NotReadMultiDayExpiredHandler.LIZ;
            LIZIZ().remove(str);
        } else {
            int iLIZ = c1858320yLj.LIZ();
            if (iLIZ < list.size()) {
                LIZIZ().put(str, list.get((list.size() - 1) - iLIZ));
            }
        }
    }
}
