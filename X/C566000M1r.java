package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0M1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566000M1r {
    public final View LIZ;
    public final Function2<String, HashMap<String, String>, Unit> LIZIZ;
    public final Context LIZJ;
    public DuxTextView LIZLLL;
    public DuxTextView LJ;
    public View LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C566000M1r(View itemView, Function2<? super String, ? super HashMap<String, String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = function2;
        this.LIZJ = itemView.getContext();
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt8);
        duxTextView.getPaint().setFakeBoldText(true);
        this.LIZLLL = duxTextView;
        this.LJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt6);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt7);
    }

    public final void LIZIZ(HotSearchCommentParam hotSearchCommentParam, boolean z) {
        Integer voteStyle;
        if (hotSearchCommentParam != null && (voteStyle = hotSearchCommentParam.getVoteStyle()) != null && voteStyle.intValue() != 0 && z) {
            DuxTextView duxTextView = this.LIZLLL;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060156));
            }
            DuxTextView duxTextView2 = this.LJ;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060156));
            }
            View view = this.LJFF;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f082552);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.LIZLLL;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060198));
        }
        DuxTextView duxTextView4 = this.LJ;
        if (duxTextView4 != null) {
            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ, R.color.__res_0x7f060198));
        }
        View view2 = this.LJFF;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundResource(R.drawable.__res_0x7f082551);
    }

    public final void LIZ(HotFlowCardItem item, HotSearchCommentParam hotSearchCommentParam, HashMap<String, String> map, final Map<String, String> map2) {
        String uid;
        String voteTag;
        Aweme aweme;
        final Aweme aweme2;
        final boolean z;
        String str;
        Comment comment;
        User user;
        Intrinsics.checkNotNullParameter(item, "item");
        ViewUtils.LJIILIIL(this.LJFF, 0);
        String curUserId = AccountProxyService.userService().getCurUserId();
        HotFlowCardInfoStruct data = item.getData();
        String string = null;
        if (data != null && (comment = data.getComment()) != null && (user = comment.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(curUserId, uid) && hotSearchCommentParam != null) {
            voteTag = hotSearchCommentParam.getVoteTag();
        } else {
            voteTag = null;
        }
        if ((voteTag != null && voteTag.length() != 0) || (map != null && (voteTag = map.get(uid)) != null)) {
            LIZIZ(hotSearchCommentParam, true);
            DuxTextView duxTextView = this.LIZLLL;
            if (duxTextView != null) {
                duxTextView.setText(this.LIZJ.getString(R.string.__res_0x7f1139ec));
            }
            DuxTextView duxTextView2 = this.LJ;
            if (duxTextView2 != null) {
                duxTextView2.setText(voteTag);
            }
            View view = this.LJFF;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04gr
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1205404gr.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1205404gr viewOnClickListenerC1205404gr, View view2) {
                        String simpleName;
                        viewOnClickListenerC1205404gr.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1205404gr.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.BottomComponent$bindVote$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_BottomComponent$bindVote$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            }
            return;
        }
        HotFlowCardInfoStruct data2 = item.getData();
        if (data2 != null && (aweme = data2.getAweme()) != null && StringExtKt.isNotNullOrEmpty(aweme.getAid())) {
            LIZIZ(hotSearchCommentParam, false);
            HotFlowCardInfoStruct data3 = item.getData();
            if (data3 != null && (aweme2 = data3.getAweme()) != null) {
                if (aweme2.getAwemeType() != 68 && aweme2.getAwemeType() != 56) {
                    z = false;
                } else {
                    z = true;
                }
                DuxTextView duxTextView3 = this.LIZLLL;
                if (duxTextView3 != null) {
                    Context context = this.LIZJ;
                    Object[] objArr = new Object[1];
                    if (z) {
                        str = "图文";
                    } else {
                        str = "视频";
                    }
                    objArr[0] = str;
                    duxTextView3.setText(context.getString(R.string.__res_0x7f1139ee, objArr));
                }
                DuxTextView duxTextView4 = this.LJ;
                if (duxTextView4 != null) {
                    String desc = aweme2.getDesc();
                    if (desc != null && desc.length() != 0) {
                        String desc2 = aweme2.getDesc();
                        if (desc2 != null) {
                            string = StringsKt__StringsJVMKt.replace$default(desc2, "\n", "", false, 4, (Object) null);
                        }
                    } else {
                        Context context2 = this.LIZJ;
                        Object[] objArr2 = new Object[1];
                        User author = aweme2.getAuthor();
                        if (author != null) {
                            string = author.getNickname();
                        }
                        objArr2[0] = string;
                        string = context2.getString(R.string.__res_0x7f1139f6, objArr2);
                    }
                    duxTextView4.setText(string);
                }
                final View view2 = this.LJFF;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.0M1q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ViewEventTracker.onViewClick(view3);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view3);
                            } else {
                                OperateMonitor.onClick(view3, ViewOnClickListenerC565990M1q.class.getName());
                                LIZ(this, view3);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC565990M1q viewOnClickListenerC565990M1q, View view3) {
                            String simpleName;
                            String str2;
                            Function2<String, HashMap<String, String>, Unit> function2;
                            String str3;
                            if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                                DetailFeedParam detailFeedParam = new DetailFeedParam();
                                Map map3 = map2;
                                if (map3 == null || (str2 = (String) map3.get("enter_from")) == null) {
                                    str2 = "general_search";
                                }
                                detailFeedParam.setEnterFrom(str2);
                                detailFeedParam.setAid(aweme2.getAid());
                                Map<? extends String, ? extends String> map4 = map2;
                                if (map4 != null) {
                                    HashMap<String, String> map5 = new HashMap<>();
                                    map5.putAll(map4);
                                    map5.put("is_fullscreen", ProfileManager.VERSION);
                                    if (!z) {
                                        str3 = "discussion_forum_subpage_video";
                                    } else {
                                        str3 = "discussion_forum_subpage_album";
                                    }
                                    map5.put("list_result_type", str3);
                                    detailFeedParam.logExtra = map5;
                                }
                                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                                Context context3 = this.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(context3, "access$getContext$p(...)");
                                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context3);
                                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                                detailFeedRouterBuildRoute.open();
                                if (!z && (function2 = this.LIZIZ) != null) {
                                    HashMap<String, String> map6 = new HashMap<>();
                                    map6.put("list_result_type", "discussion_forum_subpage_video");
                                    function2.invoke("feed_enter", map6);
                                }
                                Function2<String, HashMap<String, String>, Unit> function22 = this.LIZIZ;
                                if (function22 != null) {
                                    HashMap<String, String> map7 = new HashMap<>();
                                    map7.put("click_target", "click_video");
                                    function22.invoke("hotspot_discussion_item_click", map7);
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC565990M1q.toString());
                                    sb.append(',');
                                    if (view3 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view3.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.BottomComponent$bindVideo$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_BottomComponent$bindVideo$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        ViewUtils.LJIILIIL(this.LJFF, 8);
    }
}
