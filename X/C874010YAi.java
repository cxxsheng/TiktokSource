package X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.BasicPrefixStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAiDesc;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummaryPrefix;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874010YAi extends VideoSummaryBottomBtnPresenter {

    /* renamed from: t, reason: collision with root package name */
    public final IFeedBottomBtnAbility f2553t;

    @Override // com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter
    public final IFeedBottomBtnAbility LJJJJZ() {
        return this.f2553t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C874010YAi(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.f2553t = ability;
    }

    @Override // com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter
    public final VideoSummary LJJJLIIL(VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        VideoAiDesc videoAiDesc;
        String descIcon;
        String descIconDark;
        String panelIconUrl;
        String panelIconUrlDark;
        String iconUrl;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        String text = null;
        if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (videoAiDesc = searchExtraStruct.getVideoAiDesc()) == null) {
            return null;
        }
        VideoSummary videoSummary = new VideoSummary();
        videoSummary.setContent(videoAiDesc.getDesc());
        VideoSummaryPrefix videoSummaryPrefix = new VideoSummaryPrefix();
        BasicPrefixStruct prefix = videoAiDesc.getPrefix();
        if (prefix != null) {
            descIcon = prefix.getDescIcon();
        } else {
            descIcon = null;
        }
        videoSummaryPrefix.setDescIcon(descIcon);
        BasicPrefixStruct prefix2 = videoAiDesc.getPrefix();
        if (prefix2 != null) {
            descIconDark = prefix2.getDescIconDark();
        } else {
            descIconDark = null;
        }
        videoSummaryPrefix.setDescIconDark(descIconDark);
        BasicPrefixStruct prefix3 = videoAiDesc.getPrefix();
        if (prefix3 != null) {
            panelIconUrl = prefix3.getPanelIconUrl();
        } else {
            panelIconUrl = null;
        }
        videoSummaryPrefix.setPanelIcon(panelIconUrl);
        BasicPrefixStruct prefix4 = videoAiDesc.getPrefix();
        if (prefix4 != null) {
            panelIconUrlDark = prefix4.getPanelIconUrlDark();
        } else {
            panelIconUrlDark = null;
        }
        videoSummaryPrefix.setPanelIconDark(panelIconUrlDark);
        BasicPrefixStruct prefix5 = videoAiDesc.getPrefix();
        if (prefix5 != null) {
            iconUrl = prefix5.getIconUrl();
        } else {
            iconUrl = null;
        }
        videoSummaryPrefix.setButtonIcon(iconUrl);
        BasicPrefixStruct prefix6 = videoAiDesc.getPrefix();
        if (prefix6 != null) {
            text = prefix6.getText();
        }
        videoSummaryPrefix.setTitle(text);
        videoSummary.setPrefix(videoSummaryPrefix);
        return videoSummary;
    }

    public static void LJJJZ(FragmentActivity fragmentActivity, VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.G(videoItemParams.getAweme())) {
            String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                c1iun.LLIIJLIL(fragmentActivity, videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_ai_desc"), TuplesKt.to("content_type", "abstract")));
                c1iun.LLLJL(videoItemParams);
                return;
            } else if (Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                C1181120gjT.LIZ("FeedKtAsyncPresenter", "[openVideoAiDescPanel] panelSearch");
            }
        }
        Aweme aweme = videoItemParams.getAweme();
        String stringExtra = null;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            Intent intent = fragmentActivity.getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("auto_abstract_panel_enter_from");
            }
            Intent intent2 = fragmentActivity.getIntent();
            if (intent2 != null) {
                intent2.removeExtra("auto_abstract_panel_enter_from");
            }
            if (!TextUtils.isEmpty(stringExtra)) {
                Intrinsics.checkNotNull(stringExtra);
            } else {
                stringExtra = "ai_video_abstract_icon_outer";
            }
            C1200930hFQ c1200930hFQ = SearchGeneralAbstractDialogFragment.Companion;
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            C1200960hFT c1200960hFT = new C1200960hFT(fragmentActivity, videoItemParams, new C1201090hFg(eventType, stringExtra), null, null, null, 992);
            c1200930hFQ.getClass();
            C1200930hFQ.LIZIZ(c1200960hFT);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter
    public final void LJJJJLI(QModel qModel, QUIManager qUIManager) {
        Context context;
        final FragmentActivity fragmentActivity;
        final VideoItemParams videoItemParams;
        Boolean boolValueOf = null;
        if (qUIManager != null) {
            context = qUIManager.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (C1IUN.LIZJ.G(videoItemParams.getAweme()) && C870840XzD.LIZ(videoItemParams.getAweme())) {
                Intent intent = fragmentActivity.getIntent();
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("autoOpenAiRefinePanel: ");
                sb.append(boolValueOf);
                C1181120gjT.LIZ("VideoAiDescBottomBtnPresenter", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Intent intent2 = fragmentActivity.getIntent();
                    if (intent2 != null) {
                        intent2.removeExtra("key_auto_open_ai_refine_panel");
                    }
                    String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
                    if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                        final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_outer"), TuplesKt.to("content_type", "abstract"));
                        this.r = new Runnable() { // from class: X.0386
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1IUN.LIZJ.LLLZZIL(fragmentActivity, videoItemParams, mapMapOf);
                            }
                        };
                        return;
                    } else {
                        if (!Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                            return;
                        }
                        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0YAj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Handler handlerMain = QExecutor.INSTANCE.main();
                                final C874010YAi c874010YAi = this.a;
                                final FragmentActivity fragmentActivity2 = fragmentActivity;
                                final VideoItemParams videoItemParams2 = videoItemParams;
                                handlerMain.post(new Runnable() { // from class: X.0YAl
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1181120gjT.LIZ("FeedKtAsyncPresenter", "[autoOpenPanel] panelSearch");
                                        C874010YAi c874010YAi2 = c874010YAi;
                                        FragmentActivity fragmentActivity3 = fragmentActivity2;
                                        VideoItemParams videoItemParams3 = videoItemParams2;
                                        c874010YAi2.getClass();
                                        C874010YAi.LJJJZ(fragmentActivity3, videoItemParams3);
                                    }
                                });
                            }
                        });
                        return;
                    }
                }
            }
            Intent intent3 = fragmentActivity.getIntent();
            if (intent3 != null && intent3.getBooleanExtra("auto_open_video_ai_desc_panel", false)) {
                Intent intent4 = fragmentActivity.getIntent();
                if (intent4 != null) {
                    intent4.removeExtra("auto_open_video_ai_desc_panel");
                }
                QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0YAk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Handler handlerMain = QExecutor.INSTANCE.main();
                        final C874010YAi c874010YAi = this.a;
                        final FragmentActivity fragmentActivity2 = fragmentActivity;
                        final VideoItemParams videoItemParams2 = videoItemParams;
                        handlerMain.post(new Runnable() { // from class: X.0YAm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C874010YAi c874010YAi2 = c874010YAi;
                                FragmentActivity fragmentActivity3 = fragmentActivity2;
                                VideoItemParams videoItemParams3 = videoItemParams2;
                                c874010YAi2.getClass();
                                C874010YAi.LJJJZ(fragmentActivity3, videoItemParams3);
                            }
                        });
                    }
                });
            }
        }
    }
}
