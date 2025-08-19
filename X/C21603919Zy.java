package X;

import X.C13E4;
import X.C21602919Zo;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.popwindow.FeedShareController;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21603919Zy extends IExtendBusinessFeedAsyncPresenter<InterfaceC21604119a0, InterfaceC860503Hs> {
    public final boolean x;
    public FeedShareController y;
    public final C21603619Zv z = new InterfaceC21603719Zw() { // from class: X.19Zv
        public static final Map LIZIZ;
        public static final Map LIZJ;

        static {
            HashMap map = new HashMap();
            LIZIZ = map;
            map.put("interceptAvatarClick", 1500);
            map.put("interceptTurnProfile", 1100);
            LIZJ = new HashMap();
        }

        @Override // X.InterfaceC21603719Zw
        public void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return LIZIZ;
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return LIZJ;
        }

        @Override // X.InterfaceC21603719Zw
        public void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        @Override // X.InterfaceC21603719Zw
        public boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i) {
            IExternalInnerPushService innerPushService;
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (innerPushService = iIMService.getInnerPushService()) != null) {
                innerPushService.LJIIJ();
                return false;
            }
            return false;
        }

        @Override // X.InterfaceC21603719Zw
        public boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, final Aweme aweme) {
            Context context;
            VideoItemParams videoItemParams;
            C1025120cfr c1025120cfr;
            final FeedShareController feedShareController;
            String str;
            IIMService iIMService;
            InterfaceC1854150yF0 feedService;
            UIParams uIParamsLJIIIIZZ;
            IIMService iIMService2;
            IExternalShareService shareService;
            InterfaceC1733310v66 interfaceC1733310v66LJZL;
            IExternalMiscService miscService;
            FeedParam feedParamLJJ;
            String enterFrom;
            if (view == null || view.getId() != R.id.v2h) {
                return false;
            }
            final C21603919Zy c21603919Zy = this.LIZ;
            c21603919Zy.getClass();
            if (qContext != null && (context = qContext.context()) != null && !C1373505Ja.LIZIZ(view, 1200) && aweme != null) {
                final FeedShareIconView feedShareIconViewJ = null;
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (feedShareController = c21603919Zy.y) != null) {
                    InterfaceC929010aAq interfaceC929010aAq = (InterfaceC929010aAq) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC929010aAq.class);
                    if (interfaceC929010aAq != null) {
                        feedShareIconViewJ = interfaceC929010aAq.J();
                    }
                    if ((feedShareIconViewJ instanceof FeedShareIconView) && feedShareIconViewJ != null && !feedShareController.LIZJ()) {
                        if (context instanceof FragmentActivity) {
                            HashMap map = new HashMap();
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            map.put("enter_method", "homepage_friend_fast_reply");
                            int i = c21603919Zy.k;
                            String str2 = "";
                            if (i != 0) {
                                if (i != 22) {
                                    if (i != 2000) {
                                        str = "";
                                    } else {
                                        str = "others_homepage";
                                    }
                                } else {
                                    str = "homepage_familiar";
                                }
                            } else {
                                str = "homepage_hot";
                            }
                            map.put("enter_from", str);
                            map.put("share_success_right_tip", "see");
                            if (C1708780uSX.LIZ()) {
                                String authorUid = aweme.getAuthorUid();
                                if (authorUid == null) {
                                    authorUid = "";
                                }
                                map.put("author_id", authorUid);
                            }
                            if (c21603919Zy.k == 35000) {
                                map.put("enter_chat_from", "close_friends_moment_reply");
                                VideoItemParams videoItemParams2 = c21603919Zy.g;
                                if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null && (enterFrom = feedParamLJJ.getEnterFrom()) != null) {
                                    str2 = enterFrom;
                                }
                                map.put("moment_enter_from", str2);
                            }
                            map.put("is_new_story", C427220GiL.LIZ(C21629519e6.LJJJZ(c21603919Zy.h)));
                            map.put("is_moment", C427220GiL.LIZ(C21629519e6.LJJIL(c21603919Zy.h)));
                            map.put("click_place", "tx_icon");
                            IIMService iIMService3 = IMProxy.get();
                            if (iIMService3 != null && (miscService = iIMService3.getMiscService()) != null) {
                                miscService.setLastGroupId(aweme.getAid(), aweme.getAuthorUid(), "fast_reply");
                            }
                            Bundle bundle = new Bundle();
                            SimpleImShareCallback simpleImShareCallback = new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.feed.avatar.ImFeedAvatarPresenter$clickReplyMessage$simpleImShareCallback$1
                                @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                                public void onShareCancel(SharePackage sharePackage) {
                                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                    C13E4.LJFF(c21603919Zy.k, Long.valueOf(jCurrentTimeMillis));
                                }

                                @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                                public void onShareSuccess(SharePackage sharePackage, boolean z) {
                                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                    String strLIZ = C13E4.LIZ(c21603919Zy.k);
                                    boolean zLIZIZ = feedShareController.LIZIZ(aweme.authorUserId);
                                    C21602919Zo.LIZ(feedShareIconViewJ);
                                    C21602919Zo.LIZJ("head_icon", "send", strLIZ, "icon", zLIZIZ);
                                }
                            };
                            C1ISK c1isk = C1ISK.LIZIZ;
                            if (c1isk.LJIILLIIL(aweme)) {
                                c1isk.LJI((FragmentActivity) context, aweme, simpleImShareCallback, map, bundle);
                            } else {
                                User author = aweme.getAuthor();
                                if (author != null && aweme.getAuthor() != null && (iIMService = IMProxy.get()) != null && (feedService = iIMService.getFeedService()) != null && (uIParamsLJIIIIZZ = feedService.LJIIIIZZ(context, aweme)) != null && (iIMService2 = IMProxy.get()) != null && (shareService = iIMService2.getShareService()) != null && (interfaceC1733310v66LJZL = shareService.LJZL(1)) != null) {
                                    C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIIZZ, new C1752380var(interfaceC1733310v66LJZL));
                                    if (IMProxy.get().getExperimentService().LLIIIZ()) {
                                        c1848030y58.LJIILIIL = true;
                                        c1848030y58.LJIILJJIL = c21603919Zy.i;
                                    }
                                    IMUser iMUserFromUser = IMUser.Companion.fromUser(author);
                                    c1848030y58.LJFF = map;
                                    c1848030y58.LJIIIZ = map;
                                    c1848030y58.LJIIJ = map;
                                    c1848030y58.LJ = bundle;
                                    IMProxy.get().getShareService().LJJLIIIJILLIZJL((FragmentActivity) context, c1848030y58, iMUserFromUser, simpleImShareCallback);
                                } else {
                                    return false;
                                }
                            }
                            C21602919Zo.LIZJ("head_icon", "click", C13E4.LIZ(c21603919Zy.k), "icon", feedShareController.LIZIZ(c21603919Zy.h.authorUserId));
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC21604119a0> LJJJJ() {
        return InterfaceC21604119a0.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC860503Hs> LJJJJI() {
        return InterfaceC860503Hs.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC21604119a0() { // from class: X.19Zz
            @Override // X.InterfaceC21604119a0
            public final int LLLLIIL(boolean z) {
                InterfaceC1854170yF2 interfaceC1854170yF2;
                FeedShareController feedShareController = this.a.y;
                if (feedShareController != null && (interfaceC1854170yF2 = feedShareController.LJFF) != null) {
                    interfaceC1854170yF2.LJIIJ();
                    return R.color.ConstTextInverse;
                }
                return R.color.ConstTextInverse;
            }

            @Override // X.InterfaceC21604119a0
            public final void LLJLIL(FeedShareIconView shareIcon, SmartAvatarBorderView smartAvatarBorderView) {
                if (!(shareIcon instanceof FeedShareIconView) || shareIcon == null || smartAvatarBorderView == null) {
                    return;
                }
                C21603919Zy c21603919Zy = this.a;
                c21603919Zy.getClass();
                Intrinsics.checkNotNullParameter(shareIcon, "shareIcon");
                if (c21603919Zy.y == null) {
                    c21603919Zy.y = new FeedShareController(shareIcon, smartAvatarBorderView, c21603919Zy.k);
                }
                FeedShareController feedShareController = c21603919Zy.y;
                if (feedShareController != null) {
                    Aweme mAweme = c21603919Zy.h;
                    Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                    String eventType = c21603919Zy.g.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    feedShareController.LIZ(mAweme, eventType);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        super.mustUnbind();
        this.y = null;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC21603719Zw.class, this.z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.19Zv] */
    public C21603919Zy(boolean z) {
        this.x = z;
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC21603719Zw.class, this.z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final boolean LJJJJJL(QModel qModel) {
        if (this.x) {
            return C21621719cq.LJIJ(qModel);
        }
        if (!C21621719cq.LJIJ(qModel)) {
            return true;
        }
        return false;
    }
}
