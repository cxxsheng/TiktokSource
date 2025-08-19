package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0imL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class BinderC1259780imL extends AbstractBinderC1259770imK {
    public final /* synthetic */ Function0<Unit> b;

    public BinderC1259780imL(Function0<Unit> function0) {
        this.b = function0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.IPageCallback
    public final void LJJLIIIJJIZ(Intent intent) {
        try {
            Function0<Unit> function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.im.SocialNoticeServiceImpl$jumpInteractiveNoticePage$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
