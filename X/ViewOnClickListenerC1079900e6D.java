package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerConditionSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerUriSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBottomInstallInfoSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0e6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1079900e6D extends AbstractC550300LbN implements View.OnClickListener {
    public BulletContainerView q;
    public final C1154590g2g r;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIL() {
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJI() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        String desc;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppBottomView.onDestroyView: desc=");
        Aweme aweme = this.a;
        String nickname = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = this.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append("  ");
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        String desc;
        String nickname;
        String searchKeyword;
        String aid;
        String searchKeyword2;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppBottomView.onShow: desc=");
        Aweme aweme = this.a;
        String aid2 = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = this.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" mFeedParam?.searchKeyword=");
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            searchKeyword = feedParam.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        sb.append(searchKeyword);
        sb.append(" aweme?.aid=");
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        if (((Boolean) SearchAppBannerConditionSettings.LIZ.getValue()).booleanValue()) {
            FeedParam feedParam2 = this.o;
            if (feedParam2 != null) {
                searchKeyword2 = feedParam2.getSearchKeyword();
            } else {
                searchKeyword2 = null;
            }
            C1079920e6F.LIZ = searchKeyword2;
            C1079920e6F.LIZIZ = true;
            Aweme aweme4 = this.a;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            }
            C1079920e6F.LIZJ = aid2;
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJLI(int i) {
        this.n = i;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(final VideoItemParams videoItemParams) {
        LJI(videoItemParams);
        TimonTransmit.android_view_View_post(LJIILJJIL(), new Runnable() { // from class: X.0cxp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String desc;
                String nickname;
                SuggestWords suggestWords;
                Aweme aweme;
                Aweme aweme2;
                User author;
                Aweme aweme3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchAppBottomView.bind: desc=");
                VideoItemParams videoItemParams2 = videoItemParams;
                Aweme aweme4 = null;
                if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                    desc = aweme3.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(" author=");
                VideoItemParams videoItemParams3 = videoItemParams;
                if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null && (author = aweme2.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append("  ");
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SearchAppBottomView.bind: suggestWords=");
                VideoItemParams videoItemParams4 = videoItemParams;
                if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                    suggestWords = aweme.getSuggestWords();
                } else {
                    suggestWords = null;
                }
                sb2.append(GsonUtil.toJson(suggestWords));
                sb2.append(' ');
                StringBuilderCache.release(sb2);
                ViewOnClickListenerC1079900e6D viewOnClickListenerC1079900e6D = this;
                VideoItemParams videoItemParams5 = videoItemParams;
                if (videoItemParams5 != null) {
                    aweme4 = videoItemParams5.getAweme();
                }
                viewOnClickListenerC1079900e6D.LJJII(aweme4);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1079900e6D.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view == null) {
            return;
        }
        this.k = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.igq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BulletContainerView bulletContainerView = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = bulletContainerView;
        BulletContainerView bulletContainerView2 = null;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        ViewGroup.LayoutParams layoutParams = bulletContainerView.getLayoutParams();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context = view.getContext();
        c14he.getClass();
        layoutParams.height = C14HE.LJFF(context);
        BulletContainerView bulletContainerView3 = this.q;
        if (bulletContainerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
        } else {
            bulletContainerView2 = bulletContainerView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView2, layoutParams);
    }

    public final void LJJII(Aweme aweme) {
        String desc;
        String nickname;
        String strLIZIZ;
        SuggestWords suggestWords;
        List<SuggestWord> list;
        String str;
        String eventType;
        String searchKeyword;
        Map mapLIZ;
        String eventType2;
        String searchKeyword2;
        String str2;
        User author;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchAppBottomView.loadUrl: enter desc=");
            BulletContainerView bulletContainerView = null;
            if (aweme == null) {
                desc = null;
            } else {
                desc = aweme.getDesc();
            }
            sb.append(desc);
            sb.append(" author=");
            if (aweme == null || (author = aweme.getAuthor()) == null) {
                nickname = null;
            } else {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            if (this.q == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            }
            if (aweme != null && (strLIZIZ = SearchAppBannerUriSettings.LIZIZ()) != null && strLIZIZ.length() != 0 && (suggestWords = aweme.getSuggestWords()) != null && (list = suggestWords.suggestWords) != null && list.size() > 0) {
                List<SuggestOneWord> list2 = null;
                for (SuggestWord suggestWord : list) {
                    if (suggestWord != null && (str2 = suggestWord.scene) != null && Intrinsics.areEqual(str2, "search_app_banner")) {
                        list2 = suggestWord.words;
                    }
                }
                if (list2 != null && list2.size() > 0 && (str = list2.get(0).word) != null && str.length() != 0) {
                    Bundle bundle = new Bundle();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchAppBottomView.loadUrl: param?.eventType=");
                    FeedParam feedParam = this.o;
                    if (feedParam != null) {
                        eventType = feedParam.getEventType();
                    } else {
                        eventType = null;
                    }
                    sb2.append(eventType);
                    sb2.append(" param?.searchKeyword=");
                    FeedParam feedParam2 = this.o;
                    if (feedParam2 != null) {
                        searchKeyword = feedParam2.getSearchKeyword();
                    } else {
                        searchKeyword = null;
                    }
                    sb2.append(searchKeyword);
                    StringBuilderCache.release(sb2);
                    List listLIZ = SearchAppBannerUriSettings.LIZ();
                    Context context = this.d;
                    if (!((Boolean) SearchAppBottomInstallInfoSettings.LIZ.getValue()).booleanValue() || listLIZ == null || listLIZ.isEmpty() || context == null) {
                        mapLIZ = null;
                    } else {
                        mapLIZ = C0H7F.LIZ(context, listLIZ);
                    }
                    BulletContainerView bulletContainerView2 = this.q;
                    if (bulletContainerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                        bulletContainerView2 = null;
                    }
                    Uri uri = Uri.parse(strLIZIZ);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString("{}");
                    lynxInitDataWrapperFromString.put("word", list2.get(0).word);
                    lynxInitDataWrapperFromString.put("word_id", list2.get(0).wordId);
                    lynxInitDataWrapperFromString.put("info", list2.get(0).info);
                    FeedParam feedParam3 = this.o;
                    String str3 = "";
                    if (feedParam3 == null || (eventType2 = feedParam3.getEventType()) == null) {
                        eventType2 = "";
                    }
                    lynxInitDataWrapperFromString.put("enter_from", eventType2);
                    lynxInitDataWrapperFromString.put("enter_group_id", C16EO.LIZIZ(aweme));
                    FeedParam feedParam4 = this.o;
                    if (feedParam4 != null && (searchKeyword2 = feedParam4.getSearchKeyword()) != null) {
                        str3 = searchKeyword2;
                    }
                    lynxInitDataWrapperFromString.put("search_query", str3);
                    BulletContainerView bulletContainerView3 = this.q;
                    if (bulletContainerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                        bulletContainerView3 = null;
                    }
                    lynxInitDataWrapperFromString.put("width", Integer.valueOf(bulletContainerView3.getWidth()));
                    BulletContainerView bulletContainerView4 = this.q;
                    if (bulletContainerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                    } else {
                        bulletContainerView = bulletContainerView4;
                    }
                    lynxInitDataWrapperFromString.put("height", Integer.valueOf(bulletContainerView.getHeight()));
                    lynxInitDataWrapperFromString.put("words_source", "douyin_sousuo_guard_bar_view");
                    lynxInitDataWrapperFromString.put("apps_info", mapLIZ);
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                    bulletContainerView2.loadUri(uri, bundle, contextProviderFactory, this.r);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea371.sea372", "lour", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0g2g] */
    public ViewOnClickListenerC1079900e6D(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.r = new IBulletLifeCycle() { // from class: X.0g2g
            public ILynxClientDelegate a = new ILynxClientDelegate.Base() { // from class: X.0g2h
            };

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewCreate() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final ILynxClientDelegate getLynxClient() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                this.a = iLynxClientDelegate;
            }
        };
    }

    public static void LJJIFFI(ViewOnClickListenerC1079900e6D viewOnClickListenerC1079900e6D, View view) {
        String desc;
        String nickname;
        User author;
        viewOnClickListenerC1079900e6D.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppBottomView.onClick: desc=");
        Aweme aweme = viewOnClickListenerC1079900e6D.a;
        String simpleName = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" author=");
        Aweme aweme2 = viewOnClickListenerC1079900e6D.a;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  ");
        StringBuilderCache.release(sb);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(viewOnClickListenerC1079900e6D.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea371.sea372", "com_ss_android_ugc_aweme_searchapp_SearchAppBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
        super.LJIJJ(i, f, i2);
    }
}
