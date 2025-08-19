package X;

import Y.ACListenerS58S0100000_21;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C865700Xqv extends SearchCardBasePresenter {

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC868510XvS f2467m;
    public final String l = "VisualSearchAvatar";
    public final ACListenerS58S0100000_21 n = new ACListenerS58S0100000_21(this, 46);

    public void c0(SmartImageView avatar) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        SmartImageView smartImageView;
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f2467m = model.C1;
        Aweme aweme = model.f8617m;
        if (aweme != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.a8z)) != null) {
            c0(smartImageView);
            User author = aweme.getAuthor();
            if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                lightenImageRequestBuilderLoad.callerId(this.l);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                if (!DoubleColumnExperienceOptimize.LIZIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, this.n);
                }
            }
        }
    }
}
