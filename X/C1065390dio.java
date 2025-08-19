package X;

import Y.AObjectS162S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065390dio extends AbstractC1078480e3v {
    public DuxTextView n;
    public final AObjectS162S0100000_24 o = new AObjectS162S0100000_24(this, 60);

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        C556160Lkp.LIZ.LJIILJJIL(this.o);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w0m);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        User author;
        String strLIZIZ;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        String str = "";
        if (aweme != null && (author = aweme.getAuthor()) != null && (strLIZIZ = UserNameUtils.LIZIZ(author, "")) != null) {
            str = strLIZIZ;
        }
        C556160Lkp.LIZ.LJIIIZ(this.o);
        DuxTextView duxTextView = this.n;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
        DuxTextView duxTextView2 = this.n;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxTextView2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        DuxTextView duxTextView3 = this.n;
        if (duxTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView3, new ALambdaS908S0100000_24(this, 379));
        }
    }
}
