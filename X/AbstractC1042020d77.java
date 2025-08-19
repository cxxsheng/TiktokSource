package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.commentfeed.ScrollableCommentTextView;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.experiment.TimeCommentExp;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0d77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1042020d77 {
    public final CommentTextView LIZ;
    public final Comment LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final VideoCommentPageParam LIZLLL;

    public abstract void LJI();

    public final void LJII() {
        boolean zAreEqual;
        String uid;
        String uid2;
        String cid;
        CommentViewHolderParam commentViewHolderParam;
        CommentViewHolderParam commentViewHolderParam2 = this.LIZIZ.getCommentViewHolderParam();
        if (commentViewHolderParam2 != null) {
            commentViewHolderParam2.setFolded(Boolean.TRUE);
            commentViewHolderParam2.setOnSpanClick(new ALambdaS855S0100000_24(this, 329));
        }
        LJIIIZ(false);
        User userLIZJ = C10W6.LIZJ();
        Comment comment = this.LIZIZ;
        String authorUid = this.LIZLLL.getAuthorUid();
        String groupId = this.LIZLLL.getGroupId();
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            zAreEqual = Intrinsics.areEqual(commentViewHolderParam.isFolded(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String cid2 = null;
        if (zAreEqual) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (userLIZJ != null) {
                uid2 = userLIZJ.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("user_id", uid2);
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_id", cid);
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_more_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "sendCommentShowMoreButtonShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        User userLIZJ2 = C10W6.LIZJ();
        Comment comment2 = this.LIZIZ;
        String authorUid2 = this.LIZLLL.getAuthorUid();
        String groupId2 = this.LIZLLL.getGroupId();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (userLIZJ2 != null) {
            uid = userLIZJ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("user_id", uid);
        eventMapBuilderNewBuilder2.appendParam("author_id", authorUid2);
        if (comment2 != null) {
            cid2 = comment2.getCid();
        }
        eventMapBuilderNewBuilder2.appendParam("comment_id", cid2);
        eventMapBuilderNewBuilder2.appendParam("group_id", groupId2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_less_button_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "sendCommentShowLessButtonClickEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZ("commentfeed_longtext_fold_tap", false);
    }

    public static int LIZJ(TextExtraStruct textExtraStruct) {
        boolean z;
        Intrinsics.checkNotNullParameter(textExtraStruct, "textExtraStruct");
        if (Integer.valueOf(textExtraStruct.getCustomizeIconLength()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (textExtraStruct.getCustomizeIconLength() <= 0) {
                return UnitUtils.dp2px(10.0d);
            }
            if (textExtraStruct.getCustomizeIconLength() > 16) {
                return UnitUtils.dp2px(16.0d);
            }
            return UnitUtils.dp2px(textExtraStruct.getCustomizeIconLength());
        }
        return UnitUtils.dp2px(10.0d);
    }

    public final Map<String, String> LIZIZ(TextExtraStruct textExtraStruct) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "comment_named_entity");
        eventMapBuilderNewBuilder.appendParam("words_position", textExtraStruct.getSearchRank());
        eventMapBuilderNewBuilder.appendParam("words_content", textExtraStruct.getSearchText());
        eventMapBuilderNewBuilder.appendParam("comment_id", this.LIZIZ.getCid());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZLLL.getCommentTag());
        eventMapBuilderNewBuilder.appendParam("enter_group_id", this.LIZLLL.getGroupId());
        eventMapBuilderNewBuilder.appendParam("group_id", textExtraStruct.getSearchQueryId());
        eventMapBuilderNewBuilder.appendParam("sort_tags", this.LIZIZ.getSortTags());
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_sort_tags", this.LIZIZ.getParentSortTags());
        if (CommentOptForCommentTrack.LIZ()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, this.LIZLLL.getCommentTrackNode(), SupportedCmtTrackChainEvents.TRENDING_WORDS_CLICK);
        }
        return eventMapBuilderNewBuilder.builder();
    }

    public final int LIZLLL(TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(textExtraStruct, "textExtraStruct");
        if (C1041280d5v.LIZLLL(((C1041220d5p) this).LJ)) {
            String customizeTextColorDark = textExtraStruct.getCustomizeTextColorDark();
            if (customizeTextColorDark != null && customizeTextColorDark.length() != 0 && C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorDark()) != -1) {
                return C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorDark());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.Secondary);
        }
        String customizeTextColorLight = textExtraStruct.getCustomizeTextColorLight();
        if (customizeTextColorLight != null && customizeTextColorLight.length() != 0 && C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorLight()) != -1) {
            return C292180BQn.LIZ(textExtraStruct.getCustomizeTextColorLight());
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f0601f4);
    }

    public final void LJIIIZ(boolean z) {
        String text;
        int length;
        String aid;
        CharSequence charSequenceSubSequence;
        Integer num;
        boolean z2;
        int length2;
        int iIndexOf$default;
        int length3;
        CharSequence charSequenceSubSequence2;
        String customizeIconUrlLight;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24;
        Comment comment = this.LIZIZ;
        if (comment != null) {
            text = comment.getText();
        } else {
            text = null;
        }
        final C1041220d5p c1041220d5p = (C1041220d5p) this;
        new C1041180d5l(comment, text, this.LIZ, c1041220d5p.LJIIJ, null, false, false, c1041220d5p.LJI, c1041220d5p.LJII, null, 1024).LIZIZ(z);
        final String strLJI = C1042140d7J.LJI(this.LIZIZ, false, false, false, false);
        this.LIZ.setMovementMethod(C1211330hWC.LIZ);
        if (StringUtilsKt.isNonNullOrEmpty(strLJI)) {
            this.LIZ.setText(strLJI);
            ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
            }
            this.LIZ.setScrollY(0);
            this.LIZ.requestLayout();
            this.LIZ.setVisibility(0);
            C846490X2m.LIZIZ(this.LIZ, c1041220d5p.LJ, null);
        } else {
            this.LIZ.setVisibility(8);
        }
        CommentTextView commentTextView = c1041220d5p.LIZ;
        commentTextView.setPrefixSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commentTextView.getContext(), c1041220d5p.LJIIIZ));
        CommentTextView commentTextView2 = c1041220d5p.LIZ;
        commentTextView2.setOutSetSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commentTextView2.getContext(), c1041220d5p.LJFF));
        c1041220d5p.LIZ.setSpanClickListener(new CommentTextView.OnSpanClickListener() { // from class: X.0dUA
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v43, types: [T, java.lang.Object, java.lang.String] */
            @Override // com.ss.android.ugc.aweme.view.CommentTextView.OnSpanClickListener
            public final void onClick(View view, final TextExtraStruct textExtraStruct) throws JSONException, Resources.NotFoundException {
                Integer numValueOf;
                Integer numValueOf2;
                int iIntValue;
                String aid2;
                final float f;
                CommentFeedFragment commentFeedFragment;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Integer num2;
                Activity activity;
                String searchParams;
                Object objOptString;
                String uid;
                String userId;
                String secUid;
                Aweme awemeLIZIZ;
                SimplePromotion promotion;
                String productId;
                String str;
                Integer numValueOf3;
                String userId2;
                String userId3;
                Object objValueOf;
                String cid;
                String secUid2;
                String str2;
                String hashTagName;
                String string;
                String commentTag;
                String simpleName;
                final AbstractC1042020d77 abstractC1042020d77 = this.LIZ;
                String str3 = strLJI;
                if (!C1068710doA.LIZ(abstractC1042020d77.LIZJ, abstractC1042020d77.LIZLLL, 3)) {
                    if (textExtraStruct != null) {
                        numValueOf = Integer.valueOf(textExtraStruct.getType());
                        if (numValueOf != null && numValueOf.intValue() == 14) {
                            abstractC1042020d77.LJFF(textExtraStruct, str3);
                            return;
                        }
                    } else {
                        numValueOf = null;
                    }
                    String str4 = ProfileManager.VERSION;
                    String str5 = "";
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 5) {
                            if (textExtraStruct == null) {
                                return;
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", abstractC1042020d77.LIZIZ(textExtraStruct), "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "onSearchSpanClick", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;)V", "0");
                            AppMonitor appMonitor = AppMonitor.INSTANCE;
                            if (appMonitor.getCurrentActivity() == null) {
                                return;
                            }
                            if (TextUtils.equals(abstractC1042020d77.LIZLLL.getCommentTag(), "homepage_fresh")) {
                                commentTag = C2401111IsM.LIZIZ.LJJIIJZLJL();
                            } else {
                                commentTag = abstractC1042020d77.LIZLLL.getCommentTag();
                            }
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c03161.d9173", Boolean.TRUE);
                            btmItemBuilder.withView(abstractC1042020d77.LIZ);
                            btmSDK.createBtmId(btmItemBuilder.build());
                            String string2 = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", textExtraStruct.getSearchText()).appendQueryParameter("search_from", "comment_named_entity_search").appendQueryParameter("enter_from", commentTag).build().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", commentTag), TuplesKt.to("search_enter_method", "comment_named_entity_search"), TuplesKt.to("search_group_id", abstractC1042020d77.LIZLLL.getGroupId()), TuplesKt.to("search_author_id", abstractC1042020d77.LIZLLL.getAuthorUid())));
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), string2);
                            smartRouteBuildRoute.withParam("last_previous_page", abstractC1042020d77.LIZLLL.getEventType());
                            smartRouteBuildRoute.withParam("group_id", abstractC1042020d77.LIZLLL.getGroupId());
                            smartRouteBuildRoute.withParam("comment_text", str3);
                            smartRouteBuildRoute.withParam("is_entity", ProfileManager.VERSION);
                            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                            smartRouteBuildRoute.withParam("is_anchor", ProfileManager.VERSION);
                            smartRouteBuildRoute.withParam("enter_comment_id", abstractC1042020d77.LIZIZ.getCid());
                            smartRouteBuildRoute.withParam("previous_page", commentTag);
                            Activity currentActivity = appMonitor.getCurrentActivity();
                            if (currentActivity == null || (simpleName = currentActivity.getClass().getSimpleName()) == null) {
                                simpleName = "";
                            }
                            smartRouteBuildRoute.withParam("enter_from_second", simpleName);
                            smartRouteBuildRoute.withParam("comment_word_query_id", textExtraStruct.getSearchQueryId());
                            smartRouteBuildRoute.withParam("entrance_log", json);
                            String str6 = textExtraStruct.searchExtra;
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = "";
                            if (str6 != null) {
                                try {
                                    String strOptString = new JSONObject(str6).optString("qrec_for_search");
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("qrec_for_search", strOptString);
                                    ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
                                    objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.man.com147", "bucliengex", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            smartRouteBuildRoute.withParam("client_engine_extra", (String) objectRef.element);
                            smartRouteBuildRoute.open();
                            abstractC1042020d77.LJ(String.valueOf(textExtraStruct.getType()), string2, textExtraStruct, str3);
                            return;
                        }
                        if (numValueOf.intValue() == 1) {
                            AppMonitor appMonitor2 = AppMonitor.INSTANCE;
                            if (appMonitor2.getCurrentActivity() == null) {
                                return;
                            }
                            Integer numValueOf4 = null;
                            if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZL(null, textExtraStruct)) {
                                str2 = "aweme://topic/detail";
                            } else {
                                str2 = "aweme://challenge/detail/";
                            }
                            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(appMonitor2.getCurrentActivity(), str2);
                            smartRouteBuildRoute2.withParam("aweme_id", abstractC1042020d77.LIZLLL.getGroupId());
                            if (textExtraStruct != null) {
                                hashTagName = textExtraStruct.getHashTagName();
                            } else {
                                hashTagName = null;
                            }
                            smartRouteBuildRoute2.withParam("id", hashTagName);
                            smartRouteBuildRoute2.withParam("extra_challenge_from", abstractC1042020d77.LIZLLL.getCommentTag());
                            smartRouteBuildRoute2.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                            smartRouteBuildRoute2.withParam("extra_challenge_is_hashtag", true);
                            if (textExtraStruct != null) {
                                string = Boolean.valueOf(textExtraStruct.isCommerce()).toString();
                            } else {
                                string = null;
                            }
                            smartRouteBuildRoute2.withParam("is_commerce", string);
                            smartRouteBuildRoute2.open();
                            if (textExtraStruct != null) {
                                numValueOf4 = Integer.valueOf(textExtraStruct.getType());
                            }
                            abstractC1042020d77.LJ(String.valueOf(numValueOf4), str2, textExtraStruct, str3);
                            return;
                        }
                    }
                    String lotteryId = null;
                    String userId4 = null;
                    String aid3 = null;
                    fragmentFindFragmentByTag = null;
                    fragmentFindFragmentByTag = null;
                    Fragment fragmentFindFragmentByTag = null;
                    if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 100)) {
                        AnonymousClass1496 anonymousClass1496LJIILL = C14BS.LIZIZ.LIZLLL().LJIILL();
                        if (anonymousClass1496LJIILL != null && anonymousClass1496LJIILL.LIZIZ()) {
                            InterfaceC1849060y6n xrtcService = IMProxy.get().getXrtcService();
                            if (textExtraStruct != null) {
                                userId4 = textExtraStruct.getUserId();
                                secUid2 = textExtraStruct.getSecUid();
                            } else {
                                secUid2 = null;
                            }
                            xrtcService.LIZIZ(userId4, secUid2, new InterfaceC1849040y6l() { // from class: X.149G
                                @Override // X.InterfaceC1849040y6l
                                public final void LIZ(Throwable throwable) {
                                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                                }

                                @Override // X.InterfaceC1849040y6l
                                public final void LIZIZ(User user) {
                                    String roomId;
                                    Integer functionType;
                                    Long lValueOf;
                                    String userId5;
                                    Long lValueOf2;
                                    String userId6;
                                    if (user == null) {
                                        return;
                                    }
                                    C14BS c14bs = C14BS.LIZIZ;
                                    AnonymousClass1496 anonymousClass1496LJIILL2 = c14bs.LIZLLL().LJIILL();
                                    String secUid3 = null;
                                    Long lSafeToLong = null;
                                    String secUid4 = null;
                                    Long lSafeToLong2 = null;
                                    if (anonymousClass1496LJIILL2 != null) {
                                        roomId = anonymousClass1496LJIILL2.getRoomId();
                                    } else {
                                        roomId = null;
                                    }
                                    AnonymousClass1496 anonymousClass1496LJIILL3 = c14bs.LIZLLL().LJIILL();
                                    if (anonymousClass1496LJIILL3 != null) {
                                        functionType = anonymousClass1496LJIILL3.getFunctionType();
                                    } else {
                                        functionType = null;
                                    }
                                    Fragment fragmentLJIJ = c14bs.LIZLLL().LJIJ();
                                    if (fragmentLJIJ != null) {
                                        AbstractC1042020d77 abstractC1042020d772 = abstractC1042020d77;
                                        TextExtraStruct textExtraStruct2 = textExtraStruct;
                                        if (functionType != null) {
                                            if (functionType.intValue() != 0 && functionType.intValue() != 1) {
                                                if (functionType.intValue() == 2) {
                                                    if (c14bs.LJII().LLLFZ(fragmentLJIJ)) {
                                                        FlsUIService flsUIServiceLIZ = c14bs.LIZ();
                                                        AwemeListPanelParams.TargetUserType targetUserType = AwemeListPanelParams.TargetUserType.Anchor;
                                                        if (roomId != null) {
                                                            lSafeToLong = ExtKt.safeToLong(roomId);
                                                        }
                                                        flsUIServiceLIZ.LJFF(fragmentLJIJ, new AwemeListPanelParams(user, targetUserType, lSafeToLong, AwemeListPanelParams.ShareFeedStatus.WATCHING, null, 0, false, 112));
                                                        return;
                                                    }
                                                    FlsUIService flsUIServiceLIZ2 = c14bs.LIZ();
                                                    abstractC1042020d772.LIZLLL.getCommentTag();
                                                    if (textExtraStruct2 != null && (userId6 = textExtraStruct2.getUserId()) != null) {
                                                        lValueOf2 = Long.valueOf(Long.parseLong(userId6));
                                                    } else {
                                                        lValueOf2 = null;
                                                        if (textExtraStruct2 != null) {
                                                        }
                                                        flsUIServiceLIZ2.LIZ(fragmentLJIJ, lValueOf2, secUid4);
                                                        return;
                                                    }
                                                    secUid4 = textExtraStruct2.getSecUid();
                                                    flsUIServiceLIZ2.LIZ(fragmentLJIJ, lValueOf2, secUid4);
                                                    return;
                                                }
                                                if (functionType.intValue() != 3) {
                                                    return;
                                                }
                                                FlsUIService flsUIServiceLIZ3 = c14bs.LIZ();
                                                AwemeListPanelParams.TargetUserType targetUserType2 = AwemeListPanelParams.TargetUserType.Anchor;
                                                if (roomId != null) {
                                                    lSafeToLong2 = ExtKt.safeToLong(roomId);
                                                }
                                                flsUIServiceLIZ3.LJFF(fragmentLJIJ, new AwemeListPanelParams(user, targetUserType2, lSafeToLong2, AwemeListPanelParams.ShareFeedStatus.WATCHING, null, 0, false, 112));
                                                return;
                                            }
                                            FlsUIService flsUIServiceLIZ4 = c14bs.LIZ();
                                            abstractC1042020d772.LIZLLL.getCommentTag();
                                            if (textExtraStruct2 != null && (userId5 = textExtraStruct2.getUserId()) != null) {
                                                lValueOf = Long.valueOf(Long.parseLong(userId5));
                                            } else {
                                                lValueOf = null;
                                                if (textExtraStruct2 != null) {
                                                }
                                                flsUIServiceLIZ4.LIZ(fragmentLJIJ, lValueOf, secUid3);
                                            }
                                            secUid3 = textExtraStruct2.getSecUid();
                                            flsUIServiceLIZ4.LIZ(fragmentLJIJ, lValueOf, secUid3);
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(abstractC1042020d77.LIZJ);
                        Context context = abstractC1042020d77.LIZ.getContext();
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            activity = null;
                        }
                        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(awemeLIZIZ2, activity);
                        if (searchParamsFromPipeline == null || (searchParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline)) == null) {
                            searchParams = "";
                        }
                        if (TextUtils.isEmpty(searchParams) && (searchParams = abstractC1042020d77.LIZLLL.getSearchParams()) == null) {
                            searchParams = "";
                        }
                        if (AppMonitor.INSTANCE.getCurrentActivity() != null) {
                            try {
                                Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(abstractC1042020d77.LIZJ);
                                if (awemeLIZIZ3 != null && (str = awemeLIZIZ3.extraInfo) != null) {
                                    objOptString = new JSONObject(str).optString("ecom_plant_product_id");
                                } else {
                                    objOptString = null;
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.man.com147", "oatspacl", "org/json/JSONException", ProfileManager.VERSION);
                                FunctoolsKt.LIZIZ(abstractC1042020d77);
                                e2.toString();
                                objOptString = 0;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("pre_group_id", abstractC1042020d77.LIZLLL.getGroupId());
                            CommentRoot<?> commentRoot = abstractC1042020d77.LIZJ;
                            if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (promotion = awemeLIZIZ.getPromotion()) != null && (productId = promotion.getProductId()) != null) {
                                objOptString = productId;
                            }
                            jSONObject2.put("pre_product_id", objOptString);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://user/profile/");
                            User userLIZIZ = abstractC1042020d77.LIZJ.LIZIZ();
                            if (userLIZIZ != null) {
                                uid = userLIZIZ.getUid();
                            } else {
                                uid = null;
                            }
                            smartRouteBuildRoute3.withParam("commment_from_aweme_author_uid", uid);
                            if (textExtraStruct != null) {
                                userId = textExtraStruct.getUserId();
                            } else {
                                userId = null;
                            }
                            smartRouteBuildRoute3.withParam("uid", userId);
                            if (textExtraStruct != null) {
                                secUid = textExtraStruct.getSecUid();
                            } else {
                                secUid = null;
                            }
                            smartRouteBuildRoute3.withParam("sec_uid", secUid);
                            smartRouteBuildRoute3.withParam("enter_from", UGCMonitor.EVENT_COMMENT);
                            smartRouteBuildRoute3.withParam("extra_previous_page", abstractC1042020d77.LIZLLL.getEventType());
                            smartRouteBuildRoute3.withParam("last_previous_page", abstractC1042020d77.LIZLLL.getEventType());
                            smartRouteBuildRoute3.withParam("source_aid", abstractC1042020d77.LIZLLL.getGroupId());
                            smartRouteBuildRoute3.withParam("ecom_extra_param", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            C1IUN c1iun = C1IUN.LIZJ;
                            c1iun.getClass();
                            c1iun.LIZIZ.getClass();
                            smartRouteBuildRoute3.withParam("event_map_json", "");
                            smartRouteBuildRoute3.withParam("search_params", searchParams);
                            smartRouteBuildRoute3.open();
                        }
                        if (textExtraStruct != null) {
                            numValueOf3 = Integer.valueOf(textExtraStruct.getType());
                        } else {
                            numValueOf3 = null;
                        }
                        abstractC1042020d77.LJ(String.valueOf(numValueOf3), "aweme://user/profile/", textExtraStruct, str3);
                        Context context2 = abstractC1042020d77.LIZ.getContext();
                        if (textExtraStruct != null) {
                            userId2 = textExtraStruct.getUserId();
                        } else {
                            userId2 = null;
                        }
                        MobClickHelper.onEvent(context2, "name", "comment_at", userId2, 0L);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", abstractC1042020d77.LIZLLL.getCommentTag());
                        if (textExtraStruct != null) {
                            userId3 = textExtraStruct.getUserId();
                        } else {
                            userId3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("to_user_id", userId3);
                        if (textExtraStruct != null) {
                            objValueOf = Integer.valueOf(textExtraStruct.getUserFollowStatus());
                        } else {
                            objValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
                        eventMapBuilderNewBuilder.appendParam("group_id", abstractC1042020d77.LIZLLL.getGroupId());
                        eventMapBuilderNewBuilder.appendParam("author_id", abstractC1042020d77.LIZLLL.getAuthorUid());
                        Comment comment2 = abstractC1042020d77.LIZIZ;
                        if (comment2 != null) {
                            cid = comment2.getCid();
                        } else {
                            cid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "comment_at");
                        eventMapBuilderNewBuilder.appendParam("search_params", searchParams);
                        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
                        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(abstractC1042020d77.LIZ.getContext(), abstractC1042020d77.LIZLLL.getCommentTag(), abstractC1042020d77.LIZLLL.getGroupId());
                        c1067490dmC.getClass();
                        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
                        VideoCommentPageParam videoCommentPageParam = abstractC1042020d77.LIZLLL;
                        if (videoCommentPageParam != null) {
                            if (videoCommentPageParam.getAwemeType() != -1) {
                                eventMapBuilderNewBuilder.appendParam("aweme_type", videoCommentPageParam.getAwemeType());
                            }
                            if (!TextUtils.isEmpty(videoCommentPageParam.getLogPb())) {
                                eventMapBuilderNewBuilder.appendParam("log_pb", videoCommentPageParam.getLogPb());
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("is_pic_inflow", ProfileManager.VERSION);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "onAtSpanClick", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;)V", "0");
                        Feed0VVManagerUtils.LIZLLL(PAGE.PROFILE);
                        abstractC1042020d77.LIZ("commentfeed_name_tap", true);
                        return;
                    }
                    if (numValueOf == null) {
                        return;
                    }
                    if (numValueOf.intValue() != 9 && numValueOf.intValue() != 10) {
                        if (numValueOf.intValue() == 16) {
                            Context context3 = abstractC1042020d77.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            String eventType = abstractC1042020d77.LIZLLL.getEventType();
                            if (eventType != null) {
                                str5 = eventType;
                            }
                            C1058150dX8.LIZ(context3, textExtraStruct, str5, abstractC1042020d77.LIZLLL.getGroupId());
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("conversation_id", textExtraStruct.getConversationId());
                            pairArr[1] = TuplesKt.to("from_user_id", abstractC1042020d77.LIZLLL.getAuthorUid());
                            Aweme awemeLIZIZ4 = C1052020dNF.LIZIZ(abstractC1042020d77.LIZJ);
                            if (awemeLIZIZ4 != null) {
                                aid3 = awemeLIZIZ4.getAid();
                            }
                            pairArr[2] = TuplesKt.to("group_id", aid3);
                            if (!Intrinsics.areEqual(AccountProxyService.get().userService().getCurUserId(), abstractC1042020d77.LIZLLL.getAuthorUid())) {
                                str4 = "0";
                            }
                            pairArr[3] = TuplesKt.to("is_author", str4);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_with_group_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "com.ss.android.ugc.aweme.comment.manager.CommentTextViewManager", "onSpanClick", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;)V", "0");
                            return;
                        }
                        if (numValueOf.intValue() != 18 || str3 == null) {
                            return;
                        }
                        if (C1068710doA.LIZIZ()) {
                            DuxToast.showText(abstractC1042020d77.LIZ.getContext(), R.string.__res_0x7f110959);
                            return;
                        }
                        String string3 = str3.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString();
                        Aweme awemeLIZIZ5 = C1052020dNF.LIZIZ(abstractC1042020d77.LIZJ);
                        if (awemeLIZIZ5 != null && (num2 = awemeLIZIZ5.duration) != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTimeSpanClickInImage,aid=");
                        Aweme awemeLIZIZ6 = C1052020dNF.LIZIZ(abstractC1042020d77.LIZJ);
                        if (awemeLIZIZ6 != null) {
                            aid2 = awemeLIZIZ6.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb.append(aid2);
                        sb.append(",cid=");
                        sb.append(abstractC1042020d77.LIZIZ.getCid());
                        String strRelease = StringBuilderCache.release(sb);
                        Set<Integer> set = C1042120d7H.LIZ;
                        if (!C1042120d7H.LIZ(Integer.valueOf(iIntValue), string3, strRelease)) {
                            return;
                        }
                        long jLIZIZ = C1042120d7H.LIZIZ(string3, "") * 1000;
                        if (iIntValue == 0) {
                            f = 0.0f;
                        } else {
                            f = (jLIZIZ * 100.0f) / iIntValue;
                        }
                        Context context4 = abstractC1042020d77.LIZ.getContext();
                        if ((context4 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context4) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("comment_feed_page");
                        }
                        if ((fragmentFindFragmentByTag instanceof CommentFeedFragment) && (commentFeedFragment = (CommentFeedFragment) fragmentFindFragmentByTag) != null) {
                            commentFeedFragment.uV(false, false);
                        }
                        TimonTransmit.android_view_View_post(abstractC1042020d77.LIZ, new Runnable() { // from class: X.0d7D
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1052840dOZ commentHostAwemePlayerDelegate = abstractC1042020d77.LIZLLL.getCommentHostAwemePlayerDelegate();
                                if (commentHostAwemePlayerDelegate != null) {
                                    commentHostAwemePlayerDelegate.seek(f);
                                }
                                String eventType2 = abstractC1042020d77.LIZLLL.getEventType();
                                AbstractC1042020d77 abstractC1042020d772 = abstractC1042020d77;
                                C1054680dRX.LJI(abstractC1042020d772.LIZIZ, abstractC1042020d772.LIZJ, eventType2);
                            }
                        });
                        return;
                    }
                    if (textExtraStruct != null) {
                        if (textExtraStruct.getType() == 9) {
                            String str7 = LotteryManager.LIZ;
                            Context context5 = abstractC1042020d77.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            LotteryManager.LIZLLL(context5, abstractC1042020d77.LIZLLL.getGroupId(), 0, textExtraStruct.getLotteryId(), abstractC1042020d77.LIZIZ.getCid(), abstractC1042020d77.LIZLLL.getCommentTag(), abstractC1042020d77.LIZLLL.isLandscape());
                            LotteryManager.LJI(abstractC1042020d77.LIZLLL.getCommentTag(), abstractC1042020d77.LIZLLL.getAuthorUid(), abstractC1042020d77.LIZLLL.getGroupId(), true, false, TextUtils.equals(abstractC1042020d77.LIZLLL.getAuthorUid(), AccountProxyService.userService().getCurUserId()), textExtraStruct.getLotteryId());
                        } else if (textExtraStruct.getType() == 10) {
                            String str8 = LotteryManager.LIZ;
                            Context context6 = abstractC1042020d77.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                            LotteryManager.LIZJ(context6, abstractC1042020d77.LIZLLL.getGroupId(), textExtraStruct.getLotteryId(), abstractC1042020d77.LIZIZ.getCid(), abstractC1042020d77.LIZLLL.getCommentTag(), abstractC1042020d77.LIZLLL.isLandscape());
                            LotteryManager.LJI(abstractC1042020d77.LIZLLL.getCommentTag(), abstractC1042020d77.LIZLLL.getAuthorUid(), abstractC1042020d77.LIZLLL.getGroupId(), false, false, TextUtils.equals(abstractC1042020d77.LIZLLL.getAuthorUid(), AccountProxyService.userService().getCurUserId()), textExtraStruct.getLotteryId());
                        }
                        numValueOf2 = Integer.valueOf(textExtraStruct.getType());
                    } else {
                        numValueOf2 = null;
                    }
                    String strValueOf = String.valueOf(numValueOf2);
                    if (textExtraStruct != null) {
                        lotteryId = textExtraStruct.getLotteryId();
                    }
                    abstractC1042020d77.LJ(strValueOf, lotteryId, textExtraStruct, str3);
                }
            }
        });
        c1041220d5p.LIZ.setSpanShowListener(new InterfaceC1042280d7X() { // from class: X.0d6r
            /* JADX WARN: Removed duplicated region for block: B:58:0x014c  */
            @Override // X.InterfaceC1042280d7X
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.model.TextExtraStruct r17) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 399
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1041860d6r.LIZ(com.ss.android.ugc.aweme.model.TextExtraStruct):void");
            }
        });
        CommentViewHolderParam commentViewHolderParam = c1041220d5p.LIZIZ.getCommentViewHolderParam();
        if (commentViewHolderParam != null) {
            Boolean boolIsFolded = commentViewHolderParam.isFolded();
            if (Intrinsics.areEqual(boolIsFolded, Boolean.TRUE)) {
                aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(c1041220d5p, 330);
            } else if (Intrinsics.areEqual(boolIsFolded, Boolean.FALSE)) {
                aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(c1041220d5p, 331);
            } else {
                aLambdaS855S0100000_24 = null;
            }
            commentViewHolderParam.setOnSpanClick(aLambdaS855S0100000_24);
        }
        final List<TextExtraStruct> textExtraStructList = C1042140d7J.LJIIIZ(c1041220d5p.LIZIZ, true, false, c1041220d5p.LJ, false, c1041220d5p.LIZLLL.getCommentTag(), false, c1041220d5p.LJIIIIZZ);
        ArrayList arrayList = (ArrayList) textExtraStructList;
        Iterator it = arrayList.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 5) {
                ISearchService.LIZ.getClass();
                if (ISearchService.Companion.LIZIZ() == null || c1041220d5p.LIZLLL.isLandscape()) {
                    textExtraStruct.setClickable(false);
                }
                z3 = true;
            }
        }
        if (z3 && !c1041220d5p.LIZLLL.isLandscape()) {
            boolean zLIZLLL = C1041280d5v.LIZLLL(c1041220d5p.LJ);
            C1IUN c1iun = C1IUN.LIZJ;
            Context context = c1041220d5p.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("group_id", c1041220d5p.LIZLLL.getGroupId());
            c1iun.LLJZIJLIL(context, c1041220d5p.LIZ.getText(), textExtraStructList, !zLIZLLL, linkedHashMap);
        }
        Intrinsics.checkNotNullParameter(textExtraStructList, "textExtraStructList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            final TextExtraStruct textExtraStruct2 = (TextExtraStruct) it2.next();
            if (textExtraStruct2.getType() == 14 && StringUtilsKt.isNonNullOrEmpty(textExtraStruct2.getCustomizeRichText())) {
                textExtraStruct2.setCustomSpan(null);
                if (textExtraStruct2.getStart() >= 0) {
                    int end = textExtraStruct2.getEnd();
                    if (strLJI != null) {
                        length2 = strLJI.length();
                    } else {
                        length2 = 0;
                    }
                    if (end <= length2 && textExtraStruct2.getStart() <= textExtraStruct2.getEnd()) {
                        if (strLJI != null) {
                            String customizeRichText = textExtraStruct2.getCustomizeRichText();
                            if (customizeRichText == null) {
                                customizeRichText = "";
                            }
                            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJI, customizeRichText, 0, false, 6, (Object) null);
                        } else {
                            iIndexOf$default = 0;
                        }
                        int length4 = textExtraStruct2.getCustomizeRichText().length() + iIndexOf$default;
                        if (iIndexOf$default >= 0) {
                            if (strLJI != null) {
                                length3 = strLJI.length();
                            } else {
                                length3 = 0;
                            }
                            if (length4 <= length3 && iIndexOf$default <= length4) {
                                if (strLJI == null || (charSequenceSubSequence2 = strLJI.subSequence(textExtraStruct2.getStart(), textExtraStruct2.getEnd())) == null) {
                                    charSequenceSubSequence2 = "";
                                }
                                if (!Intrinsics.areEqual(charSequenceSubSequence2, textExtraStruct2.getCustomizeRichText())) {
                                    textExtraStruct2.setStart(iIndexOf$default);
                                    textExtraStruct2.setEnd(length4);
                                }
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                if (C1041280d5v.LIZLLL(c1041220d5p.LJ)) {
                                    customizeIconUrlLight = textExtraStruct2.getCustomizeIconUrlDark();
                                } else {
                                    customizeIconUrlLight = textExtraStruct2.getCustomizeIconUrlLight();
                                }
                                if (textExtraStruct2.getCustomizeCanHideIcon()) {
                                    textExtraStruct2.setCustomSpan(new ClickableSpan() { // from class: X.0d7A
                                        @Override // android.text.style.ClickableSpan
                                        public final void onClick(View widget) {
                                            Intrinsics.checkNotNullParameter(widget, "widget");
                                            this.a.LJFF(textExtraStruct2, strLJI);
                                        }

                                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                        public final void updateDrawState(TextPaint ds) {
                                            Intrinsics.checkNotNullParameter(ds, "ds");
                                            ds.setColor(this.a.LIZLLL(textExtraStruct2));
                                        }
                                    });
                                    c1041220d5p.LIZ.setOutSetSpanColor(c1041220d5p.LIZLLL(textExtraStruct2));
                                } else if (customizeIconUrlLight != null && customizeIconUrlLight.length() != 0) {
                                    String imageFilePath = FrescoHelper.getImageFilePath(customizeIconUrlLight);
                                    if (imageFilePath != null && imageFilePath.length() != 0) {
                                        String imageFilePath2 = FrescoHelper.getImageFilePath(customizeIconUrlLight);
                                        Intrinsics.checkNotNullExpressionValue(imageFilePath2, "getImageFilePath(...)");
                                        c1041220d5p.LJIIIIZZ(C2293861Ejl.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath2)), textExtraStruct2);
                                    } else {
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(customizeIconUrlLight);
                                        lightenImageRequestBuilderLoad.with(c1041220d5p.LIZ.getContext());
                                        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0d71
                                            /* JADX WARN: Type inference failed for: r0v0, types: [T, android.graphics.drawable.Drawable] */
                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onCompleted(Bitmap bitmap) {
                                                objectRef.element = C2293861Ejl.LIZ(bitmap);
                                                c1041220d5p.LJIIIIZZ(objectRef.element, textExtraStruct2);
                                                CommentTextView commentTextView3 = c1041220d5p.LIZ;
                                                List<TextExtraStruct> list = textExtraStructList;
                                                CommentDependService.Companion.getClass();
                                                commentTextView3.setTextExtraList(list, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
                                            }

                                            /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.drawable.Drawable] */
                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onFailed(Throwable th) {
                                                objectRef.element = ContextCompat.getDrawable(c1041220d5p.LIZ.getContext(), R.drawable.__res_0x7f082d65);
                                                c1041220d5p.LJIIIIZZ(objectRef.element, textExtraStruct2);
                                            }
                                        });
                                    }
                                } else {
                                    c1041220d5p.LJIIIIZZ(ContextCompat.getDrawable(c1041220d5p.LIZ.getContext(), R.drawable.__res_0x7f082d65), textExtraStruct2);
                                }
                                String customizeRichText2 = textExtraStruct2.getCustomizeRichText();
                                Intrinsics.checkNotNullExpressionValue(customizeRichText2, "getCustomizeRichText(...)");
                                linkedHashSet.add(customizeRichText2);
                            }
                        }
                        textExtraStruct2.setClickable(false);
                    }
                }
                textExtraStruct2.setClickable(false);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            TextExtraStruct textExtraStruct3 = (TextExtraStruct) it3.next();
            if (textExtraStruct3.getType() == 18) {
                textExtraStruct3.setCustomSpan(null);
                textExtraStruct3.setClickable(false);
                if (textExtraStruct3.getStart() >= 0) {
                    int end2 = textExtraStruct3.getEnd();
                    if (strLJI != null) {
                        length = strLJI.length();
                    } else {
                        length = 0;
                    }
                    if (end2 <= length && textExtraStruct3.getStart() <= textExtraStruct3.getEnd()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setTimeCommentSpan,aid=");
                        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(c1041220d5p.LIZJ);
                        if (awemeLIZIZ != null) {
                            aid = awemeLIZIZ.getAid();
                        } else {
                            aid = null;
                        }
                        sb.append(aid);
                        sb.append(",cid=");
                        sb.append(c1041220d5p.LIZIZ.getCid());
                        String strRelease = StringBuilderCache.release(sb);
                        Set<Integer> set = C1042120d7H.LIZ;
                        if (strLJI != null) {
                            charSequenceSubSequence = strLJI.subSequence(textExtraStruct3.getStart(), textExtraStruct3.getEnd());
                        } else {
                            charSequenceSubSequence = null;
                        }
                        String strValueOf = String.valueOf(charSequenceSubSequence);
                        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(c1041220d5p.LIZJ);
                        if (awemeLIZIZ2 != null) {
                            num = awemeLIZIZ2.duration;
                        } else {
                            num = null;
                        }
                        if (C1042120d7H.LIZ(num, strValueOf, strRelease)) {
                            Boolean boolValueOf = Boolean.valueOf(c1041220d5p.LIZLLL.getCanShowTimeComment());
                            Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(c1041220d5p.LIZJ);
                            if (TimeCommentExp.LIZ() && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && awemeLIZIZ3 != null && C1042120d7H.LIZ.contains(Integer.valueOf(awemeLIZIZ3.getAwemeType())) && !C1044620dBJ.LJJJ(awemeLIZIZ3) && !awemeLIZIZ3.isStory()) {
                                textExtraStruct3.setClickable(true);
                                Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1041220d5p.LIZ.getContext(), R.color.Secondary));
                                if (((Number) TimeCommentExp.LIZ.getValue()).intValue() == 2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                textExtraStruct3.setCustomSpan(new C1042130d7I(numValueOf, z2));
                            }
                        }
                    }
                }
            }
        }
        CommentTextView commentTextView3 = c1041220d5p.LIZ;
        CommentDependService.Companion.getClass();
        commentTextView3.setTextExtraList(textExtraStructList, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()));
    }

    public final void LIZ(String str, boolean z) {
        C1041840d6p.LIZ(new C1041850d6q(str, C0O3W.LIZ(this.LIZ), this.LIZJ, this.LIZIZ, z, 96), null);
    }

    public final void LJFF(TextExtraStruct textExtraStruct, String str) {
        if (textExtraStruct == null) {
            return;
        }
        String link = textExtraStruct.getLink();
        SmartRouter.buildRoute(this.LIZ.getContext(), link).open();
        LJ(String.valueOf(textExtraStruct.getType()), link, textExtraStruct, str);
    }

    public final void LJIIIIZZ(Drawable drawable, TextExtraStruct textExtraStruct) {
        Drawable drawableMutate;
        int customizeIconVerticalPosition;
        String customizeIconUrlLight;
        String customizeIconUrlDark;
        Intrinsics.checkNotNullParameter(textExtraStruct, "textExtraStruct");
        if (drawable != null) {
            drawable.setBounds(0, 0, LIZJ(textExtraStruct), LIZJ(textExtraStruct));
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        int customizeIconHorizontalPosition = 1;
        if (drawableMutate != null) {
            C1041220d5p c1041220d5p = (C1041220d5p) this;
            if (C1041280d5v.LIZLLL(c1041220d5p.LJ) && ((customizeIconUrlDark = textExtraStruct.getCustomizeIconUrlDark()) == null || customizeIconUrlDark.length() == 0)) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.Secondary));
            } else if (C1041280d5v.LIZLLL(c1041220d5p.LJ) && ((customizeIconUrlLight = textExtraStruct.getCustomizeIconUrlLight()) == null || customizeIconUrlLight.length() == 0)) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f0601f4));
            }
        }
        C1110204Ft c1110204Ft = new C1110204Ft(drawableMutate, LIZLLL(textExtraStruct));
        if (Integer.valueOf(textExtraStruct.getCustomizeIconVerticalPosition()) != null && textExtraStruct.getCustomizeIconVerticalPosition() != 0) {
            customizeIconVerticalPosition = textExtraStruct.getCustomizeIconVerticalPosition();
        } else {
            customizeIconVerticalPosition = 1;
        }
        c1110204Ft.d = customizeIconVerticalPosition;
        if (Boolean.valueOf(textExtraStruct.getCustomizeCanHideIcon()) != null) {
            textExtraStruct.getCustomizeCanHideIcon();
        }
        if (Integer.valueOf(textExtraStruct.getCustomizeIconHorizontalPosition()) != null && textExtraStruct.getCustomizeIconHorizontalPosition() != 0) {
            customizeIconHorizontalPosition = textExtraStruct.getCustomizeIconHorizontalPosition();
        }
        c1110204Ft.e = customizeIconHorizontalPosition;
        textExtraStruct.setCustomSpan(c1110204Ft);
    }

    public AbstractC1042020d77(ScrollableCommentTextView view, Comment comment, CommentRoot commentRoot, VideoCommentPageParam pageParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentRoot, "commentRoot");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.LIZ = view;
        this.LIZIZ = comment;
        this.LIZJ = commentRoot;
        this.LIZLLL = pageParams;
        view.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(15.0f, UGCMonitor.EVENT_COMMENT));
        view.setSpanSize(LargeFontModeService.LIZ().getSpecialPxSize(15.0f, UGCMonitor.EVENT_COMMENT));
        view.setBreakStrategy(0);
        view.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060095));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r11, java.lang.String r12, com.ss.android.ugc.aweme.model.TextExtraStruct r13, java.lang.String r14) {
        /*
            r10 = this;
            r3 = 0
            if (r13 == 0) goto L5c
            int r2 = r13.getStart()
            int r1 = r13.getEnd()
        Lb:
            if (r2 < 0) goto L59
            if (r2 < r1) goto L59
            r4 = r14
            if (r4 == 0) goto L57
            int r0 = r4.length()
        L16:
            if (r1 > r0) goto L59
            if (r4 == 0) goto L55
            int r0 = r4.length()
        L1e:
            if (r2 > r0) goto L59
            if (r4 == 0) goto L53
            java.lang.CharSequence r0 = r4.subSequence(r2, r1)
        L26:
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L2a:
            if (r13 == 0) goto L30
            int r3 = r13.getSubtype()
        L30:
            X.0dIG r1 = new X.0dIG
            java.lang.String r3 = java.lang.String.valueOf(r3)
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r10.LIZLLL
            java.lang.String r6 = r0.getGroupId()
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r10.LIZLLL
            java.lang.String r7 = r0.getAuthorUid()
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r10.LIZLLL
            java.lang.String r8 = r0.getCommentTag()
            com.ss.android.ugc.aweme.comment.model.Comment r9 = r10.LIZIZ
            r4 = r12
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            X.C1048920dIF.LIZLLL(r1)
            return
        L53:
            r0 = 0
            goto L26
        L55:
            r0 = 0
            goto L1e
        L57:
            r0 = 0
            goto L16
        L59:
            java.lang.String r5 = ""
            goto L2a
        L5c:
            r2 = 0
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1042020d77.LJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.model.TextExtraStruct, java.lang.String):void");
    }
}
