package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796716Jm {
    public final C20797116Jq LIZ;
    public final InterfaceC20797916Jy LIZIZ;
    public final List<String> LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        if (this.LIZ.isLoading()) {
            return;
        }
        try {
            if (this.LIZLLL > 0 && System.currentTimeMillis() - this.LIZLLL < 500) {
                return;
            }
            synchronized (this.LIZJ) {
                if (((ArrayList) this.LIZJ).size() > 0) {
                    this.LIZLLL = System.currentTimeMillis();
                    List<String> list = this.LIZJ;
                    String str = (String) ((ArrayList) list).remove(((ArrayList) list).size() - 1);
                    ((ArrayList) this.LIZJ).clear();
                    this.LIZIZ.LIZ(str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.ut.aut25", "nexsea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void LIZIZ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        try {
            synchronized (this.LIZJ) {
                ((ArrayList) this.LIZJ).add(keyword);
                LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.ut.aut25", "nexsea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public C20796716Jm(C20797116Jq mPresenter, InterfaceC20797916Jy mCallback) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.LIZ = mPresenter;
        this.LIZIZ = mCallback;
        this.LIZJ = new ArrayList();
    }
}
