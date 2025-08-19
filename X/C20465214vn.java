package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;

/* renamed from: X.14vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465214vn {
    public static final TransmitHandler LIZ;
    public static volatile boolean LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimerTaskHelper_<clinit>_mHandler");
        LIZ = transmitHandler;
        LIZIZ = false;
    }

    public static Set<String> LIZJ() {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        try {
            JSONArray jSONArray = new JSONArray(SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_cross_tokens", ""));
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        copyOnWriteArraySet.add(string);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tim9", "gcro2tok1", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("TimerTaskHelper", th.getMessage());
        }
        return copyOnWriteArraySet;
    }

    public static JSONArray LIZIZ(Set<String> set) {
        JSONArray jSONArray = new JSONArray();
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return jSONArray;
    }

    public static void LIZLLL(Set<String> set) {
        LIZIZ = true;
        if (set == null) {
            set = new HashSet<>();
        }
        SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_cross_tokens", LIZIZ(set).toString());
    }

    public static String LIZ(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            try {
                return (String) set.toArray()[0];
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tim9", "gcro2tokstr2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }
}
