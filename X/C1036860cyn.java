package X;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.experiment.CommentFeedBottomInputLiveFixSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.IDisableCommentStrategy;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedBottomInputUIModule;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036860cyn extends AbstractC1035410cwS {
    public C0LML f;
    public int g;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedBottomInputUIModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1036860cyn(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035870cxC
    public final void d0(int i) {
        C0LML c0lml = this.f;
        if (c0lml != null) {
            c0lml.i3();
        }
        C0LML c0lml2 = this.f;
        if (c0lml2 != null) {
            c0lml2.onPageSelected(i);
        }
        C0LML c0lml3 = this.f;
        if (c0lml3 != null) {
            c0lml3.i3();
        }
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String str;
        super.onBind(qModel);
        if (!this.a.isAdded()) {
            return;
        }
        View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.jc__res_0x7f0a404f);
        InterfaceC1054920dRv interfaceC1054920dRv = new InterfaceC1054920dRv() { // from class: X.0dMv
            @Override // X.InterfaceC1054920dRv
            public final Object Em() {
                return null;
            }

            @Override // X.InterfaceC1054920dRv
            public final VideoCommentPageParam ZA() {
                return null;
            }

            @Override // X.InterfaceC1054920dRv
            public final boolean fB() {
                return true;
            }

            @Override // X.InterfaceC1054920dRv
            public final String getEventType() {
                return "comment_board";
            }

            @Override // X.InterfaceC1054920dRv
            public final FeedParam h8() {
                return null;
            }

            @Override // X.InterfaceC1054920dRv
            public final AbstractC1054300dQv getPublishService() {
                C1036530cyG c1036530cyGV = this.a.V();
                if (c1036530cyGV != null) {
                    return c1036530cyGV.f;
                }
                return null;
            }

            @Override // X.InterfaceC1054920dRv
            public final Comment getReplyComment() {
                Aweme aweme;
                C1036850cym c1036850cym = this.a.e;
                if (c1036850cym != null && (aweme = c1036850cym.a) != null) {
                    return aweme.commentFeedOuterComment;
                }
                return null;
            }

            @Override // X.InterfaceC1054920dRv
            public final CommentRoot<?> LJIIJJI() {
                String str2;
                CommentRoot<?> commentRoot;
                C1035830cx8 c1035830cx8 = this.a.d;
                Aweme aweme = null;
                if (c1035830cx8 != null && (commentRoot = c1035830cx8.LJI) != null) {
                    str2 = commentRoot.LIZIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, "0")) {
                    C1036850cym c1036850cym = this.a.e;
                    if (c1036850cym != null) {
                        aweme = c1036850cym.a;
                    }
                    return C1050820dLJ.LIZ(aweme);
                }
                C1035830cx8 c1035830cx82 = this.a.d;
                if (c1035830cx82 == null) {
                    return null;
                }
                return c1035830cx82.LJI;
            }

            @Override // X.InterfaceC1054920dRv
            public final BravoInputConfig vb() {
                boolean z;
                BravoInputConfig bravoInputConfig;
                BravoInputConfig bravoInputConfig2;
                if (((Number) CommentFeedBottomInputLiveFixSettings.LIZ.getValue()).intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bravoInputConfig = new BravoInputConfig(CommentPublishScene.COMMENT_MEDIA_FEED, null, new InputAreaConfig(true, null, -1, null), null, null, null, new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32));
                    C1036860cyn c1036860cyn = this.a;
                    RichEditorConfig richEditorConfig = new RichEditorConfig(false, false, false, true, false, true, true, true, true, true, null, new ArrayList(), false);
                    richEditorConfig.setImageLivePhotoEnable(true);
                    bravoInputConfig.setRichEditorConfig(richEditorConfig);
                    bravoInputConfig.setFastEmojiConfig(new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false));
                    C1035830cx8 c1035830cx8 = c1036860cyn.d;
                    if (c1035830cx8 != null && c1035830cx8.LJJ) {
                        bravoInputConfig.setShowInDialog(true);
                    }
                } else {
                    bravoInputConfig = null;
                }
                C1036860cyn c1036860cyn2 = this.a;
                C1035830cx8 c1035830cx82 = c1036860cyn2.d;
                if (c1035830cx82 != null && (bravoInputConfig2 = c1035830cx82.LJIJJ) != null) {
                    bravoInputConfig2.getInputAreaConfig().setHintText(null);
                    C1035830cx8 c1035830cx83 = c1036860cyn2.d;
                    if (c1035830cx83 != null && c1035830cx83.LJJ) {
                        bravoInputConfig2.setShowInDialog(true);
                    }
                    return bravoInputConfig2;
                }
                return bravoInputConfig;
            }

            @Override // X.InterfaceC1054920dRv
            public final void a9(int i) {
                this.a.g = i;
            }

            @Override // X.InterfaceC1054920dRv, X.InterfaceC2238708j8
            public void onInternalEvent(C21629419e5 c21629419e5) {
                Object obj;
                PublishMobParam publishMobParam;
                Aweme aweme;
                C1036860cyn c1036860cyn = this.a;
                String str2 = null;
                if (c21629419e5 != null) {
                    obj = c21629419e5.LIZIZ;
                } else {
                    obj = null;
                }
                if ((obj instanceof PublishMobParam) && (publishMobParam = (PublishMobParam) obj) != null) {
                    C1036850cym c1036850cym = c1036860cyn.e;
                    if (c1036850cym != null && (aweme = c1036850cym.a) != null && aweme.commentFeedOuterComment != null) {
                        publishMobParam.LJJLIIIJ = "inflow_quick_reply";
                    } else if (TextUtils.isEmpty(publishMobParam.LJII())) {
                        publishMobParam.LJJLIIIJ = "click_bottom_comment_tab";
                    }
                    publishMobParam.LJIIJJI = "comment_board";
                    publishMobParam.LJIIZILJ = c1036860cyn.g;
                    C1035830cx8 c1035830cx8 = c1036860cyn.d;
                    if (c1035830cx8 != null) {
                        str2 = c1035830cx8.LJFF;
                    }
                    publishMobParam.LJJLIIIJLLLLLLLZ = str2;
                    publishMobParam.LJJLIIJ = "other_places";
                    return;
                }
                c1036860cyn.getClass();
            }
        };
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentManager childFragmentManager = this.a.getChildFragmentManager();
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null) {
            str = c1035830cx8.LJFF;
        } else {
            str = null;
        }
        this.f = commentServiceLLLL.LJIIIIZZ(viewFindViewByIdFromParent, childFragmentManager, "comment_board", str, interfaceC1054920dRv, null);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CommentFeedBottomInputPresenter_onBind");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0cyo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BravoInputConfig bravoInputConfig;
                IDisableCommentStrategy disableCommentStrategy;
                C0LML c0lml;
                C1036860cyn c1036860cyn = this.a;
                C1035830cx8 c1035830cx82 = c1036860cyn.d;
                if (c1035830cx82 != null && (bravoInputConfig = c1035830cx82.LJIJJ) != null && (disableCommentStrategy = bravoInputConfig.getDisableCommentStrategy()) != null && disableCommentStrategy.LIZIZ() && (c0lml = c1036860cyn.f) != null) {
                    c0lml.cb(disableCommentStrategy.LIZ());
                }
                C0LML c0lml2 = this.a.f;
                if (c0lml2 != null) {
                    c0lml2.i3();
                }
            }
        }, 50L);
    }
}
