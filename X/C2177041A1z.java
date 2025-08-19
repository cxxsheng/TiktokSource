package X;

import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177041A1z {
    public final StructStat LIZ;
    public final String LIZIZ;

    public final JSONObject LIZIZ() throws JSONException {
        boolean z;
        long fileSize;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mode", this.LIZ.st_mode);
            StructStat structStat = this.LIZ;
            if ((structStat.st_mode & 61440) == 16384) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fileSize = IOUtils.getFileSize(new File(this.LIZIZ));
            } else {
                fileSize = structStat.st_size;
            }
            jSONObject.put("size", fileSize);
            jSONObject.put("lastAccessedTime", this.LIZ.st_atime);
            jSONObject.put("lastModifiedTime", this.LIZ.st_mtime);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.fil.sta48", "tj", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "Stats", e.getStackTrace());
            return null;
        }
    }

    public static C2177041A1z LIZ(String str) {
        try {
            return new C2177041A1z(Os.stat(str), str);
        } catch (ErrnoException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.fil.sta48", "gfista10", "android/system/ErrnoException", ProfileManager.VERSION);
            return null;
        }
    }

    public C2177041A1z(StructStat structStat, String str) {
        this.LIZ = structStat;
        this.LIZIZ = str;
    }
}
