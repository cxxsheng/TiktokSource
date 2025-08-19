package X;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559150Lpe extends AbstractC559280Lpr {
    public final View LIZIZ;
    public final IMDetailFeedContextImpl LIZJ;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        Aweme awemeLJIIJJI = this.LIZJ.LJIIJJI();
        if (awemeLJIIJJI != null && C21629519e6.LJJIZ(awemeLJIIJJI)) {
            View view = this.LIZIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 178));
                return;
            }
            return;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C559150Lpe(ImImageView imImageView, IMDetailFeedContextImpl imContext) {
        super(imContext);
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZIZ = imImageView;
        this.LIZJ = imContext;
    }
}
