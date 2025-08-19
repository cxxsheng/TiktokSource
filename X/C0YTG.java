package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YTG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTG extends ListenAwemeBasePresenter {
    public DuxTextView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YTG(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        DuxTextView duxTextView;
        Aweme aweme;
        User author;
        String nickname;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS58S0100000_21(this, 123));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n3z);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) {
            duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            duxTextView = null;
        }
        this.i = duxTextView;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getContext(this), R.color.ConstTextInverse));
        }
        if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null && (author = aweme.getAuthor()) != null && (nickname = author.getNickname()) != null) {
            DuxTextView duxTextView2 = this.i;
            if (duxTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(nickname);
                duxTextView2.setText(StringBuilderCache.release(sb));
            }
            DuxTextView duxTextView3 = this.i;
            if (duxTextView3 != null) {
                duxTextView3.setContentDescription(getQContext().context().getString(R.string.__res_0x7f115118, nickname));
            }
        }
    }
}
