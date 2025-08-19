package Y;

import X.C0WV8;
import X.C0XNL;
import X.C1031020cpN;
import X.C1031040cpP;
import X.C1067770dme;
import X.C1076740e17;
import X.C1076760e19;
import X.C1076810e1E;
import X.C1339250kqW;
import X.C21578819Qh;
import X.C2264081Dcp;
import X.C968260bC9;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.misc.LRUCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS7S1300000_24 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    public static final void onClick$0(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        ((AckDeleteConfirmDialog) aCListenerS7S1300000_24.l1).lambda$onCreate$0((IExternalService) aCListenerS7S1300000_24.l2, aCListenerS7S1300000_24.s0, (TextView) aCListenerS7S1300000_24.l3, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S1300000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1300000_24.class.getName());
            LIZ$0(aCListenerS7S1300000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S1300000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1300000_24.class.getName());
            LIZ$1(aCListenerS7S1300000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S1300000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1300000_24.class.getName());
            LIZ$2(aCListenerS7S1300000_24, view);
        }
    }

    public static void LIZ$1(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        String string;
        EditAwemeBarInfo editAwemeBarInfo;
        String simpleName;
        EditAwemeBarInfo editAwemeBarInfo2;
        IAVPublishService iAVPublishServicePublishService;
        ScheduledPublishBottomView scheduledPublishBottomView = (ScheduledPublishBottomView) aCListenerS7S1300000_24.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS7S1300000_24.l2;
        String str = aCListenerS7S1300000_24.s0;
        DuxBasicPanel duxBasicPanel = (DuxBasicPanel) aCListenerS7S1300000_24.l3;
        AwemeStatus status = scheduledPublishBottomView.a.getStatus();
        if (status != null && (editAwemeBarInfo2 = status.awemeEditInfo) != null && editAwemeBarInfo2.buttonStatus == 0) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && scheduledPublishBottomView.a != null) {
                String str2 = "";
                VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder("");
                builder.shootWay("reedit");
                builder.enterFrom("personal_homepage_scheduled_video_popup");
                VideoPublishConfig videoPublishConfigBuild = builder.build();
                Activity activityLIZ = C0WV8.LIZ(fragmentActivity);
                if (activityLIZ != null) {
                    iAVPublishServicePublishService.startEditAwemePublishPage(activityLIZ, videoPublishConfigBuild, scheduledPublishBottomView.a);
                    duxBasicPanel.dismissAllowingStateLoss();
                    String aid = scheduledPublishBottomView.a.getAid();
                    if (aid != null) {
                        str2 = aid;
                    }
                    C2264081Dcp.LIZIZ(str2, str, "modify");
                }
            }
        } else {
            AwemeStatus status2 = scheduledPublishBottomView.a.getStatus();
            if (status2 == null || (editAwemeBarInfo = status2.awemeEditInfo) == null || (string = editAwemeBarInfo.buttonToast) == null) {
                string = fragmentActivity.getString(R.string.__res_0x7f1177b4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DmtToast.makeNeutralToast(fragmentActivity, string).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S1300000_24.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView$showReviewInfoPanel$3", "com_ss_android_ugc_aweme_ml_video_creation_impl_scheduledpublish_ScheduledPublishBottomView$showReviewInfoPanel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        String strLJII;
        String strLIZJ;
        String strLJIIIIZZ;
        String strLIZJ2;
        String strLIZJ3;
        String strLIZJ4;
        String strLJIIIIZZ2;
        String strLJII2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S1300000_24.l1)) {
            C1031040cpP c1031040cpP = (C1031040cpP) aCListenerS7S1300000_24.l2;
            if (c1031040cpP != null) {
                strLJII = c1031040cpP.LJII();
            } else {
                strLJII = null;
            }
            String str = "";
            if (!TextUtils.isEmpty(strLJII)) {
                C1031040cpP c1031040cpP2 = (C1031040cpP) aCListenerS7S1300000_24.l2;
                if (c1031040cpP2 != null) {
                    strLJII2 = c1031040cpP2.LJII();
                } else {
                    strLJII2 = null;
                }
                SmartRouter.buildRoute(((C1031020cpN) aCListenerS7S1300000_24.l3).itemView.getContext(), Uri.parse(strLJII2).buildUpon().appendQueryParameter("from", "collection_ysz_list").appendQueryParameter("previous_page", aCListenerS7S1300000_24.s0).toString()).open();
            } else {
                String strLIZIZ = C1339250kqW.LIZIZ();
                C1031040cpP c1031040cpP3 = ((C1031020cpN) aCListenerS7S1300000_24.l3).k;
                if (c1031040cpP3 == null || (strLIZJ = c1031040cpP3.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C1339250kqW.LIZLLL(strLIZIZ, strLIZJ, "collection_ysz_list");
            }
            C1031040cpP c1031040cpP4 = (C1031040cpP) aCListenerS7S1300000_24.l2;
            if (c1031040cpP4 != null) {
                strLJIIIIZZ = c1031040cpP4.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                C1031040cpP c1031040cpP5 = ((C1031020cpN) aCListenerS7S1300000_24.l3).k;
                if (c1031040cpP5 == null || (strLIZJ4 = c1031040cpP5.LIZJ()) == null) {
                    strLIZJ4 = "";
                }
                C1031040cpP c1031040cpP6 = (C1031040cpP) aCListenerS7S1300000_24.l2;
                if (c1031040cpP6 != null) {
                    strLJIIIIZZ2 = c1031040cpP6.LJIIIIZZ();
                } else {
                    strLJIIIIZZ2 = null;
                }
                C1067770dme.LIZLLL(strLIZJ4, "collection_yingshizong", strLJIIIIZZ2, "ysz_movie_cell_click");
            } else {
                C1031040cpP c1031040cpP7 = ((C1031020cpN) aCListenerS7S1300000_24.l3).k;
                if (c1031040cpP7 == null || (strLIZJ2 = c1031040cpP7.LIZJ()) == null) {
                    strLIZJ2 = "";
                }
                C1067770dme.LIZLLL(strLIZJ2, "favorite_page", "entertainment", null);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "favorite_page");
            C1031040cpP c1031040cpP8 = ((C1031020cpN) aCListenerS7S1300000_24.l3).k;
            if (c1031040cpP8 != null && (strLIZJ3 = c1031040cpP8.LIZJ()) != null) {
                str = strLIZJ3;
            }
            eventMapBuilderNewBuilder.appendParam("entertainment_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_entertainment_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam(((C1031020cpN) aCListenerS7S1300000_24.l3).h2());
            eventMapBuilder.appendParam("area", "card");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_ip_cell_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S1300000_24.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolder$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S1300000_24 aCListenerS7S1300000_24, View view) {
        String aid;
        String aid2;
        String strLJFF;
        String strLIZLLL;
        aCListenerS7S1300000_24.getClass();
        C1076740e17 c1076740e17 = C1076740e17.LIZ;
        Intrinsics.checkNotNull(view);
        c1076740e17.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c88666.d4997", Boolean.TRUE);
        btmItemBuilder.withView(view);
        btmSDK.createBtmId(btmItemBuilder.build());
        Aweme aweme = (Aweme) aCListenerS7S1300000_24.l1;
        String str = aCListenerS7S1300000_24.s0;
        LRUCache<String, RelatedSearchViewStruct> lRUCache = C968260bC9.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme2 = (Aweme) aCListenerS7S1300000_24.l1;
        String simpleName = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('_');
        sb.append(aCListenerS7S1300000_24.s0);
        C1076740e17.LJI(lRUCache.get(StringBuilderCache.release(sb)), aweme, str, null, null);
        StringBuilder sb2 = StringBuilderCache.get();
        Aweme aweme3 = (Aweme) aCListenerS7S1300000_24.l1;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        sb2.append(aid2);
        sb2.append('_');
        sb2.append(aCListenerS7S1300000_24.s0);
        RelatedSearchViewStruct relatedSearchViewStruct = lRUCache.get(StringBuilderCache.release(sb2));
        if (relatedSearchViewStruct != null) {
            Aweme aweme4 = (Aweme) aCListenerS7S1300000_24.l1;
            String str2 = aCListenerS7S1300000_24.s0;
            int iLJIL = relatedSearchViewStruct.LJIL();
            HashMap mapLIZLLL = C1076740e17.LIZLLL(relatedSearchViewStruct.LJII());
            C1076760e19.LIZJ(mapLIZLLL, relatedSearchViewStruct);
            C1076760e19.LJFF((Aweme) aCListenerS7S1300000_24.l1, mapLIZLLL);
            C1076760e19.LIZLLL(aCListenerS7S1300000_24.s0, mapLIZLLL);
            C1076760e19.LJ((VideoCommentPageParam) aCListenerS7S1300000_24.l2, (Aweme) aCListenerS7S1300000_24.l1, mapLIZLLL);
            C1076760e19.LIZ((ViewGroup) aCListenerS7S1300000_24.l3, relatedSearchViewStruct.LIZIZ(), mapLIZLLL);
            C21578819Qh c21578819QhLJFF = C1076740e17.LJFF(relatedSearchViewStruct.LJII());
            if (c21578819QhLJFF != null) {
                strLJFF = c21578819QhLJFF.LJFF();
            } else {
                strLJFF = null;
            }
            C1076760e19.LIZIZ(strLJFF, mapLIZLLL);
            C21578819Qh c21578819QhLJFF2 = C1076740e17.LJFF(relatedSearchViewStruct.LJII());
            if (c21578819QhLJFF2 != null) {
                strLIZLLL = c21578819QhLJFF2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C1076760e19.LJI(strLIZLLL, mapLIZLLL);
            C1076810e1E.LJFF(aweme4, relatedSearchViewStruct, str2, iLJIL, mapLIZLLL, (ViewGroup) aCListenerS7S1300000_24.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS7S1300000_24.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com4.uti.CommentRelatedSearchHelper$buildCommentRsViewByStruct$3", "com_ss_android_ugc_aweme_search_comment_util_CommentRelatedSearchHelper$buildCommentRsViewByStruct$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S1300000_24(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
