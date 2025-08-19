package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.16Ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20778316Ck {
    public List<BaseFlowFeed> LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ = 1;
    public final String LJFF;
    public Exception LJI;
    public String LJII;

    public C20778316Ck() {
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C20778316Ck clone() {
        try {
            C20778316Ck c20778316Ck = (C20778316Ck) super.clone();
            c20778316Ck.LIZLLL = this.LIZLLL;
            c20778316Ck.LIZIZ = this.LIZIZ;
            c20778316Ck.LIZJ = this.LIZJ;
            c20778316Ck.LIZ = (ArrayList) ((ArrayList) this.LIZ).clone();
            return c20778316Ck;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.mo.bas107", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C20778316Ck(String str) {
        this.LJFF = str;
    }
}
