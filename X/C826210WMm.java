package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826210WMm {
    public static C0WMD LIZ(PTYTaskData pTYTaskData, ArrayList<Float> arrayList) {
        RectF rectF;
        ArrayList arrayList2;
        if (pTYTaskData == null || pTYTaskData.getParams() == null) {
            return null;
        }
        C0WMD c0wmd = new C0WMD();
        JSONObject params = pTYTaskData.getParams();
        c0wmd.LJ = params.optInt("status", -1);
        c0wmd.LJFF = params.optString("debug", "");
        c0wmd.LIZJ = arrayList;
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("face_info");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    if (jSONObject.has("kps")) {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "kps");
                        if (jSONArray != null && jSONArray.length() > 0) {
                            arrayList2 = new ArrayList();
                            PointF pointF = null;
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                double dOptDouble = jSONArray.optDouble(i2);
                                if (i2 % 2 == 0) {
                                    pointF = new PointF();
                                    pointF.x = (float) dOptDouble;
                                } else {
                                    pointF.y = (float) dOptDouble;
                                    arrayList2.add(pointF);
                                }
                            }
                        } else {
                            arrayList2 = null;
                        }
                        ((ArrayList) c0wmd.LIZ).add(arrayList2);
                    } else if (jSONObject.has("box")) {
                        JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "box");
                        if (jSONArray2 != null && jSONArray2.length() == 4) {
                            rectF = null;
                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                double dOptDouble2 = jSONArray2.optDouble(i3);
                                int i4 = i3 % 4;
                                if (i4 == 0) {
                                    rectF = new RectF();
                                    rectF.left = (float) dOptDouble2;
                                } else if (i4 == 1) {
                                    rectF.top = (float) dOptDouble2;
                                } else if (i4 == 2) {
                                    rectF.right = (float) dOptDouble2;
                                } else if (i4 == 3) {
                                    rectF.bottom = (float) dOptDouble2;
                                }
                            }
                        } else {
                            rectF = null;
                        }
                        ((ArrayList) c0wmd.LIZIZ).add(rectF);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.pty.DetectResultParser", "parseDetectResult", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return c0wmd;
    }
}
