package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1HkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370591HkE {
    public static final ScheduledExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(4);
    public AVMDLDataLoader LIZ;
    public final C2370551HkA LIZIZ = new C2370551HkA();
    public volatile int LIZJ = 0;

    public final void LIZIZ(String str) {
        C2370551HkA c2370551HkA = this.LIZIZ;
        boolean z = true;
        if (!c2370551HkA.LIZ.getAndSet(true)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c2370551HkA.LIZJ = jSONObject.optBoolean("enable_white_list");
                boolean zOptBoolean = jSONObject.optBoolean("enable_block_list");
                c2370551HkA.LIZLLL = zOptBoolean;
                AtomicBoolean atomicBoolean = c2370551HkA.LIZIZ;
                if (!c2370551HkA.LIZJ && !zOptBoolean) {
                    z = false;
                }
                atomicBoolean.set(z);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject2 != null) {
                            C2370561HkB c2370561HkB = new C2370561HkB();
                            c2370561HkB.LIZIZ = jSONObjectOptJSONObject2.optBoolean("enable_source");
                            c2370561HkB.LIZ = jSONObjectOptJSONObject2.optBoolean("enable_scene");
                            c2370561HkB.LIZJ = jSONObjectOptJSONObject2.optInt("base_delay_ms", LivePhotoEditExperiments.DEFAULT);
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("sources");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    String strOptString = jSONArrayOptJSONArray.optString(i);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        ((LinkedList) c2370561HkB.LJ).add(strOptString);
                                    }
                                }
                            }
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("scenes");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        ((LinkedList) c2370561HkB.LIZLLL).add(strOptString2);
                                    }
                                }
                            }
                            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("readtimeout");
                            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                                    int iOptInt = jSONArrayOptJSONArray3.optInt(i3);
                                    if (iOptInt > 0) {
                                        c2370561HkB.LJI.add(Integer.valueOf(iOptInt));
                                    }
                                }
                            }
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("connectTimeOut");
                            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                    int iOptInt2 = jSONArrayOptJSONArray4.optInt(i4);
                                    if (iOptInt2 > 0) {
                                        c2370561HkB.LJFF.add(Integer.valueOf(iOptInt2));
                                    }
                                }
                            }
                            c2370551HkA.LJ.put(next, c2370561HkB);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.ima.LoaderConfig", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final C2370611HkG LIZ(String str, Map map, Map map2, C2370691HkO c2370691HkO) {
        AVMDLDataLoader aVMDLDataLoader = this.LIZ;
        if (aVMDLDataLoader == null) {
            return null;
        }
        AVMDLDataLoader.MDLDownloader downloader = aVMDLDataLoader.getDownloader(10030, null);
        AVMDLDataLoader.MDLDownloader.MDLDownloadTask mDLDownloadTaskCreateTask = downloader.createTask(10030, str, map, map2, "");
        C2370611HkG c2370611HkG = new C2370611HkG();
        c2370611HkG.LIZ = mDLDownloadTaskCreateTask;
        c2370611HkG.LIZLLL = c2370691HkO;
        mDLDownloadTaskCreateTask.asyncStart(new C2370641HkJ(downloader, c2370691HkO, mDLDownloadTaskCreateTask, c2370611HkG));
        return c2370611HkG;
    }
}
