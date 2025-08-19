package X;

import Y.AObjectS166S0100000_29;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1381960lxP extends MomentSyncPresenter {
    public DuxTextView n;
    public final AObjectS166S0100000_29 o;

    public abstract void Z();

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        C556160Lkp.LIZ.LJIILJJIL(this.o);
    }

    public AbstractC1381960lxP() {
        super(0);
        this.o = new AObjectS166S0100000_29(this, 80);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w0m);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        User author;
        String nickname;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        DuxTextView duxTextView = this.n;
        if (duxTextView != null) {
            Aweme aweme = this.l;
            String str = "";
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                if (!(this instanceof C1382190lxm)) {
                    nickname = UserNameUtils.LIZIZ(author, "");
                } else {
                    nickname = author.getNickname();
                }
                if (nickname != null) {
                    str = nickname;
                }
            }
            duxTextView.setText(str);
        }
        if (!(this instanceof C1382190lxm)) {
            C556160Lkp.LIZ.LJIIIZ(this.o);
        }
        DuxTextView duxTextView2 = this.n;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxTextView2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        DuxTextView duxTextView3 = this.n;
        if (duxTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView3, new ALambdaS913S0100000_29(this, 212));
        }
    }
}
