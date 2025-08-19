package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1303830jvO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DuetWithMovieComposerHelper a;
    public final /* synthetic */ String b;

    public RunnableC1303830jvO(DuetWithMovieComposerHelper duetWithMovieComposerHelper, String str) {
        this.a = duetWithMovieComposerHelper;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LIZJ() != null) {
            Activity activityLIZJ = this.a.LIZJ();
            Intrinsics.checkNotNull(activityLIZJ);
            String string = activityLIZJ.getString(R.string.__res_0x7f1181fe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            String str = this.b;
            Intrinsics.checkNotNull(str);
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(validTopActivity, str, "click_duet_button", c0vss.LIZ);
        }
    }
}
