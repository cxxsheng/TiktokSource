package Y;

import X.C0XNL;
import X.C10EW;
import X.C1289590jYQ;
import X.C1298460jmj;
import X.C1305870jyg;
import X.C1308410k2m;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1316590kFy;
import X.C1316600kFz;
import X.C1316760kGF;
import X.C1325190kTq;
import X.C1325200kTr;
import X.C1325320kU3;
import X.C1326520kVz;
import X.C1337370knU;
import X.C1339190kqQ;
import X.C19253910Ec;
import X.C19893212lj;
import X.C1EAQ;
import X.C2160908Rw;
import X.C2262431DaA;
import X.C562600LvD;
import X.InterfaceC632602Sb;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.share.BookShareToDailyDialog;
import com.bytedance.ies.ugc.aweme.book.book.share.ShareTemplateView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartBottomUIModule;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartListPanel;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoPresenter;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2.TeenRecommendC2Card;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public class ACListenerS28S0300000_28 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$0(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$1(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$2(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$2(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$3(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$3(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$4(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$4(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$5(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$5(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$6(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$6(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$7(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$7(aCListenerS28S0300000_28, view);
        }
    }

    public static final void onClick$8(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS28S0300000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0300000_28.class.getName());
            LIZ$8(aCListenerS28S0300000_28, view);
        }
    }

    public static void LIZ$2(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        C1316590kFy c1316590kFyLIZ;
        Long lValueOf;
        String strLIZJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS28S0300000_28.l0)) {
            AntiAddictionNoticeComponent.a.getClass();
            C1316590kFy c1316590kFy = AntiAddictionNoticeComponent.h.LIZLLL;
            if (c1316590kFy != null) {
                c1316590kFyLIZ = C1316590kFy.LIZ(c1316590kFy);
            } else {
                c1316590kFyLIZ = null;
            }
            C1316600kFz.LIZ = c1316590kFyLIZ;
            Platform.LIZ.getClass();
            C1316600kFz.LIZIZ = System.currentTimeMillis();
            C1316600kFz.LIZJ = C1316600kFz.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【睡觉提醒-稍后提醒】用户点击，sessionTs:");
            C1316590kFy c1316590kFy2 = C1316600kFz.LIZ;
            if (c1316590kFy2 != null) {
                lValueOf = Long.valueOf(c1316590kFy2.LIZLLL());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", recordTs:");
            sb.append(C1316600kFz.LIZIZ);
            sb.append(", interval:");
            sb.append(C1316600kFz.LIZJ);
            sb.append(", tag:");
            C1316590kFy c1316590kFy3 = C1316600kFz.LIZ;
            if (c1316590kFy3 != null) {
                strLIZJ = c1316590kFy3.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb.append(strLIZJ);
            ALog.i("SleepRemindLaterManager", StringBuilderCache.release(sb));
            C2160908Rw c2160908Rw = ((BaseUserMaskLayout) aCListenerS28S0300000_28.l1).r;
            if (c2160908Rw != null) {
                c2160908Rw.LIZJ((C1316760kGF) aCListenerS28S0300000_28.l2, C1316600kFz.LIZ());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.BaseUserMaskLayout$initOperateView$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_mask_user_BaseUserMaskLayout$initOperateView$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$4(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        Music music;
        Integer num;
        C1339190kqQ c1339190kqQ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS28S0300000_28.l0) && (music = ((C1339190kqQ) aCListenerS28S0300000_28.l1).LIZ) != null) {
            MusicChartBottomUIModule musicChartBottomUIModule = (MusicChartBottomUIModule) aCListenerS28S0300000_28.l2;
            IDetailFeedContext<PARAM> iDetailFeedContext = musicChartBottomUIModule.a;
            Aweme aweme = (Aweme) musicChartBottomUIModule.d.j.getValue();
            if (aweme != null) {
                FragmentActivity activity = iDetailFeedContext.getActivity();
                FeedParam feedParamLJJIL = iDetailFeedContext.LJJIL();
                LinkedHashMap linkedHashMap = (LinkedHashMap) musicChartBottomUIModule.d.d.getValue();
                if (linkedHashMap != null && (c1339190kqQ = (C1339190kqQ) linkedHashMap.get(String.valueOf(music.getId()))) != null) {
                    num = c1339190kqQ.LIZJ;
                } else {
                    num = null;
                }
                C1337370knU.LIZ(activity, aweme, music, feedParamLJJIL, num, musicChartBottomUIModule.d.Yk1(), false, null, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mu.cha63.MusicChartBottomUIModule$observeLiveData$1$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartBottomUIModule$observeLiveData$1$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        String templateId;
        String str;
        String enterMethod;
        String enterFrom;
        String fromGroupId;
        String fromAuthorId;
        String bookId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS28S0300000_28.l0)) {
            BookShareToDailyDialog bookShareToDailyDialog = (BookShareToDailyDialog) aCListenerS28S0300000_28.l1;
            if (!bookShareToDailyDialog.isPicFinish) {
                DmtToast.makeNeutralToast(bookShareToDailyDialog.getContext(), R.string.__res_0x7f11503b).show();
            } else {
                bookShareToDailyDialog.gotoPublish((ShareTemplateView) aCListenerS28S0300000_28.l2);
                BookShareToDailyDialog bookShareToDailyDialog2 = (BookShareToDailyDialog) aCListenerS28S0300000_28.l1;
                BookDetailParams bookDetailParams = bookShareToDailyDialog2.shareParam.LIZJ;
                ShareTemplateView shareTemplateView = bookShareToDailyDialog2.mShareTemplate;
                if (shareTemplateView != null) {
                    templateId = shareTemplateView.getTemplateId();
                } else {
                    templateId = null;
                }
                String str2 = "book_detail_comment";
                if (((BookShareToDailyDialog) aCListenerS28S0300000_28.l1).shareParam.LJFF instanceof C19253910Ec) {
                    str = "book_detail_comment";
                } else {
                    str = "book_detail";
                    str2 = "book_detail_share";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (bookDetailParams != null) {
                    enterMethod = bookDetailParams.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                if (bookDetailParams != null) {
                    enterFrom = bookDetailParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom);
                if (bookDetailParams != null) {
                    fromGroupId = bookDetailParams.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
                if (bookDetailParams != null) {
                    fromAuthorId = bookDetailParams.getFromAuthorId();
                } else {
                    fromAuthorId = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_author_id", fromAuthorId);
                if (bookDetailParams != null) {
                    bookId = bookDetailParams.getBookId();
                } else {
                    bookId = null;
                }
                eventMapBuilderNewBuilder.appendParam("book_id", bookId);
                eventMapBuilderNewBuilder.appendParam("template_id", templateId);
                eventMapBuilderNewBuilder.appendParam("shoot_way", str2);
                C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_dairy_next_step", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "shareDairyNextClick", "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/share/BookShareEnterFrom;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.sha.BookShareToDailyDialog$initView$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        String simpleName;
        InterfaceC632602Sb interfaceC632602Sb = (InterfaceC632602Sb) aCListenerS28S0300000_28.l0;
        if (interfaceC632602Sb != null) {
            Intrinsics.checkNotNull(view);
            Aweme aweme = (Aweme) aCListenerS28S0300000_28.l1;
            Intrinsics.checkNotNull(aweme);
            C2262431DaA c2262431DaA = (C2262431DaA) aCListenerS28S0300000_28.l2;
            C1326520kVz c1326520kVz = (C1326520kVz) interfaceC632602Sb;
            if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && c1326520kVz.getActivity() != null) {
                C562600LvD.LIZ = c2262431DaA;
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNegativeToast(c1326520kVz.getContext(), R.string.network_unavailable).show();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("id", aweme.getAid());
                    bundle.putString("video_from", "from_profile_self");
                    bundle.putInt("video_type", 16);
                    bundle.putString("userid", c1326520kVz.p);
                    bundle.putString("sec_userid", c1326520kVz.q);
                    bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
                    bundle.putString("refer", "collection_video");
                    bundle.putString("previous_page", c1326520kVz.e);
                    int i = 0;
                    bundle.putInt("from_post_list", 0);
                    if (c2262431DaA.getData().getLogPb() != null) {
                        bundle.putString("impr_id", c2262431DaA.getData().getLogPb().getImprId());
                    }
                    if (view == null) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1326520kVz.getActivity(), "aweme://aweme/detail/");
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.open();
                    } else {
                        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(c1326520kVz.getActivity(), "aweme://aweme/detail/");
                        smartRouteBuildRoute2.withParam(bundle);
                        smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                        smartRouteBuildRoute2.open();
                    }
                    VideoPreLoadHelper.LIZ(aweme);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "collection_video");
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, UGCMonitor.TYPE_VIDEO);
                    eventMapBuilderNewBuilder.appendParam("video_id", aweme.getAid());
                    if (aweme.getAwemeType() == 68) {
                        i = 1;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_pic", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.ProfileCollectionTabFragment", "com.ss.android.ugc.aweme.collection.ProfileCollectionTabFragment", "onClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/tab/model/AwemeModel;)V", "0");
                    C19893212lj.LJI("collection_video");
                    C1289590jYQ.LJIIIIZZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.dat.CollectionCardData$Companion$makeAwemeData$1", "com_ss_android_ugc_aweme_collection_data_CollectionCardData$Companion$makeAwemeData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        String str;
        Music music;
        Integer num;
        int i;
        Long lValueOf;
        String musicName;
        String uid;
        String aid;
        User author;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS28S0300000_28.l0)) {
            ((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).bl1();
            new MusicChartListPanel().showNow(((MusicChartBottomUIModule) aCListenerS28S0300000_28.l2).a.getActivity().getSupportFragmentManager(), null);
            HashMap<String, String> map = ((MusicChartBottomUIModule) aCListenerS28S0300000_28.l2).LJIIZILJ().logExtra;
            if (map != null) {
                str = map.get("page");
            } else {
                str = null;
            }
            String enterFrom = ((MusicChartBottomUIModule) aCListenerS28S0300000_28.l2).a.LJJIL().getEnterFrom();
            C1339190kqQ c1339190kqQ = (C1339190kqQ) ((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).l.getValue();
            if (c1339190kqQ != null) {
                music = c1339190kqQ.LIZ;
            } else {
                music = null;
            }
            Aweme aweme = (Aweme) ((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).j.getValue();
            C1339190kqQ c1339190kqQ2 = (C1339190kqQ) ((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).l.getValue();
            if (c1339190kqQ2 != null) {
                num = c1339190kqQ2.LIZJ;
            } else {
                num = null;
            }
            Integer numYk1 = ((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).Yk1();
            if (((MusicChartDetailViewModel) aCListenerS28S0300000_28.l1).d.getValue() != 0) {
                i = 1;
            } else {
                i = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page", str);
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            if (music != null) {
                musicName = music.getMusicName();
            } else {
                musicName = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_name", musicName);
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("song_order", num);
            eventMapBuilderNewBuilder.appendParam("video_order", numYk1);
            eventMapBuilderNewBuilder.appendParam("has_chart_data", i);
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_music_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "logClickMusicListEntrance", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/Music;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mu.cha63.MusicChartBottomUIModule$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartBottomUIModule$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        boolean z;
        long j;
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS28S0300000_28.l0).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        LPPTimingCloseModule lPPTimingCloseModule = (LPPTimingCloseModule) aCListenerS28S0300000_28.l1;
        DuxPicker duxPicker = (DuxPicker) aCListenerS28S0300000_28.l2;
        lPPTimingCloseModule.getClass();
        List<WheelView> wheelViews = duxPicker.getWheelViews();
        if (wheelViews.get(1).getItemSize() == lPPTimingCloseModule.k.size()) {
            z = true;
        } else {
            z = false;
        }
        int currentIndex = wheelViews.get(0).getCurrentIndex();
        int currentIndex2 = wheelViews.get(1).getCurrentIndex();
        if (z) {
            currentIndex2++;
        }
        if (currentIndex == 0) {
            j = currentIndex2 * 60;
            FragmentActivity fragmentActivityLIZIZ = lPPTimingCloseModule.LJIJ().LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentIndex2);
            sb.append(" 分钟后视频停止播放");
            LPPTimingCloseModule.LJJJIL(fragmentActivityLIZIZ, StringBuilderCache.release(sb));
            lPPTimingCloseModule.h.LJJJI(j, TimingCloseType.CUSTOM_TIME);
        } else {
            j = (currentIndex * 3600) + (currentIndex2 * 60);
            if (currentIndex2 == 0) {
                FragmentActivity fragmentActivityLIZIZ2 = lPPTimingCloseModule.LJIJ().LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(currentIndex);
                sb2.append(" 小时后视频停止播放");
                LPPTimingCloseModule.LJJJIL(fragmentActivityLIZIZ2, StringBuilderCache.release(sb2));
            } else {
                FragmentActivity fragmentActivityLIZIZ3 = lPPTimingCloseModule.LJIJ().LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(currentIndex);
                sb3.append(" 小时 ");
                sb3.append(currentIndex2);
                sb3.append(" 分钟后视频停止播放");
                LPPTimingCloseModule.LJJJIL(fragmentActivityLIZIZ3, StringBuilderCache.release(sb3));
            }
            lPPTimingCloseModule.h.LJJJI(j, TimingCloseType.CUSTOM_TIME);
        }
        lPPTimingCloseModule.LJJIZ("customisation", String.valueOf(j * 1000), "open");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS28S0300000_28.toString());
                sb4.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPTimingCloseModule$showCustomSelectTimePanel$3", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_homepage_LPPTimingCloseModule$showCustomSelectTimePanel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        int i;
        long jLongValue;
        String uid;
        String simpleName;
        User userLIZ;
        aCListenerS28S0300000_28.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "lv_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_profile");
        eventMapBuilderNewBuilder.appendParam("relation_tag", ((User) aCListenerS28S0300000_28.l0).getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("to_user_id", ((User) aCListenerS28S0300000_28.l0).getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoPresenter", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoPresenter$initObserver$1$4$1", "com_ss_android_ugc_aweme_material_ui_videocutv2_component_VideoCutDetailInfoPresenter$initObserver$1$4$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        boolean zAreEqual = Intrinsics.areEqual(((C1325200kTr) aCListenerS28S0300000_28.l1).n.getValue(), Boolean.TRUE);
        C1325190kTq c1325190kTq = (C1325190kTq) ((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).W().b.getValue();
        if (c1325190kTq != null && c1325190kTq.LJIIJ() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i ^ 1;
        Long l = (Long) ((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).W().d.getValue();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C1325190kTq c1325190kTq2 = (C1325190kTq) ((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).W().b.getValue();
        String str = "";
        if (c1325190kTq2 == null || (userLIZ = c1325190kTq2.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
            uid = "";
        }
        String str2 = (String) ((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).W().f.getValue();
        if (str2 == null) {
            str2 = "";
        }
        VideoCutDetailUtils.LJIIJ("user_info", zAreEqual ? 1 : 0, i2, jLongValue, uid, str2, "", C1325320kU3.LIZLLL(((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).getQContext().activity()), null);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((VideoCutDetailInfoPresenter) aCListenerS28S0300000_28.l2).getQContext().context(), "aweme://user/profile/");
        smartRouteBuildRoute.withParam("id", ((User) aCListenerS28S0300000_28.l0).getUid());
        String secUid = ((User) aCListenerS28S0300000_28.l0).getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        smartRouteBuildRoute.withParam("sec_user_id", str);
        smartRouteBuildRoute.withParam("enter_from", "lv_page");
        Boolean isMixUser = ((User) aCListenerS28S0300000_28.l0).getIsMixUser();
        Intrinsics.checkNotNullExpressionValue(isMixUser, "getIsMixUser(...)");
        smartRouteBuildRoute.withParam("is_mix_user", isMixUser.booleanValue());
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.ui.vid42.com3.VideoCutDetailInfoPresenter$initObserver$1$4$1", "com_ss_android_ugc_aweme_material_ui_videocutv2_component_VideoCutDetailInfoPresenter$initObserver$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS28S0300000_28 aCListenerS28S0300000_28, View view) {
        String str;
        Boolean boolLIZIZ;
        C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) aCListenerS28S0300000_28.l0;
        String simpleName = null;
        if (c2ItemViewHolder != null) {
            Aweme aweme = (Aweme) aCListenerS28S0300000_28.l1;
            int layoutPosition = c2ItemViewHolder.getLayoutPosition();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_homepage_square");
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("square_content_type", C1308410k2m.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("show_order", layoutPosition + 1);
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("req_cnt");
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("req_cnt", str);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_square_click", mapBuilder);
            TeenRecommendC2Card teenRecommendC2Card = (TeenRecommendC2Card) aCListenerS28S0300000_28.l2;
            C2ItemViewHolder c2ItemViewHolder2 = (C2ItemViewHolder) aCListenerS28S0300000_28.l0;
            Aweme aweme2 = (Aweme) aCListenerS28S0300000_28.l1;
            teenRecommendC2Card.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime <= 0 || jElapsedRealtime - TeenRecommendC2Card.f >= 1200) {
                TeenRecommendC2Card.f = jElapsedRealtime;
                if (view != null && (boolLIZIZ = UiExtKt.LIZIZ(view)) != null) {
                    boolLIZIZ.booleanValue();
                    Context context = c2ItemViewHolder2.itemView.getContext();
                    Intrinsics.checkNotNull(context);
                    if (!NetworkUtils.isNetworkAvailable(context)) {
                        DmtToast.makeNeutralToast(context, UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
                    } else {
                        C1305870jyg.LIZ = teenRecommendC2Card.d;
                        Bundle bundle = new Bundle();
                        bundle.putString("aid", aweme2.getAid());
                        bundle.putInt("panel_type", 13);
                        bundle.putBoolean("use_out_model", true);
                        bundle.putSerializable("extra_mob", new MobParams("teen_homepage_square_inner", new HashMap(), new HashMap()));
                        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
                        c1311270k7OLJFF.LIZIZ = "Feed";
                        c1311270k7OLJFF.LIZJ = "RecommendSquareDetail";
                        c1311270k7OLJFF.LJIIJJI = 0;
                        bundle.putString("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_mode_only/detail");
                        smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                        smartRouteBuildRoute.withParam("enter_from", "teen_homepage_square_inner");
                        smartRouteBuildRoute.withParam(bundle);
                        View view2 = c2ItemViewHolder2.itemView;
                        smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZ(view2, view2.getWidth(), c2ItemViewHolder2.itemView.getHeight()).toBundle());
                        smartRouteBuildRoute.open();
                        teenRecommendC2Card.e.LIZ = c2ItemViewHolder2.getLayoutPosition();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0300000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ui.c2.TeenRecommendC2Card$onBindData$enterDetailListener$1", "com_ss_android_ugc_aweme_teen_recommendfeed_ui_c2_TeenRecommendC2Card$onBindData$enterDetailListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04d1 A[PHI: r1
      0x04d1: PHI (r1v67 java.lang.String) = (r1v51 java.lang.String), (r1v56 java.lang.String), (r1v58 java.lang.String), (r1v70 java.lang.String) binds: [B:191:0x0487, B:197:0x0499, B:189:0x0479, B:183:0x0467] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS28S0300000_28 r48, android.view.View r49) {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS28S0300000_28.LIZ$7(Y.ACListenerS28S0300000_28, android.view.View):void");
    }

    public ACListenerS28S0300000_28(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
