package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0NHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595550NHi implements InterfaceC589320MxD {
    public final int a = 3;

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return true;
    }

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return this.a;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        try {
            if (!SnapBoost.hasInited()) {
                SnapBoost.init(AppContextManager.INSTANCE.getApplicationContext(), false);
            }
            Result.m1866constructorimpl(SnapBoost.findClassList("snapboost_tabkit_webview.txt").tryPreloadClasses());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ini.tab30", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }
}
