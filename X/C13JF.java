package X;

import O.O;
import bytedance.io.BdFile;
import bytedance.io.exception.IllegalPathException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;

/* renamed from: X.13JF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JF implements C13C6 {
    public final BdFile LIZ(String str, String str2) {
        try {
            return new BdFile(str, str2);
        } catch (IllegalPathException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.ml_.mln", "nefi", "bytedance/io/exception/IllegalPathException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("newFile 2 error dir:", str, " name:", str2));
            return null;
        }
    }
}
