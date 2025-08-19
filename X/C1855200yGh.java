package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855200yGh {
    public static String LIZ(Conversation conversation, String str, Map map, C1855170yGe c1855170yGe) {
        Object objOptString;
        String string = c1855170yGe.LIZ.getString("ui_conf", "");
        Object obj = null;
        if (string == null) {
            objOptString = null;
        } else {
            try {
                objOptString = new JSONObject(string).optString(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.fak1.inc28", "finrea1urfcon", "java/lang/Throwable", ProfileManager.VERSION);
                objOptString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objOptString);
            }
        }
        Result.m1866constructorimpl(objOptString);
        if (Result.m1872isFailureimpl(objOptString)) {
            IMLog2.LIZJ(IMModuleTag.MANGO_INCENTIVE, O.C("findRealUrlFromConfig failed ", string));
        }
        if (!Result.m1872isFailureimpl(objOptString)) {
            obj = objOptString;
        }
        String strLIZJ = (String) obj;
        if (strLIZJ == null) {
            if (conversation.isGroupChat()) {
                strLIZJ = C1854680yFr.LIZJ(4, MapsKt__MapsKt.emptyMap());
            } else {
                strLIZJ = C1854680yFr.LIZJ(1, MapsKt__MapsKt.emptyMap());
            }
        }
        C19888112ku c19888112ku = new C19888112ku(strLIZJ);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c19888112ku.LIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String strLIZIZ = c19888112ku.LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ);
        return strLIZIZ;
    }
}
