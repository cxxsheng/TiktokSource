package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863260Xmz extends SearchCardBasePresenter {
    public final C863560XnT l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC868510XvS f2454m;
    public final ACListenerS58S0100000_21 n = new ACListenerS58S0100000_21(this, 45);

    public C863260Xmz(C863560XnT c863560XnT) {
        this.l = c863560XnT;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        boolean z;
        String nickname;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f2454m = model.C1;
        Aweme aweme = model.f8617m;
        if (aweme != null) {
            TextView textView = (TextView) getQuery().find(R.id._w_res_0x7f0a0691).viewNullable();
            if (textView != null) {
                User author = aweme.getAuthor();
                if (author == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                textView.setText(nickname);
                if (!DoubleColumnExperienceOptimize.LIZIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.n);
                }
            }
            TextView textView2 = (TextView) getQuery().find(R.id._12h_res_0x7f0ab63c).viewNullable();
            C863560XnT c863560XnT = this.l;
            if (c863560XnT != null && c863560XnT.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strLIZ = C866400Xs3.LIZ(aweme.getCreateTime() * 1000, context);
                if (strLIZ.length() > 0) {
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        textView2.setText(strLIZ);
                        return;
                    }
                    return;
                }
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(8);
                return;
            }
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        }
    }
}
