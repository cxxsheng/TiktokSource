package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ImGroupInviteCardRefreshTimeSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Uos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC787990Uos {
    public static final Map<String, LruCache<String, C788020Uov>> LIZ = new LinkedHashMap();
    public static final Map<String, C787980Uor> LIZIZ = new LinkedHashMap();

    public AbstractC787990Uos() {
        int iIntValue;
        try {
            iIntValue = ((Number) ImGroupInviteCardRefreshTimeSettings.LIZ.getValue()).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.img14", "refti", "java/lang/Exception", ProfileManager.VERSION);
            iIntValue = 5;
        }
        C0USP c0usp = new C0USP(iIntValue * 1000);
        Map<String, LruCache<String, C788020Uov>> map = LIZ;
        if (((LinkedHashMap) map).get(c0usp.LIZ) == null) {
            Map<String, C787980Uor> map2 = LIZIZ;
            String str = c0usp.LIZ;
            TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
            QmiHandler.setName2(transmitHandler, "NetRequestManager_<init>");
            map2.put(str, new C787980Uor(c0usp, transmitHandler, new RunnableC788010Uou(this, c0usp.LIZ)));
            map.put(c0usp.LIZ, new LruCache<>(c0usp.LIZLLL));
        }
    }
}
