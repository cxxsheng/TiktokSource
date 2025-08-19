package X;

import Y.AObjectS27S0000000_18;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280490jJk {
    public static String LIZ(String str, Integer num, Integer num2, Integer num3, List list) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(str);
        ArrayList arrayList3 = new ArrayList(1);
        arrayList3.add(num);
        ArrayList arrayList4 = new ArrayList(1);
        arrayList4.add(num2);
        ArrayList arrayList5 = new ArrayList(1);
        arrayList5.add(num3);
        if (list != null) {
            arrayList = new ArrayList();
            arrayList.add(list);
        } else {
            arrayList = null;
        }
        return LIZIZ(true, false, arrayList2, arrayList3, arrayList4, arrayList5, null, arrayList);
    }

    public static String LIZIZ(boolean z, boolean z2, List list, List list2, List list3, List list4, List list5, List list6) {
        Object objLIZ;
        String str;
        int i;
        List list7;
        JSONArray jSONArray = new JSONArray();
        if (!z && ((ArrayList) list).size() != ((ArrayList) list2).size()) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 < arrayList.size()) {
                String str2 = (String) arrayList.get(i2);
                JSONObject jSONObject = new JSONObject();
                if (str2 == null) {
                    objLIZ = "";
                } else {
                    File file = new File(str2);
                    if ((!z && !file.exists()) || z) {
                        objLIZ = "";
                    } else if (Lists.notEmpty(list5)) {
                        objLIZ = ((ArrayList) list5).get(i2);
                    } else {
                        objLIZ = C1280240jJL.LIZ(new File(str2));
                    }
                    if (!z) {
                        try {
                            jSONObject.put("creationDate", simpleDateFormat.format(Long.valueOf(file.lastModified())));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con1.met10", "gmet1d", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                if (objLIZ == null) {
                    objLIZ = "";
                }
                if (z) {
                    try {
                        jSONObject.put("creationDate", simpleDateFormat.format(new Date()));
                        new AObjectS27S0000000_18(10);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.con1.met10", "gmet1d", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                jSONObject.put("location", "");
                if (z) {
                    jSONObject.put("make", "Android");
                } else {
                    jSONObject.put("make", "");
                }
                jSONObject.put("videoIndex", i2 + 1);
                String str3 = Build.VERSION.RELEASE;
                jSONObject.put("userSystem", str3);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("appRecord", str);
                jSONObject.put("MD5", objLIZ);
                jSONObject.put("videoDevice", "");
                jSONObject.put("system", str3);
                jSONObject.put("userDevice", Build.MODEL);
                jSONObject.put("deviceResolution", new JSONArray());
                if (!z) {
                    if (str2 != null) {
                        str2 = new String(str2.getBytes(), "UTF-8");
                    }
                    jSONObject.put("importPath", str2);
                } else {
                    jSONObject.put("importPath", "");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("width", ((ArrayList) list3).get(i2));
                jSONObject2.put("height", ((ArrayList) list4).get(i2));
                jSONObject.put("videoResolution", jSONObject2);
                jSONObject.put("videoDuration", ((ArrayList) list2).get(i2));
                int i3 = 1;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("isRecord", i);
                if (!z2) {
                    i3 = 0;
                }
                jSONObject.put("isCropped", i3);
                if (list6 == null) {
                    list7 = null;
                } else {
                    list7 = (List) list6.get(i2);
                }
                if (list7 != null && !list7.isEmpty()) {
                    jSONObject.put("reaction_info", new JSONArray(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(list7)));
                }
                jSONArray.put(jSONObject);
                i2++;
            } else {
                return jSONArray.toString();
            }
        }
    }
}
