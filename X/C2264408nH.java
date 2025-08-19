package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2264408nH extends LandscapeSimplePresenter {
    public SmartAvatarImageView f;
    public DuxTextView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2264408nH(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLJZIJLIL(boolean z) {
        if (LLJLIL().y4 != 0 || LLJLLL().Yk1()) {
            return;
        }
        LLJLIL().Ol1(2);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        UrlModel avatarThumb;
        String nickname;
        Intrinsics.checkNotNullParameter(model, "model");
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) getQuery().find(R.id.p7t).view();
        this.f = smartAvatarImageView;
        DuxTextView duxTextView = null;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userImage");
            smartAvatarImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS16S0200000_2(smartAvatarImageView, this, 767));
        DuxTextView duxTextView2 = (DuxTextView) getQuery().find(R.id.p7v).view();
        this.g = duxTextView2;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userName");
            duxTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, this, CameraPositionConfigMaxFrameSize.DEFAULT));
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJJ(model.getAweme()) && LLJLIL().b2) {
                ViewExtensionsKt.LJIIJJI(getView(), true);
            } else {
                ViewExtensionsKt.LJIIJJI(getView(), false);
            }
        } else {
            ViewExtensionsKt.LJIIJJI(getView(), true);
        }
        Aweme aweme2 = LLJLILLLLZIIL().getAweme();
        if (aweme2 != null) {
            User author = aweme2.getAuthor();
            if (author != null) {
                avatarThumb = author.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.LJJIZ = true;
            SmartAvatarImageView smartAvatarImageView2 = this.f;
            if (smartAvatarImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userImage");
                smartAvatarImageView2 = null;
            }
            lightenImageRequestBuilderLoad.into(smartAvatarImageView2);
            lightenImageRequestBuilderLoad.display();
            DuxTextView duxTextView3 = this.g;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userName");
                duxTextView3 = null;
            }
            User author2 = aweme2.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            duxTextView3.setText(nickname);
        }
        View view = getQuery().find(R.id.p7r).view();
        DuxTextView duxTextView4 = this.g;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userName");
        } else {
            duxTextView = duxTextView4;
        }
        C0HHR.LIZ(view, duxTextView.getText().toString());
        C2307808uH.LIZ(getQuery().find(R.id.p7s), C2297808sf.LJIIIIZZ);
    }
}
