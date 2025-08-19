package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2197908cY extends C1348700l5l {
    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        User author;
        final View view;
        Context context = getQContext().context();
        AvatarWithBorderView avatarWithBorderView = (AvatarWithBorderView) getQuery().LJIIJ(R.id.user_avatar).LJJIJIL();
        Aweme aweme = this.h;
        if (aweme != null && aweme.getAuthor() != null) {
            User author2 = this.h.getAuthor();
            Intrinsics.checkNotNull(author2);
            if (author2.getAvatarThumb() != null) {
                Aweme aweme2 = this.h;
                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                    FrescoHelper.LJIIJJI(author.getAvatarThumb(), avatarWithBorderView);
                    View view2 = getView();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(UserNameUtils.LIZIZ(author, ""));
                    sb.append(" 作者来自西瓜视频");
                    view2.setContentDescription(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS18S0200000_4(context, this, 151));
                    if (LeftHandEnlargeAb.LIZIZ("avatar") && LeftHandEnlargeAb.LIZ(this.g)) {
                        Object parent = getView().getParent();
                        if ((parent instanceof View) && (view = (View) parent) != null) {
                            final boolean zLIZIZ = FeedRightMenuEnlargeHelper.LIZIZ();
                            Runnable runnable = new Runnable() { // from class: X.05G6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (zLIZIZ) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2102));
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                                        view.setClickable(false);
                                    }
                                }
                            };
                            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                runnable.run();
                            } else {
                                TimonTransmit.android_view_View_post(view, runnable);
                            }
                        }
                    }
                    C562730LvQ c562730LvQ = C1994307ko.b;
                    Context context2 = getQContext().context();
                    c562730LvQ.getClass();
                    C0YRL.LIZ(this.g.getAweme(), C562730LvQ.LIZ(context2).getSearchKeyword(), this.g.getEventType());
                } else {
                    return;
                }
            }
        }
        avatarWithBorderView.setBorderColor(R.color.ConstTextInverse);
        ViewGroup.LayoutParams layoutParams = avatarWithBorderView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) UIUtils.dip2Px(context, 28.0f);
        layoutParams2.addRule(14);
        avatarWithBorderView.setPadding(0, avatarWithBorderView.getPaddingTop(), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarWithBorderView, layoutParams2);
    }
}
