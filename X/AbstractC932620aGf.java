package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC932620aGf {
    public final Keva LIZ;
    public String LIZIZ;
    public C932640aGh LIZJ;

    public AbstractC932620aGf(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.LIZ = Keva.getRepo(cacheKey);
    }

    public final C932640aGh LIZ(String uid) {
        String string;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (Intrinsics.areEqual(uid, this.LIZIZ)) {
            return this.LIZJ;
        }
        Keva keva = this.LIZ;
        if (keva != null && (string = keva.getString(uid, null)) != null) {
            try {
                this.LIZIZ = uid;
                C932640aGh c932640aGh = (C932640aGh) GsonHelper.get().fromJson(string, C932640aGh.class);
                this.LIZJ = c932640aGh;
                return c932640aGh;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.ca.abs33", "gfrei", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return null;
    }

    public final void LIZIZ(String uid, C932640aGh info) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            Keva keva = this.LIZ;
            if (keva != null) {
                keva.storeString(uid, GsonHelper.get().toJson(info));
            }
            if (Intrinsics.areEqual(uid, this.LIZIZ) || this.LIZIZ == null) {
                this.LIZIZ = uid;
                this.LIZJ = info;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.ca.abs33", "wrfrei", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }
}
