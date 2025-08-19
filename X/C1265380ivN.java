package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICommonParams;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265380ivN implements InterfaceC1264110itK {
    public final ICommonParams LIZ;

    public C1265380ivN(ICommonParams iCommonParams) {
        this.LIZ = iCommonParams;
    }

    public final void LIZ(File file) {
        try {
            LIZIZ(file);
            File file2 = new File(file, "bytest.json");
            if (!C467960IGp.LJFF) {
                C467960IGp.LJFF = true;
                try {
                    String str = C467960IGp.LIZJ().LIZIZ;
                    if (str != null) {
                        FileUtils.LJI(file2, str, false);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.dumper.BytestConfig", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.dumper.InnerCrashBodyDumper", "dum", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(File file) {
        try {
            List<String> patchInfo = this.LIZ.getPatchInfo();
            if (patchInfo == null) {
                return;
            }
            C1265780iw1 c1265780iw1 = new C1265780iw1(new File(file, "patch_info.json").getAbsolutePath());
            c1265780iw1.LIZ('[');
            boolean z = false;
            for (String str : patchInfo) {
                if (z) {
                    c1265780iw1.LJIIIIZZ();
                }
                c1265780iw1.LIZLLL(str);
                z = true;
            }
            c1265780iw1.LIZ(']');
            c1265780iw1.LJI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.InnerCrashBodyDumper", "dumpPatchInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final JSONObject LIZJ(CrashType crashType) throws JSONException {
        List<String> patchInfo;
        if (crashType == CrashType.ENSURE) {
            JSONObject jSONObject = new JSONObject();
            try {
                ICommonParams iCommonParams = this.LIZ;
                if (iCommonParams != null && (patchInfo = iCommonParams.getPatchInfo()) != null && !patchInfo.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it = patchInfo.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    jSONObject.put("patch_info", jSONArray);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.InnerCrashBodyDumper", "loadPatchInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            JSONObject jSONObject2 = new JSONObject();
            C467960IGp.LIZIZ(jSONObject2);
            C1265410ivQ.LJIIIZ(jSONObject, "filters", jSONObject2);
            return jSONObject;
        }
        return null;
    }

    public final void LIZLLL(JSONObject jSONObject, JSONObject jSONObject2, File file) {
        JSONObject jSONObject3;
        try {
            String strLJFF = C1265480ivX.LJFF(new File(file, "patch_info.json"));
            if (strLJFF != null) {
                C1265410ivQ.LJIIIZ(jSONObject, "patch_info", new JSONArray(strLJFF));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.dumper.InnerCrashBodyDumper", "loadPatchInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        File file2 = new File(file, "bytest.json");
        try {
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.dumper.BytestConfig", "expandFilters", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (file2.isFile() && file2.exists()) {
            jSONObject3 = new JSONObject(FileUtils.LIZIZ(file2));
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("slardar_filter");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("filters");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
                jSONObject.put("filters", jSONObjectOptJSONObject2);
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                if ("true".equals(jSONObjectOptJSONObject.optString("core_dump_switch"))) {
                    jSONObjectOptJSONObject2.put("coredump_bytest", true);
                }
                C1265410ivQ.LIZLLL(jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
            } else {
                jSONObjectOptJSONObject2.put("coredump_bytest", false);
            }
        } else {
            jSONObject3 = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject3 == null) {
            C467960IGp.LIZLLL(jSONObject3, jSONObject2);
        } else {
            C467960IGp.LIZLLL(jSONObject3, jSONObjectOptJSONObject3);
        }
    }
}
