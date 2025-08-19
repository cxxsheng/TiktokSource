package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.IMError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835800xlP {
    public static final CheckMsgInfo LIZ(IMError iMError) {
        Intrinsics.checkNotNullParameter(iMError, "<this>");
        return C1389100m8v.LIZ(iMError.getCheckMsg());
    }

    public static final int LIZIZ(IMError iMError) {
        if (iMError == null) {
            return -1;
        }
        if (iMError.LJII == null) {
            iMError.LJII = new HashMap();
        }
        String str = (String) ((HashMap) iMError.LJII).get("custom_code");
        if (str != null) {
            return C522410KUa.LIZIZ(-1, str);
        }
        return 0;
    }

    public static final void LIZLLL(IMError iMError) {
        if (iMError == null) {
            return;
        }
        try {
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, iMError.getCheckMsg());
            if (checkMsgInfo != null) {
                LJ(checkMsgInfo, iMError);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ext2.ime9", "rercod", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("the exception is " + e);
        }
    }

    public static final C1835810xlQ LJI(IMError iMError) {
        Intrinsics.checkNotNullParameter(iMError, "<this>");
        C1835810xlQ c1835810xlQ = new C1835810xlQ();
        c1835810xlQ.LIZLLL = iMError.getCheck();
        c1835810xlQ.LJ = iMError.getCheckMsg();
        c1835810xlQ.LIZ = iMError.getCode();
        c1835810xlQ.LIZIZ = iMError.getStatus();
        c1835810xlQ.LIZJ = iMError.getStatusMsg();
        return c1835810xlQ;
    }

    public static final void LJ(CheckMsgInfo checkMsgInfo, IMError iMError) {
        if (checkMsgInfo == null) {
            LJFF(iMError, -1);
        } else {
            LJFF(iMError, checkMsgInfo.getStatusCode());
        }
    }

    public static final <V> void LIZJ(List<V> list, Function1<? super V, Boolean> filter) {
        Iterator<V> it;
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (list != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                if (filter.invoke(it.next()).booleanValue()) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public static final void LJFF(IMError iMError, Integer num) {
        if (num != null) {
            num.intValue();
            if (iMError != null) {
                if (iMError.LJII == null) {
                    iMError.LJII = new HashMap();
                }
                Map<String, String> map = iMError.LJII;
                if (map != null) {
                    ((HashMap) map).put("custom_code", num.toString());
                }
            }
        }
    }
}
