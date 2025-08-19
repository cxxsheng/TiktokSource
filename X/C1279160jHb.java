package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.util.ToolUtils;

/* renamed from: X.0jHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1279160jHb {
    public static volatile Boolean LJFF;

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("intervals")
    public long LIZIZ;

    @SerializedName("frequencyThreshold")
    public int LIZJ;

    @SerializedName("sizeThreshold")
    public int LIZLLL;

    @SerializedName("mainProcessOnly")
    public boolean LJ = true;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        long j = this.LIZIZ;
        if (j < 60000) {
            return 60000L;
        }
        return j;
    }

    public final boolean LIZLLL() {
        if (!this.LIZ) {
            return false;
        }
        if (this.LJ) {
            if (LJFF == null) {
                Application application = ApplicationHolder.getApplication();
                if (application == null) {
                    return false;
                }
                try {
                    LJFF = Boolean.valueOf(ToolUtils.isMainProcess(application));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.alo9", "ismaipr", "java/lang/Throwable", ProfileManager.VERSION);
                    LJFF = Boolean.FALSE;
                }
            }
            return LJFF.booleanValue();
        }
        return true;
    }
}
