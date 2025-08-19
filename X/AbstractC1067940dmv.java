package X;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.quick.helper.SearchBadgeReplaceSpan;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1067940dmv extends AbstractC1071590dso {
    public MentionTextView i;

    public abstract List<TextExtraStruct> LJJJJI();

    public final MentionTextView LJJJJIZL() {
        MentionTextView mentionTextView = this.i;
        if (mentionTextView != null) {
            return mentionTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textView");
        return null;
    }

    @Override // X.AbstractC1077990e38
    public void LJJIIZ() {
        LJJJJIZL().setMovementMethod(LinkMovementMethod.getInstance());
        LJJJJIZL().setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0dmt
            @Override // X.InterfaceC1220540hl3
            public final void onClick(View view, TextExtraStruct textExtraStruct) {
                String str;
                AbstractC1067940dmv abstractC1067940dmv = this.LIZ;
                abstractC1067940dmv.getClass();
                if (textExtraStruct != null) {
                    int type = textExtraStruct.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 5) {
                                if (type == 14 && textExtraStruct.getSubtype() == 9) {
                                    DescCommonHelper.LIZ(abstractC1067940dmv.getContext(), abstractC1067940dmv.LJJJI(), abstractC1067940dmv.LJJIJL().getEventType());
                                    return;
                                }
                                return;
                            }
                            SmartRoute smartRouteLJJJJ = abstractC1067940dmv.LJJJJ();
                            smartRouteLJJJJ.withParam("keyword", textExtraStruct.getSearchText());
                            smartRouteLJJJJ.withParam("search_from", "title_named_entity");
                            smartRouteLJJJJ.open();
                            return;
                        }
                        ICommerceChallengeService iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ();
                        if (iCommerceChallengeServiceLJJ != null) {
                            iCommerceChallengeServiceLJJ.LJIJI(textExtraStruct);
                        }
                        Boolean boolValueOf = null;
                        if (C1059920dZz.LIZ) {
                            long jCurrentTimeMillis = 0;
                            try {
                                C1167420gNN c1167420gNN = (C1167420gNN) CommonUtilsKt.LJJIJ(abstractC1067940dmv.getContext(), C1167420gNN.class);
                                String aid = abstractC1067940dmv.LJJJI().getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                long jYk1 = c1167420gNN.Yk1(aid);
                                if (jYk1 > 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - jYk1;
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.car.ph.ext12.cap1.ric2", "optagsea", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", abstractC1067940dmv.LJJIJL().getEventType()), TuplesKt.to("search_enter_method", "video_title_challenge"), TuplesKt.to("search_group_id", abstractC1067940dmv.LJJJI().getAid()), TuplesKt.to("search_author_id", abstractC1067940dmv.LJJJI().getAuthorUid())));
                            SmartRoute smartRouteLJJJJ2 = abstractC1067940dmv.LJJJJ();
                            C2359731HIq c2359731HIq = C2359731HIq.LIZIZ;
                            smartRouteLJJJJ2.withParam("keyword", c2359731HIq.LIZJ(textExtraStruct));
                            smartRouteLJJJJ2.withParam("search_from", "video_title_challenge");
                            smartRouteLJJJJ2.withParam("tab_status", 1);
                            smartRouteLJJJJ2.withParam("author_id", abstractC1067940dmv.LJJJI().getAuthorUid());
                            smartRouteLJJJJ2.withParam("feed_play_duration", jCurrentTimeMillis);
                            smartRouteLJJJJ2.withParam("entrance_log", json);
                            smartRouteLJJJJ2.withParam("is_challenge_hashtag", true);
                            smartRouteLJJJJ2.withParam("initial_tab_status", ObjectExtKt.toInt(!C1067930dmu.LIZIZ(textExtraStruct)));
                            smartRouteLJJJJ2.withParam("from_group_id", abstractC1067940dmv.LJJJI().getFromGroupId());
                            smartRouteLJJJJ2.withParam("challenge_hashtag_id", textExtraStruct.getCid());
                            String strLJIIIIZZ = c2359731HIq.LJIIIIZZ(abstractC1067940dmv.LJJJI(), textExtraStruct, null);
                            if (strLJIIIIZZ != null) {
                                smartRouteLJJJJ2.withParam("client_server_extra", strLJIIIIZZ);
                            }
                            smartRouteLJJJJ2.open();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("tag_id", textExtraStruct.getCid());
                            eventMapBuilderNewBuilder.appendParam("group_id", abstractC1067940dmv.LJJJI().getAid());
                            eventMapBuilderNewBuilder.appendParam("hashtag", textExtraStruct.getHashTagName());
                            eventMapBuilderNewBuilder.appendParam("is_ugc_hashtag", ObjectExtKt.toInt(C1067930dmu.LIZ(textExtraStruct)));
                            C1068800doJ.LJFF(eventMapBuilderNewBuilder, abstractC1067940dmv.LJJIL(), CollectionsKt__CollectionsKt.emptyList());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.RichTextPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.RichTextPresenter", "openTagSearch", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                            return;
                        }
                        ServiceManager serviceManager = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                        if (iSearchService != null) {
                            boolValueOf = Boolean.valueOf(iSearchService.LLLZL(null, textExtraStruct));
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            str = "aweme://topic/detail";
                        } else {
                            str = "aweme://challenge/detail/";
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(abstractC1067940dmv.getContext(), str);
                        smartRouteBuildRoute.withParam("aweme_id", abstractC1067940dmv.LJJJI().getAid());
                        smartRouteBuildRoute.withParam("id", textExtraStruct.getHashTagName());
                        smartRouteBuildRoute.withParam("extra_challenge_from", abstractC1067940dmv.LJJIJL().getEventType());
                        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                        smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
                        smartRouteBuildRoute.withParam("is_commerce", String.valueOf(textExtraStruct.isCommerce()));
                        smartRouteBuildRoute.withParam("uid", abstractC1067940dmv.LJJJI().getAuthorUid());
                        smartRouteBuildRoute.open();
                        EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                        enterTagDetailEvent.LJJJJLL(abstractC1067940dmv.LJJJI());
                        enterTagDetailEvent.LJJL = textExtraStruct.getCid();
                        enterTagDetailEvent.LIZJ = "others_homepage";
                        enterTagDetailEvent.LJJJJIZL("click_in_video_name");
                        enterTagDetailEvent.LJJZZI = "graphic_minidetail";
                        enterTagDetailEvent.LJIJJ(abstractC1067940dmv.LJJIL(), new String[0]);
                        enterTagDetailEvent.post();
                        return;
                    }
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(abstractC1067940dmv.getContext(), "aweme://user/profile/");
                    smartRouteBuildRoute2.withParam("uid", textExtraStruct.getUserId());
                    smartRouteBuildRoute2.withParam("sec_uid", textExtraStruct.getSecUid());
                    smartRouteBuildRoute2.withParam("enter_from", abstractC1067940dmv.LJJIJL().getEventType());
                    smartRouteBuildRoute2.withParam("extra_previous_page", abstractC1067940dmv.LJJIJL().getPreviousPage());
                    smartRouteBuildRoute2.withParam("source_aid", abstractC1067940dmv.LJJJI().getAid());
                    smartRouteBuildRoute2.open();
                    Feed0VVManagerUtils.LIZLLL(PAGE.PROFILE);
                }
            }
        });
        LJJJJIZL().setOnSpanTouchListener(new InterfaceC819010Vxo() { // from class: X.0dmw
            @Override // X.InterfaceC819010Vxo
            public final void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getAction() == 0) {
                    C21593119Vu.LIZJ(textExtraStruct);
                }
            }
        });
    }

    public final SmartRoute LJJJJ() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//search");
        smartRouteBuildRoute.withParam("group_id", LJJJI().getAid());
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("enter_from", LJJIJL().getEventType());
        smartRouteBuildRoute.withParam("enter_from_second", "graphic_minidetail");
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        smartRouteBuildRoute.withParam("close_last_act_fade_anim", true);
        return smartRouteBuildRoute;
    }

    public final void LJJJJJL(String str) {
        int i;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LJJJJIZL().setText(str);
            ViewExtensionsKt.LJIIIIZZ(LJJJJIZL());
            List<TextExtraStruct> listLJJJJI = LJJJJI();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i2 = 0;
            for (TextExtraStruct textExtraStruct : listLJJJJI) {
                String searchText = textExtraStruct.getSearchText();
                if (textExtraStruct.getType() == 5 && searchText != null && searchText.length() != 0) {
                    textExtraStruct.setClickable(true);
                    textExtraStruct.setStart(StringsKt__StringsKt.indexOf$default((CharSequence) str, searchText, 0, false, 6, (Object) null));
                    if (textExtraStruct.getStart() < 0) {
                        textExtraStruct.setClickable(false);
                    } else {
                        textExtraStruct.setEnd(textExtraStruct.getStart() + searchText.length());
                        if (textExtraStruct.getEnd() <= str.length() && textExtraStruct.getStart() <= textExtraStruct.getEnd()) {
                            if (textExtraStruct.isHideSearchWords()) {
                                linkedHashSet.add(searchText);
                                textExtraStruct.setClickable(false);
                            } else {
                                Iterator<T> it = listLJJJJI.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        TextExtraStruct textExtraStruct2 = (TextExtraStruct) it.next();
                                        if (textExtraStruct2.getType() != 5 && textExtraStruct2.getStart() < textExtraStruct.getEnd() && textExtraStruct2.getEnd() > textExtraStruct.getStart()) {
                                            textExtraStruct.setClickable(false);
                                            break;
                                        }
                                    } else {
                                        Context context = getContext();
                                        if (!TiktokSkinHelper.isNightMode()) {
                                            i = R.color.__res_0x7f0601f4;
                                        } else {
                                            i = R.color.__res_0x7f0611ad;
                                        }
                                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
                                        SearchBadgeReplaceSpan searchBadgeReplaceSpan = new SearchBadgeReplaceSpan(null, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, null);
                                        searchBadgeReplaceSpan.c = new C1225360hsp(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, textExtraStruct.getStart(), textExtraStruct.getEnd(), 0.0f, 998);
                                        textExtraStruct.setCustomSpan(searchBadgeReplaceSpan);
                                        textExtraStruct.setSearchRank(i2);
                                        i2++;
                                    }
                                }
                            }
                        } else {
                            textExtraStruct.setClickable(false);
                        }
                    }
                }
            }
            if (!linkedHashSet.isEmpty()) {
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                if (iSearchService != null) {
                    String aid = LJJJI().getAid();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("keywords_title_named_entity", linkedHashSet);
                    iSearchService.LLILL(aid, linkedHashMap, false);
                }
            }
            MentionTextView mentionTextViewLJJJJIZL = LJJJJIZL();
            CommentDependService.Companion.getClass();
            mentionTextViewLJJJJIZL.LJJIFFI(listLJJJJI, new C861070XjS(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
            return;
        }
        ViewExtensionsKt.makeGone(LJJJJIZL());
    }
}
