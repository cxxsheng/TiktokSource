package Y;

import X.AbstractC1754990vf4;
import X.C0F6W;
import X.C0FUK;
import X.C0FXJ;
import X.C0FXT;
import X.C0FXU;
import X.C0FXV;
import X.C0XNL;
import X.C1214150hak;
import X.C1373505Ja;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C394460FRx;
import X.C394760FTb;
import X.C394860FTl;
import X.C395810FXc;
import X.C398290Fcm;
import X.InterfaceC1745400vPb;
import X.InterfaceC1749770vWe;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeSubcategoryAdapter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatCellUI;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatContent;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatState;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupActiveTagsRulesDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.IMRemoveMemberItem;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.SettingServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoOutShareBackFlowDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedBottomPresenter;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ACListenerS9S0300000_8 implements View.OnClickListener {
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
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$0(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$1(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$1(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$10(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$10(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$11(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$11(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$2(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$2(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$3(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$3(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$4(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$4(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$5(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$5(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$6(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$6(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$7(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$7(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$8(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$8(aCListenerS9S0300000_8, view);
        }
    }

    public static final void onClick$9(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS9S0300000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0300000_8.class.getName());
            LIZ$9(aCListenerS9S0300000_8, view);
        }
    }

    public static void LIZ$1(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        Context context;
        String conversationId;
        String activeTag;
        aCListenerS9S0300000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
            DmtTextView dmtTextView = ((BasicViewHolder) aCListenerS9S0300000_8.l0).f10478J;
            if (dmtTextView != null) {
                context = dmtTextView.getContext();
            } else {
                context = null;
            }
            Conversation conversation = (Conversation) aCListenerS9S0300000_8.l1;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            IMMember iMMember = (IMMember) aCListenerS9S0300000_8.l2;
            if (iMMember != null) {
                activeTag = iMMember.getActiveTag((Conversation) aCListenerS9S0300000_8.l1);
            } else {
                activeTag = null;
            }
            interfaceC1749770vWeLJFF.LJIILJJIL(context, conversationId, "chat", activeTag);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.BasicViewHolder$bindActiveStatusTagIfNot$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_BasicViewHolder$bindActiveStatusTagIfNot$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        IDetailFeedContext<FeedParam> iDetailFeedContext;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        String string;
        FragmentActivity activity2;
        String string2;
        FragmentActivity activity3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0300000_8.l0) && (iDetailFeedContext = ((RecentDeleteDetailFeedBottomPresenter) aCListenerS9S0300000_8.l1).a) != null && (activity = iDetailFeedContext.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            IDetailFeedContext<FeedParam> iDetailFeedContext2 = ((RecentDeleteDetailFeedBottomPresenter) aCListenerS9S0300000_8.l1).a;
            if (iDetailFeedContext2 == null || (activity3 = iDetailFeedContext2.getActivity()) == null || (string = activity3.getString(R.string.__res_0x7f117392)) == null) {
                string = "";
            }
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = string;
            IDetailFeedContext<FeedParam> iDetailFeedContext3 = ((RecentDeleteDetailFeedBottomPresenter) aCListenerS9S0300000_8.l1).a;
            if (iDetailFeedContext3 != null && (activity2 = iDetailFeedContext3.getActivity()) != null && (string2 = activity2.getString(R.string.__res_0x7f117391)) != null) {
                duxActionSheetBuilder.addHighlightAction(string2, new ALambdaS584S0200000_8((RecentDeleteDetailFeedBottomPresenter) aCListenerS9S0300000_8.l1, (Aweme) aCListenerS9S0300000_8.l2, 31));
            }
            duxActionSheetBuilder.build().show(supportFragmentManager, (String) null);
            Lazy lazy = RecentDeleteMobUtils.LIZ;
            RecentDeleteMobUtils.LIZIZ(null, CollectionsKt__CollectionsJVMKt.listOf((Aweme) aCListenerS9S0300000_8.l2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.f.RecentDeleteDetailFeedBottomPresenter$initView$lambda$6$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_tools_external_recentdelete_feed_RecentDeleteDetailFeedBottomPresenter$initView$lambda$6$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0300000_8.l0)) {
            RecentDeleteDetailFeedBottomPresenter recentDeleteDetailFeedBottomPresenter = (RecentDeleteDetailFeedBottomPresenter) aCListenerS9S0300000_8.l1;
            String aid = ((Aweme) aCListenerS9S0300000_8.l2).getAid();
            if (aid == null) {
                aid = "";
            }
            recentDeleteDetailFeedBottomPresenter.T(RecentDeleteActionType.RESTORE.getValue(), aid);
            Lazy lazy = RecentDeleteMobUtils.LIZ;
            RecentDeleteMobUtils.LIZLLL(null, CollectionsKt__CollectionsJVMKt.listOf((Aweme) aCListenerS9S0300000_8.l2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.f.RecentDeleteDetailFeedBottomPresenter$initView$lambda$6$$inlined$debounceClickListener$2", "com_ss_android_ugc_aweme_tools_external_recentdelete_feed_RecentDeleteDetailFeedBottomPresenter$initView$lambda$6$$inlined$debounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String conversationId;
        String uid;
        String str;
        String simpleName;
        aCListenerS9S0300000_8.getClass();
        Conversation conversation = (Conversation) aCListenerS9S0300000_8.l0;
        IMUser iMUser = (IMUser) aCListenerS9S0300000_8.l1;
        Pair[] pairArr = new Pair[6];
        String str2 = "";
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        boolean z = false;
        pairArr[0] = TuplesKt.to("conversation_id", conversationId);
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        pairArr[1] = TuplesKt.to("to_user_id", uid);
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        pairArr[2] = TuplesKt.to("from_user_id", curUserId);
        if (iMUser != null && iMUser.isEnterprise()) {
            z = true;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_enterprise", str);
        if (conversation != null) {
            if (conversation.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
        }
        pairArr[4] = TuplesKt.to("chat_type", str2);
        pairArr[5] = TuplesKt.to("action_type", "urge_reply");
        C1866710yZG.LJFF("chat_profile_action_click", MapsKt__MapsKt.mutableMapOf(pairArr));
        EventBusWrapper.post(new C0FXV(2, ((C394460FRx) aCListenerS9S0300000_8.l2).f3733t));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.it.SingleChatUrgeReplyBlock$bindItemView$1", "com_ss_android_ugc_aweme_im_business_chatprofilepage_item_SingleChatUrgeReplyBlock$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String scheme;
        String scheme2;
        String simpleName = null;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0300000_8.l0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle voice chat page scheme:");
            FormatVoiceChatContent content = ((FormatVoiceChatState) aCListenerS9S0300000_8.l1).getContent();
            if (content != null) {
                scheme = content.getScheme();
            } else {
                scheme = null;
            }
            sb.append(scheme);
            IMLog.LIZIZ("FormatVoiceChat", StringBuilderCache.release(sb));
            FormatVoiceChatContent content2 = ((FormatVoiceChatState) aCListenerS9S0300000_8.l1).getContent();
            if (content2 != null && (scheme2 = content2.getScheme()) != null && scheme2.length() > 0) {
                ((FormatVoiceChatCellUI) aCListenerS9S0300000_8.l2).openVoiceChatPage(scheme2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.pro9.voi1.car.FormatVoiceChatCellUI$onBindState$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_rips_profit_voicechat_card_FormatVoiceChatCellUI$onBindState$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String conversationId;
        Activity activity;
        aCListenerS9S0300000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            IMRemoveMemberItem iMRemoveMemberItem = ((C395810FXc) aCListenerS9S0300000_8.l0).a;
            if (iMRemoveMemberItem != null) {
                conversationId = iMRemoveMemberItem.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null) {
                String str = C1848800y6N.LIZ;
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                C1848800y6N.LJJIIJ(conversationId2, "chat_setting");
                Context context = ((View) aCListenerS9S0300000_8.l1).getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    ((Function0) aCListenerS9S0300000_8.l2).invoke();
                    String conversationId3 = conversationLJII.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                    SettingServiceImpl.LIZ.LJIIL((FragmentActivity) activity, conversationId3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "chat_setting")));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.lis.RemoveMemberItemViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_list_RemoveMemberItemViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0300000_8.l0)) {
            if (!NetworkUtils.isNetworkAvailable(((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1).getContext())) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = ((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "当前无网络，请检查网络设置", null, null, 0, false, null, false, 252, null);
            } else {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (!platformAbility.getAccount().isLogin()) {
                    LinearLayout linearLayout = (LinearLayout) aCListenerS9S0300000_8.l2;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    InterfaceC1745400vPb account = platformAbility.getAccount();
                    Context context2 = ((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    account.LJIIIIZZ(IMExtensionsKt.LIZIZ(context2), "", "", null, new ALambdaS839S0100000_8((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1, 293), new ALambdaS892S0100000_8((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1, 285));
                } else {
                    ((MangoOutShareBackFlowDialog) aCListenerS9S0300000_8.l1).clickConfirm();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.MangoOutShareBackFlowDialog$onCreate$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_MangoOutShareBackFlowDialog$onCreate$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        SharePackage sharePackage;
        aCListenerS9S0300000_8.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "download_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_group_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.share.helper.ShareCreateGroupItemView", "com.ss.android.ugc.aweme.im.sdk.share.helper.ShareCreateGroupItemView$1", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareCreateGroupItemView$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Activity activityLIZ = ContextExtKt.LIZ((Context) aCListenerS9S0300000_8.l0);
        String simpleName = null;
        if ((activityLIZ instanceof FragmentActivity) && activityLIZ != null && (sharePackage = (SharePackage) aCListenerS9S0300000_8.l2) != null) {
            IMProxy.get().getContactSelectPanelService().openCreateGroupAndSharePanel(activityLIZ, sharePackage, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "download_panel"), TuplesKt.to("enter_method", "download_panel"), TuplesKt.to("tech_scene_for_ab", "30")), "0", "8", null, null);
        }
        ((C398290Fcm) aCListenerS9S0300000_8.l1).getCloseDialog().invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ShareCreateGroupItemView$1", "com_ss_android_ugc_aweme_im_sdk_share_helper_ShareCreateGroupItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static void LIZ$0(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String simpleName;
        final FragmentActivity fragmentActivity;
        final CommonSubscribeSubcategoryAdapter commonSubscribeSubcategoryAdapter = (CommonSubscribeSubcategoryAdapter) aCListenerS9S0300000_8.l0;
        final C394860FTl c394860FTl = (C394860FTl) aCListenerS9S0300000_8.l1;
        final Subcategory subcategory = (Subcategory) aCListenerS9S0300000_8.l2;
        WeakReference<FragmentActivity> weakReference = commonSubscribeSubcategoryAdapter.b.a;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(objectRef, (Ref.ObjectRef<C0F6W>) 138);
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, true, false, 22, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("接收“");
            sb.append(subcategory.getName());
            sb.append("”消息");
            String strRelease = StringBuilderCache.release(sb);
            final Boolean bool = Boolean.TRUE;
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, strRelease, null, bool, 2, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 2311));
            builder.header(basicPanelDefaultHeader);
            boolean z = true;
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(SubscribeStatus.SUB, "接收"), new Pair(SubscribeStatus.UN_SUB, "不接收")});
            final int i = !C394760FTb.LIZJ(subcategory) ? 1 : 0;
            DuxSingleSelectionPanelView duxSingleSelectionPanelView = new DuxSingleSelectionPanelView(fragmentActivity, bool) { // from class: X.08Jy
                @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.uti.DuxSingleSelectionPanelViewExt", "com_ss_android_ugc_aweme_homepage_commonsubscribe_util_DuxSingleSelectionPanelViewExt_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.style.__res_0x7f1203c1, 32, fragmentActivity, null, bool, false, false);
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                }
            };
            ArrayList arrayList = new ArrayList();
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, (String) ((Pair) it.next()).getSecond(), null, 13));
                z = true;
            }
            duxSingleSelectionPanelView.showDividers(z);
            if (subcategory.getActionType() == z) {
                AObjectS734S0100000_8 aObjectS734S0100000_8 = new AObjectS734S0100000_8(subcategory, 14);
                int size = duxSingleSelectionPanelView.getItemViews().size();
                duxSingleSelectionPanelView.setItems(arrayList);
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    aObjectS734S0100000_8.invoke(next, CollectionsKt___CollectionsKt.getOrNull(duxSingleSelectionPanelView.getItemViews(), i2 + size));
                    i2 = i3;
                }
            } else {
                duxSingleSelectionPanelView.setItems(arrayList);
            }
            duxSingleSelectionPanelView.select(i);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxSingleSelectionPanelView, R.id.md7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                int i4 = C0FUK.LIZLLL;
                C1214150hak.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i4);
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i4);
            }
            duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.0FTk
                @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
                public final void onItemSelected(DuxSelectionPanelItemView view2, int i5) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (i != i5) {
                        ArrayList arrayList2 = new ArrayList();
                        SubscribeStatus first = listListOf.get(i5).getFirst();
                        List<SubscribeChannel> channelList = subcategory.getChannelList();
                        if (channelList != null) {
                            Subcategory subcategory2 = subcategory;
                            for (SubscribeChannel subscribeChannel : channelList) {
                                if (subscribeChannel.getSubStatus() != first.getValue()) {
                                    subscribeChannel.setSubStatus(first.getValue());
                                    arrayList2.add(new C390150FBi(subcategory2.getId(), subcategory2.getName(), subscribeChannel.getId(), subscribeChannel.getSubStatus()));
                                }
                            }
                        }
                        commonSubscribeSubcategoryAdapter.LLLLIL(new C394840FTj(c394860FTl, subcategory, arrayList2));
                    }
                    aLambdaS839S0100000_8.invoke();
                }
            });
            builder.content(duxSingleSelectionPanelView);
            builder.useToneBg(true);
            builder.autoSwitchDayNight(true);
            builder.padCompatConfig(new DuxBasicPanel.PadCompatConfig(false, false, DuxBasicPanel.PadCompatConfig.CloseIconStyle.AUTO_SWITCH_DAY_NIGHT, false, 11, null));
            int i5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
            if (i5 > 0) {
                builder.LIZ = i5;
            }
            ?? Build = builder.build();
            objectRef.element = Build;
            Build.show(fragmentActivity.getSupportFragmentManager(), "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS9S0300000_8.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.fra1.CommonSubscribeSubcategoryAdapter$initItemView$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_framework_CommonSubscribeSubcategoryAdapter$initItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        String strLJJJI;
        String str;
        SwitchCompat switchCompat = ((GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0).f42switch;
        String simpleName = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            switchCompat = null;
        }
        SwitchCompat switchCompat2 = ((GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0).f42switch;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            switchCompat2 = null;
        }
        switchCompat.setChecked(!switchCompat2.isChecked());
        Conversation conversation = (Conversation) aCListenerS9S0300000_8.l1;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
        } else {
            strLJJJI = null;
        }
        String cid = ((GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0).conversationId;
        if (cid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            cid = null;
        }
        SwitchCompat switchCompat3 = ((GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0).f42switch;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            switchCompat3 = null;
        }
        if (switchCompat3.isChecked()) {
            str = "on";
        } else {
            str = "off";
        }
        String str2 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_category", strLJJJI);
        c1849320y7D.LJJIFFI("conversation_id", cid);
        c1849320y7D.LJJIFFI("to_status", str);
        C1866710yZG.LJFF("click_group_activeness_display_setting", c1849320y7D.builder());
        AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) aCListenerS9S0300000_8.l2;
        SwitchCompat switchCompat4 = ((GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0).f42switch;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            switchCompat4 = null;
        }
        boolean zIsChecked = switchCompat4.isChecked();
        final GroupActiveTagsRulesDialog groupActiveTagsRulesDialog = (GroupActiveTagsRulesDialog) aCListenerS9S0300000_8.l0;
        final Conversation conversation2 = (Conversation) aCListenerS9S0300000_8.l1;
        IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: X.0FSq
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation3) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                SwitchCompat switchCompat5 = groupActiveTagsRulesDialog.f42switch;
                if (switchCompat5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switch");
                    switchCompat5 = null;
                }
                switchCompat5.setChecked(ConversationExtKt.LIZLLL(conversation2));
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("active switch failed : ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
        };
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:display_active_label", String.valueOf(zIsChecked ? 1 : 0)));
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIILJJIL(mapMutableMapOf, iRequestListener);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupActiveTagsRulesDialog$initView$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupActiveTagsRulesDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS9S0300000_8 aCListenerS9S0300000_8, View view) {
        ActionType actionType;
        String conversationId;
        String str;
        String str2;
        String str3;
        HashMap<String, String> ext;
        HashMap<String, String> ext2;
        String str4;
        HashMap<String, String> ext3;
        String str5;
        HashMap<String, String> ext4;
        HashMap<String, String> ext5;
        String str6;
        HashMap<String, String> ext6;
        HashMap<String, String> ext7;
        HashMap<String, String> ext8;
        HashMap<String, String> ext9;
        HashMap<String, String> ext10;
        String str7;
        HashMap<String, String> ext11;
        HashMap<String, String> ext12;
        HashMap<String, String> ext13;
        HashMap<String, String> ext14;
        aCListenerS9S0300000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C0FXJ c0fxj = (C0FXJ) aCListenerS9S0300000_8.l0;
            AIDoubleShowModel aIDoubleShowModel = (AIDoubleShowModel) aCListenerS9S0300000_8.l1;
            PageType pageType = (PageType) aCListenerS9S0300000_8.l2;
            c0fxj.getClass();
            if (pageType == PageType.INVITE) {
                actionType = ActionType.GROUP_SETTING_INVITE;
            } else if (pageType == PageType.MANAGE) {
                actionType = ActionType.MANAGE;
            } else if (pageType == PageType.CHAT_INVITE) {
                actionType = ActionType.CHAT_INVITE;
            } else {
                actionType = ActionType.DEFAULT;
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams = c0fxj.f;
            String str8 = "";
            if (enterAiDoubleListPageParams == null || (conversationId = enterAiDoubleListPageParams.getConversationId()) == null) {
                conversationId = "";
            }
            Integer numValueOf = Integer.valueOf(c0fxj.getAdapterPosition());
            C0FXU c0fxu = c0fxj.i;
            HashMap map = new HashMap();
            EnterAiDoubleListPageParams enterAiDoubleListPageParams2 = c0fxj.f;
            if (enterAiDoubleListPageParams2 == null || (ext14 = enterAiDoubleListPageParams2.getExt()) == null || (str = ext14.get("enter_from")) == null) {
                str = "";
            }
            map.put("enter_from", str);
            EnterAiDoubleListPageParams enterAiDoubleListPageParams3 = c0fxj.f;
            if (enterAiDoubleListPageParams3 == null || (ext13 = enterAiDoubleListPageParams3.getExt()) == null || (str2 = ext13.get("enter_method")) == null) {
                str2 = "";
            }
            map.put("enter_method", str2);
            EnterAiDoubleListPageParams enterAiDoubleListPageParams4 = c0fxj.f;
            if (enterAiDoubleListPageParams4 == null || (ext12 = enterAiDoubleListPageParams4.getExt()) == null || (str3 = ext12.get("source")) == null) {
                str3 = "";
            }
            map.put("source", str3);
            EnterAiDoubleListPageParams enterAiDoubleListPageParams5 = c0fxj.f;
            if (enterAiDoubleListPageParams5 != null && (ext10 = enterAiDoubleListPageParams5.getExt()) != null && ext10.get(MiPushMessage.KEY_CONTENT) != null) {
                EnterAiDoubleListPageParams enterAiDoubleListPageParams6 = c0fxj.f;
                if (enterAiDoubleListPageParams6 == null || (ext11 = enterAiDoubleListPageParams6.getExt()) == null || (str7 = ext11.get(MiPushMessage.KEY_CONTENT)) == null) {
                    str7 = "";
                }
                map.put(MiPushMessage.KEY_CONTENT, str7);
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams7 = c0fxj.f;
            if (enterAiDoubleListPageParams7 != null && (ext9 = enterAiDoubleListPageParams7.getExt()) != null && ext9.get("should_mob") != null) {
                map.put("should_mob", "should_mob");
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams8 = c0fxj.f;
            if (enterAiDoubleListPageParams8 != null && (ext8 = enterAiDoubleListPageParams8.getExt()) != null && ext8.get("should_dismiss") != null) {
                map.put("should_dismiss", "should_dismiss");
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams9 = c0fxj.f;
            if (enterAiDoubleListPageParams9 != null && (ext7 = enterAiDoubleListPageParams9.getExt()) != null && ext7.get("is_from_recommend_dialog") != null) {
                map.put("is_from_recommend_dialog", "is_from_recommend_dialog");
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams10 = c0fxj.f;
            if (enterAiDoubleListPageParams10 != null && (ext5 = enterAiDoubleListPageParams10.getExt()) != null && ext5.get("task_id") != null) {
                EnterAiDoubleListPageParams enterAiDoubleListPageParams11 = c0fxj.f;
                if (enterAiDoubleListPageParams11 == null || (ext6 = enterAiDoubleListPageParams11.getExt()) == null || (str6 = ext6.get("task_id")) == null) {
                    str6 = "";
                }
                map.put("task_id", str6);
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams12 = c0fxj.f;
            if (enterAiDoubleListPageParams12 != null && (ext3 = enterAiDoubleListPageParams12.getExt()) != null && ext3.get("task_group") != null) {
                EnterAiDoubleListPageParams enterAiDoubleListPageParams13 = c0fxj.f;
                if (enterAiDoubleListPageParams13 == null || (ext4 = enterAiDoubleListPageParams13.getExt()) == null || (str5 = ext4.get("task_group")) == null) {
                    str5 = "";
                }
                map.put("task_group", str5);
            }
            EnterAiDoubleListPageParams enterAiDoubleListPageParams14 = c0fxj.f;
            if (enterAiDoubleListPageParams14 != null && (ext = enterAiDoubleListPageParams14.getExt()) != null && ext.get("task_token") != null) {
                EnterAiDoubleListPageParams enterAiDoubleListPageParams15 = c0fxj.f;
                if (enterAiDoubleListPageParams15 != null && (ext2 = enterAiDoubleListPageParams15.getExt()) != null && (str4 = ext2.get("task_token")) != null) {
                    str8 = str4;
                }
                map.put("task_token", str8);
            }
            AIDoubleManageUtils.LJI(c0fxj.itemView.getContext(), new C0FXT(aIDoubleShowModel, conversationId, actionType, numValueOf, c0fxu, map));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0300000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIMemberSelectViewHolder$bindClickListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_aidouble_AIMemberSelectViewHolder$bindClickListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS9S0300000_8 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS9S0300000_8.LIZ$6(Y.ACListenerS9S0300000_8, android.view.View):void");
    }

    public ACListenerS9S0300000_8(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
