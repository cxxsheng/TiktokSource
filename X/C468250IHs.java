package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468250IHs {
    public static C468250IHs LIZJ;
    public Map<Integer, String> LIZ;
    public final Context LIZIZ;

    public final JSONObject LIZ(Integer num) {
        Map<Integer, String> map = this.LIZ;
        if (map == null || map.size() == 0 || !this.LIZ.containsKey(num)) {
            return null;
        }
        String str = this.LIZ.get(num);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.yz.con1.BuildConfigManager", "getJsonObjectFromApkConfigSafety", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C468250IHs(android.content.Context r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468250IHs.<init>(android.content.Context):void");
    }
}
