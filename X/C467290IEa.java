package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0IEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467290IEa {
    public static C467290IEa LIZJ;
    public final Gson LIZ;
    public final C1294300jg1 LIZIZ;

    public C467290IEa() {
        try {
            File file = new File(FileHelper.getCacheDir(FileHelper.LJ()), "lrc");
            if (!file.exists()) {
                file.mkdirs();
            }
            this.LIZIZ = C1294300jg1.LJIIL(file, 1, 3145728L);
            this.LIZ = new Gson();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc", "<i", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public final List LIZ(int i, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i == 2) {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            C0IEW c0iew = new C0IEW();
            try {
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        C0IEW.LIZ(line);
                        String strTrim = c0iew.LIZLLL(line).trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            c0iew.LIZIZ(strTrim);
                        }
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc", "palyr", "java/io/IOException", ProfileManager.VERSION);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        CrashlyticsWrapper.logException(e);
                    }
                    if (c0iew.LIZ.size() == 0) {
                        return null;
                    }
                    return c0iew.LIZ;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.mu.lr.lrc", "palyr", "java/io/IOException", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                    CrashlyticsWrapper.logException(e2);
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.mu.lr.lrc", "palyr", "java/io/IOException", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e3);
                        return null;
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.mu.lr.lrc", "palyr", "java/io/IOException", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment3 = CreativeMonitorExperiment.LIZ;
                    CrashlyticsWrapper.logException(e4);
                    throw th;
                }
            }
        }
        if (i == 3) {
            C467310IEc c467310IEc = new C467310IEc(-1.0f, str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C467310IEc(-1.0f, "LUNA_KRC_SPECIAL_TAG"));
            arrayList.add(c467310IEc);
            return arrayList;
        }
        if (i != 11) {
            return (List) GsonProtectorUtils.fromJson(this.LIZ, str, new TypeToken<ArrayList<C467310IEc>>() { // from class: X.0IEZ
            }.getType());
        }
        C467310IEc c467310IEc2 = new C467310IEc(0.0f, str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(c467310IEc2);
        return arrayList2;
    }
}
