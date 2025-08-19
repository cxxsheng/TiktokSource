package X;

import O.O;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import java.util.Map;

/* renamed from: X.0sok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645670sok extends AbstractC1816306xC<SendGiftResultLog> {
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void filter(java.util.Map r13, java.lang.Object r14) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645670sok.filter(java.util.Map, java.lang.Object):void");
    }

    public static void LJFF(long j, String str, Map map) throws NumberFormatException {
        int i;
        if (map.containsKey(str) && map.get(str) != null) {
            try {
                i = Integer.parseInt((String) map.get(str));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.fi.sen13", "uk", "java/lang/NumberFormatException", ProfileManager.VERSION);
                String strC = O.C("parse ", str, " error");
                if (strC == null) {
                    strC = "";
                }
                ALogService.dSafely("SendGiftResultFilter", strC);
            }
        } else {
            i = 0;
        }
        if (i < j) {
            map.put(str, String.valueOf(j));
        }
    }
}
