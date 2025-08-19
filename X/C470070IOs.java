package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470070IOs extends DownloadTask {
    public ArrayList<String> LJIJJLI;
    public String LJIL;

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final boolean LIZ(Error error) {
        return false;
    }

    public static C470070IOs LJIIJ() {
        C470070IOs c470070IOs = new C470070IOs();
        super.LJIIIZ();
        c470070IOs.LJIJJLI = null;
        c470070IOs.LJIL = null;
        c470070IOs.LIZJ = "url_task";
        return c470070IOs;
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final JSONObject LIZJ() {
        HashMap map = new HashMap();
        DownloadTask.LJFF("base_json", map, LIZLLL());
        DownloadTask.LJ("key", this.LJIL, map);
        ArrayList<String> arrayList = this.LJIJJLI;
        if (arrayList != null && !arrayList.isEmpty()) {
            map.put("urls", arrayList);
        }
        return new JSONObject(map);
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final void LJII() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloader] did call resume, key = ");
            sb.append(this.LJIIIIZZ.toString());
            TTVideoEngineLog.d("TTVideoEngine.DownloadURLTask", StringBuilderCache.release(sb));
        }
        if (this.LJIIJJI) {
            TTVideoEngineLog.d("TTVideoEngine.DownloadURLTask", "[downloader] task did canceled");
            return;
        }
        if (this.LJFF == 2) {
            TTVideoEngineLog.d("TTVideoEngine.DownloadURLTask", "[downloader] state is running");
            return;
        }
        super.LJII();
        C470050IOq c470050IOq = this.LJIILL;
        if (c470050IOq != null && !c470050IOq.LIZLLL(this)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[downloader] not should resume task = ");
                sb2.append(toString());
                TTVideoEngineLog.i("TTVideoEngine.DownloadURLTask", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        HashMap<String, List<String>> map = new HashMap<>();
        this.LJIIIZ = map;
        map.put(this.LJIL, this.LJIJJLI);
        LJIIIIZZ(2);
        int i = this.LJIILIIL;
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        String str = this.LJIL;
        String str2 = this.LJIIL;
        ArrayList<String> arrayList = this.LJIJJLI;
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        String strLJJIL = dataLoaderHelper.LJJIL(str, str2, this.LJIJJ, this.LJIJI.getVersion(), i, strArr);
        if (!dataLoaderHelper.LJJLJLI(strLJJIL, C434510Gu6.LIZ(this.LJIJJLI.get(0)))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("resume download fail. url = ");
            sb3.append(strLJJIL);
            sb3.append(" dataload state is ");
            sb3.append(dataLoaderHelper.LJJJJZ());
            LJI(new Error("kTTVideoErrorDomainDownload", -9996, 0, StringBuilderCache.release(sb3)));
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[downloader] resume a task. key = ");
            sb4.append(this.LJIL);
            sb4.append(" downloader url is ");
            sb4.append(strLJJIL);
            TTVideoEngineLog.i("TTVideoEngine.DownloadURLTask", StringBuilderCache.release(sb4));
        }
        C470050IOq c470050IOq2 = this.LJIILL;
        if (c470050IOq2 != null) {
            c470050IOq2.LIZJ(this);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (!obj.getClass().equals(C470070IOs.class)) {
            return false;
        }
        return ((C470070IOs) obj).LJIL.equals(this.LJIL);
    }

    @Override // com.ss.ttvideoengine.download.DownloadTask
    public final void LIZIZ(JSONObject jSONObject) {
        super.LIZIZ(jSONObject.optJSONObject("base_json"));
        this.LJIL = jSONObject.optString("key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList<String> arrayList = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            this.LJIJJLI = arrayList;
            if (!arrayList.isEmpty()) {
                C434510Gu6.LIZ(arrayList.get(0));
            }
        }
    }
}
