package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gtq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434350Gtq implements InterfaceC434530Gu8 {
    public final ArrayList<HashMap<String, String>> LIZ = new ArrayList<>();
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final String LIZIZ() throws JSONException {
        String string;
        if (this.LIZ.isEmpty()) {
            return "none";
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.LIZ.size(); i++) {
                HashMap<String, String> map = this.LIZ.get(i);
                if (map.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : map.keySet()) {
                        jSONObject.put(str, map.get(str));
                    }
                    jSONArray.put(jSONObject);
                }
            }
            string = jSONArray.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.fun1.SEIReportMgr", "getSeiReportStr", "java/lang/Exception", ProfileManager.VERSION);
            MyLog.e("getSeiReportStr", "parseSEI err");
            string = "none";
        }
        this.LIZ.clear();
        if (TextUtils.isEmpty(string)) {
            return "none";
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.nio.ByteBuffer r18) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434350Gtq.LIZJ(java.nio.ByteBuffer):void");
    }

    public static int LIZ(int i, byte[] bArr) {
        if (bArr.length > i) {
            byte b = bArr[i];
            if (b < 0) {
                return b + 256;
            }
            return b;
        }
        return 0;
    }

    @Override // X.InterfaceC434530Gu8
    public void onEvent(int i, int i2, String str, Object obj) {
        if (i == 111) {
            this.LIZIZ = i2;
            return;
        }
        if (i == 110) {
            this.LJ = i2;
            return;
        }
        if (i == 108) {
            this.LIZJ = i2;
            return;
        }
        if (i == 107) {
            this.LIZLLL = i2;
            return;
        }
        if (i != 109 && i == 105 && obj != null) {
            try {
                if (this.LIZ.size() < 10 && (obj instanceof ByteBuffer)) {
                    LIZJ((ByteBuffer) obj);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.fun1.SEIReportMgr", "dealSEI", "java/lang/Exception", ProfileManager.VERSION);
                MyLog.e("SEIReportMgr", "parseSEI err");
            }
        }
    }
}
