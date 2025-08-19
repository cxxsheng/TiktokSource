package X;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559140Lpd implements InterfaceC559400Lq3 {
    public final View LIZ;
    public final IMDetailFeedContextImpl LIZIZ;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        View view = this.LIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 179));
        }
    }

    public C559140Lpd(View view, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = view;
        this.LIZIZ = imContext;
    }
}
