package Y;

import X.C0FQE;
import X.C0XNL;
import X.C1373505Ja;
import X.C1706680uP9;
import X.C1707530uQW;
import X.C1707560uQZ;
import X.C1707580uQb;
import X.C1708980uSr;
import X.C1709400uTX;
import X.C1709940uUP;
import X.C1713370uZw;
import X.C1722470uoc;
import X.C1722520uoh;
import X.C1723450uqC;
import X.C1726890uvk;
import X.C1734930v8i;
import X.C1740470vHe;
import X.C1740940vIP;
import X.C1741480vJH;
import X.C1742300vKb;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20433414qf;
import X.C535780Kt3;
import X.C573750MVm;
import X.InterfaceC1731900v3p;
import X.InterfaceC1740150vH8;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgGuidanceView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneGroupOwnerVb;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatClickMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel$confirmDialog$bottomSheetDialog$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACListenerS33S0300000_34 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
        }
    }

    public static final void onClick$1(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$0(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$10(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$9(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$1(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$3(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$2(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$4(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$3(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$5(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$4(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$6(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$5(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$7(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$6(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$8(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$7(aCListenerS33S0300000_34, view);
        }
    }

    public static final void onClick$9(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS33S0300000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS33S0300000_34.class.getName());
            LIZ$8(aCListenerS33S0300000_34, view);
        }
    }

    public static void LIZ$3(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        aCListenerS33S0300000_34.getClass();
        ChatCallSelectBottomChannel chatCallSelectBottomChannel = (ChatCallSelectBottomChannel) aCListenerS33S0300000_34.l0;
        C1722520uoh c1722520uoh = new C1722520uoh(chatCallSelectBottomChannel.LIZIZ, chatCallSelectBottomChannel.LIZ);
        c1722520uoh.LJ = "action_bar";
        String simpleName = null;
        c1722520uoh.LJII((Context) aCListenerS33S0300000_34.l1, null);
        ((ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1) aCListenerS33S0300000_34.l2).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1$initView$4", "com_ss_android_ugc_aweme_im_business_chat_feature_input_panel_channel_ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        String simpleName;
        Context context = ((EmojiSimilarHeadVh) aCListenerS33S0300000_34.l0).i2().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS33S0300000_34.l1;
        Function0 function0 = (Function0) aCListenerS33S0300000_34.l2;
        boolean zH2 = EmojiSimilarHeadVh.h2(emojiDetailParams);
        int i = emojiDetailParams.LIZLLL;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = emojiDetailParams.LIZJ;
        if (i2 != 15 && i2 != 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str = "chat";
        if (zH2) {
            C1742300vKb.LIZ(i, emojiDetailParams.LJ, context, emojiDetailParams.LJIIJ, emojiDetailParams.LJJIJIL, false);
            if (!z && (str = emojiDetailParams.LJIILIIL) == null) {
                str = "";
            }
            EmojiBusinessMobHelper.LIZJ(emojiDetailParams.LJ, str, emojiDetailParams.LJIIJJI, emojiDetailParams.LJIIJ, z);
        } else if (z2) {
            if (C1734930v8i.LIZ()) {
                if (1 == emojiDetailParams.LIZLLL) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                EventBusWrapper.post(new C535780Kt3(17, "click_emoji_detail", z3, null, null, null, 56));
            } else {
                InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
                User userLIZIZ = C1740940vIP.LIZIZ();
                if (!z) {
                    str = UGCMonitor.EVENT_COMMENT;
                }
                interaction.LIZ(context, str, "click_emoji_detail", "im_emoji", userLIZIZ, false);
            }
        }
        function0.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$bindEmojiDescTv$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$bindEmojiDescTv$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        String string;
        String str;
        String str2;
        Long lValueOf;
        Long l;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS33S0300000_34.l0)) {
            ((C1709940uUP) aCListenerS33S0300000_34.l1).b.invoke((SuggestMsg) aCListenerS33S0300000_34.l2);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
            Long l2 = ((SuggestMsg) aCListenerS33S0300000_34.l2).id;
            if (l2 != null) {
                string = l2.toString();
            } else {
                string = null;
            }
            pairArr[1] = TuplesKt.to("content_id", string);
            C1866710yZG.LJFF("chat_smart_assistant_acb_content_click", MapsKt__MapsKt.mapOf(pairArr));
            SmartAssistantDialogFragment.EnterParams enterParams = ((C1709940uUP) aCListenerS33S0300000_34.l1).a;
            if (enterParams != null) {
                str = enterParams.c;
            } else {
                str = null;
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SmartAssistantDialogFragment.EnterParams enterParams2 = ((C1709940uUP) aCListenerS33S0300000_34.l1).a;
            if (enterParams2 != null) {
                str2 = enterParams2.a;
            } else {
                str2 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(str2);
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            } else {
                lValueOf = null;
            }
            SuggestMsg suggestMsg = (SuggestMsg) aCListenerS33S0300000_34.l2;
            SmartAssistantDialogFragment.EnterParams enterParams3 = ((C1709940uUP) aCListenerS33S0300000_34.l1).a;
            if (enterParams3 != null) {
                l = enterParams3.e;
            } else {
                l = null;
            }
            C1713370uZw.LIZJ("acb", str, lValueOf, true, suggestMsg, l, null, "full");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.assistenthelper.fra.SmartAssistantDialogFragment$SmartAssistantDialogViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_assistenthelper_fragment_SmartAssistantDialogFragment$SmartAssistantDialogViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        aCListenerS33S0300000_34.getClass();
        ChatCallSelectBottomChannel chatCallSelectBottomChannel = (ChatCallSelectBottomChannel) aCListenerS33S0300000_34.l0;
        C1722470uoc c1722470uoc = new C1722470uoc(chatCallSelectBottomChannel.LIZIZ, chatCallSelectBottomChannel.LIZ);
        ChatCallSelectBottomChannel chatCallSelectBottomChannel2 = (ChatCallSelectBottomChannel) aCListenerS33S0300000_34.l0;
        c1722470uoc.LJ = "action_bar";
        if (IMExtensionsKt.isNonNullOrEmpty(chatCallSelectBottomChannel2.LJI) || IMExtensionsKt.isNonNullOrEmpty(chatCallSelectBottomChannel2.LJII)) {
            c1722470uoc.LJIIJJI = new StartIMSingleCallParams.ApplyEffectParams(chatCallSelectBottomChannel2.LJI, chatCallSelectBottomChannel2.LJII);
        }
        String simpleName = null;
        c1722470uoc.LJII((Context) aCListenerS33S0300000_34.l1, null);
        ChatCallSelectBottomChannel chatCallSelectBottomChannel3 = (ChatCallSelectBottomChannel) aCListenerS33S0300000_34.l0;
        SessionInfo sessionInfo = chatCallSelectBottomChannel3.LIZ.LIZ;
        IMLog.i("onFunctionClick");
        C1726890uvk.LIZLLL(chatCallSelectBottomChannel3, sessionInfo);
        ((ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1) aCListenerS33S0300000_34.l2).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1$initView$3", "com_ss_android_ugc_aweme_im_business_chat_feature_input_panel_channel_ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        Context context;
        aCListenerS33S0300000_34.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            FansGroupMileStoneGroupOwnerVb fansGroupMileStoneGroupOwnerVb = (FansGroupMileStoneGroupOwnerVb) aCListenerS33S0300000_34.l0;
            String conversationId = ((Message) aCListenerS33S0300000_34.l1).getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ((FansGroupMileStoneContent) aCListenerS33S0300000_34.l2).getMileStoneType();
            fansGroupMileStoneGroupOwnerVb.getClass();
            InterfaceC1731900v3p awemeFund = PlatformAbility.LIZIZ.getAwemeFund();
            View parentView = fansGroupMileStoneGroupOwnerVb.getParentView();
            if (parentView != null) {
                context = parentView.getContext();
            } else {
                context = null;
            }
            awemeFund.LJIIZILJ(context, conversationId);
            C1854550yFe.LLIILZL(((FansGroupMileStoneContent) aCListenerS33S0300000_34.l2).getMileStoneType4Log(), "chat_send_redpacket");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneGroupOwnerVb$bind$4", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneGroupOwnerVb$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        Context context;
        aCListenerS33S0300000_34.getClass();
        List<Pair<Integer, String>> list = MileStoneViewModel.l;
        View parentView = ((FansGroupMileStoneGroupOwnerVb) aCListenerS33S0300000_34.l0).getParentView();
        String simpleName = null;
        if (parentView != null) {
            context = parentView.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1706680uP9.LIZ((FragmentActivity) context).Zk1(((FansGroupMileStoneContent) aCListenerS33S0300000_34.l2).getMileStoneType(), (SessionInfo) aCListenerS33S0300000_34.l1);
        C1854550yFe.LLIILZL(((FansGroupMileStoneContent) aCListenerS33S0300000_34.l2).getMileStoneType4Log(), "reply");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneGroupOwnerVb$bind$5", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneGroupOwnerVb$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        ((Function0) aCListenerS33S0300000_34.l0).invoke();
        ((IMFeedLiveChannel$confirmDialog$bottomSheetDialog$1) aCListenerS33S0300000_34.l1).dismiss();
        ((IMFeedLiveChannel) aCListenerS33S0300000_34.l2).getClass();
        String simpleName = null;
        C1854550yFe.LJLJL(C0FQE.LIZIZ().getUid(), "co_play_watch", null);
        IMFeedLiveChannel iMFeedLiveChannel = (IMFeedLiveChannel) aCListenerS33S0300000_34.l2;
        SessionInfo sessionInfo = iMFeedLiveChannel.LIZ.LIZ;
        IMLog.i("onFunctionClick");
        C1726890uvk.LIZLLL(iMFeedLiveChannel, sessionInfo);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.pa.cha1.IMFeedLiveChannel$confirmDialog$bottomSheetDialog$1$initView$1", "com_ss_android_ugc_aweme_im_sdk_chat_input_panel_channel_IMFeedLiveChannel$confirmDialog$bottomSheetDialog$1$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$0(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        boolean z;
        Object obj;
        EmojiExtParams emojiExtParams;
        C1740470vHe c1740470vHe = (C1740470vHe) aCListenerS33S0300000_34.l0;
        View view2 = (View) aCListenerS33S0300000_34.l1;
        Context context = (Context) aCListenerS33S0300000_34.l2;
        c1740470vHe.getClass();
        if (C1741480vJH.LJIILLIIL(c1740470vHe.LIZ)) {
            C1745020vOz.LJFF(view2.getContext(), R.string.__res_0x7f112b0d);
            return;
        }
        if (context instanceof Activity) {
            HashMap map = new HashMap();
            EmojiChooseParams emojiChooseParams = c1740470vHe.LIZ;
            if (emojiChooseParams != null) {
                if (emojiChooseParams.getCallerType() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "chat";
                if (z) {
                    obj = "chat";
                } else {
                    obj = UGCMonitor.EVENT_COMMENT;
                }
                map.put(Scene.SCENE_SERVICE, obj);
                if (c1740470vHe.LIZ.getCallerType() != 0) {
                    str = UGCMonitor.EVENT_COMMENT;
                }
                map.put("enter_from", str);
                map.put("enter_method", "click_plus");
                if (c1740470vHe.LIZ.getCallerType() == 0 && (emojiExtParams = c1740470vHe.LIZ.extParams) != null) {
                    map.put("chat_type", emojiExtParams.getChatType());
                }
            }
            IIMInternalService.CC.get().getEmojiService().LIZLLL((Activity) context, map);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, SmartRouter.buildRoute(context, "emoji_manager").buildIntent());
    }

    public static void LIZ$4(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        String conversationId;
        CharSequence text;
        String string;
        AIChatStatusServiceLogic aIChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS33S0300000_34.l0)) {
            if (ConversationExtKt.LLJJJ(((AIMsgGuidanceView) aCListenerS33S0300000_34.l1).b)) {
                AIChatStatusServiceLogic aIChatStatusServiceLogic2 = (AIChatStatusServiceLogic) ((AIMsgGuidanceView) aCListenerS33S0300000_34.l1).g.getValue();
                if (aIChatStatusServiceLogic2 != null) {
                    AIChatStatusServiceLogic.LJIILLIIL(aIChatStatusServiceLogic2, ((AIMsgGuidanceView) aCListenerS33S0300000_34.l1).b);
                }
                AIMsgGuidanceView aIMsgGuidanceView = (AIMsgGuidanceView) aCListenerS33S0300000_34.l1;
                if (aIMsgGuidanceView.d != null && (aIChatStatusServiceLogic = (AIChatStatusServiceLogic) aIMsgGuidanceView.g.getValue()) != null && (mutableLiveDataLJIIZILJ = aIChatStatusServiceLogic.LJIIZILJ()) != null) {
                    MediatorLiveData mediatorLiveDataLJFF = RipsLiveDataDslKt.LJFF(mutableLiveDataLJIIZILJ, AFLambdaS353S0000000_1.get$arr$(307));
                    AIMsgGuidanceView aIMsgGuidanceView2 = (AIMsgGuidanceView) aCListenerS33S0300000_34.l1;
                    IMExtKt.LJIIJ(mediatorLiveDataLJFF, aIMsgGuidanceView2.d, new AObjectS88S0200000_34((AIMsgGuidanceView.GuidanceViewHolder) aCListenerS33S0300000_34.l2, aIMsgGuidanceView2, 6));
                }
            } else {
                ((AIMsgGuidanceView.GuidanceViewHolder) aCListenerS33S0300000_34.l2).h2();
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                SessionInfo sessionInfo = ((AIMsgGuidanceView) aCListenerS33S0300000_34.l1).b;
                String str = "";
                if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                DuxTextView duxTextView = ((AIMsgGuidanceView.GuidanceViewHolder) aCListenerS33S0300000_34.l2).a;
                if (duxTextView != null && (text = duxTextView.getText()) != null && (string = text.toString()) != null) {
                    str = string;
                }
                c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(str));
                c1743650vMmLIZIZ.LIZ.LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION));
                c1743650vMmLIZIZ.LJII();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.ai.ailike.AIMsgGuidanceView$GuidanceViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_ai_ailike_AIMsgGuidanceView$GuidanceViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) {
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS33S0300000_34.l0)) {
            if (ConversationExtKt.LLJJJ(((AIGuidanceComponent) aCListenerS33S0300000_34.l1).LJII())) {
                AIGuidanceComponent aIGuidanceComponent = (AIGuidanceComponent) aCListenerS33S0300000_34.l1;
                ReadOnlyProperty readOnlyProperty = aIGuidanceComponent.k;
                KProperty<?>[] kPropertyArr = AIGuidanceComponent.s;
                AIChatStatusServiceLogic aIChatStatusServiceLogic = (AIChatStatusServiceLogic) readOnlyProperty.getValue(aIGuidanceComponent, kPropertyArr[2]);
                if (aIChatStatusServiceLogic != null) {
                    AIChatStatusServiceLogic.LJIILLIIL(aIChatStatusServiceLogic, ((AIGuidanceComponent) aCListenerS33S0300000_34.l1).LJII());
                }
                AIGuidanceComponent aIGuidanceComponent2 = (AIGuidanceComponent) aCListenerS33S0300000_34.l1;
                AIChatStatusServiceLogic aIChatStatusServiceLogic2 = (AIChatStatusServiceLogic) aIGuidanceComponent2.k.getValue(aIGuidanceComponent2, kPropertyArr[2]);
                if (aIChatStatusServiceLogic2 != null && (mutableLiveDataLJIIZILJ = aIChatStatusServiceLogic2.LJIIZILJ()) != null) {
                    IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(mutableLiveDataLJIIZILJ, AFLambdaS353S0000000_1.get$arr$(308)), (LifecycleOwner) ((AIGuidanceComponent) aCListenerS33S0300000_34.l1).c.get(LifecycleOwner.class, null), new AObjectS88S0200000_34((AIGuidanceComponent.GuidanceViewHolder) aCListenerS33S0300000_34.l2, (AIGuidanceComponent) aCListenerS33S0300000_34.l1, 7));
                }
            } else {
                ((AIGuidanceComponent.GuidanceViewHolder) aCListenerS33S0300000_34.l2).h2();
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = ((AIGuidanceComponent) aCListenerS33S0300000_34.l1).LJII().getConversationId();
                c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(((AIGuidanceComponent.GuidanceViewHolder) aCListenerS33S0300000_34.l2).a.getText().toString()));
                c1743650vMmLIZIZ.LIZ.LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION));
                c1743650vMmLIZIZ.LJII();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.res44.AIGuidanceComponent$GuidanceViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_respcard_AIGuidanceComponent$GuidanceViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$8(ACListenerS33S0300000_34 aCListenerS33S0300000_34, View view) throws JSONException {
        boolean z;
        long jLIZIZ;
        long jLIZJ;
        Integer numLJII;
        String text;
        Message message;
        Message message2 = ((C1707530uQW) aCListenerS33S0300000_34.l0).Y4;
        if (message2 != null && C1708980uSr.LJIIJ(message2)) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z || ((message = ((C1707530uQW) aCListenerS33S0300000_34.l0).Y4) != null && CommonExtKt.LJJJJJL(message))) {
            C1707560uQZ c1707560uQZ = ((C1707530uQW) aCListenerS33S0300000_34.l0).m5;
            long msgId = 0;
            if (c1707560uQZ != null) {
                jLIZIZ = c1707560uQZ.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            C1707560uQZ c1707560uQZ2 = ((C1707530uQW) aCListenerS33S0300000_34.l0).m5;
            if (c1707560uQZ2 != null) {
                jLIZJ = c1707560uQZ2.LIZJ();
            } else {
                jLIZJ = 0;
            }
            JSONObject jSONObject = new JSONObject();
            C1707530uQW c1707530uQW = (C1707530uQW) aCListenerS33S0300000_34.l0;
            jSONObject.put("format_card_req_id", C1709400uTX.LJIIIZ(c1707530uQW.Z2()));
            jSONObject.put("format_card_message_id", String.valueOf(c1707530uQW.Z2().getMsgId()));
            Bundle bundle = new Bundle();
            bundle.putString("log_extra", URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8"));
            Bundle bundle2 = new Bundle();
            JSONObject jSONObject2 = new JSONObject();
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS33S0300000_34.l1;
            C1707530uQW c1707530uQW2 = (C1707530uQW) aCListenerS33S0300000_34.l0;
            C573750MVm c573750MVm = (C573750MVm) aCListenerS33S0300000_34.l2;
            jSONObject2.put("query", objectRef.element);
            Message message3 = c1707530uQW2.Y4;
            if (message3 != null && (numLJII = C1708980uSr.LJII(message3)) != null && numLJII.intValue() == 2) {
                TextContent textContent = (TextContent) c573750MVm.LIZIZ;
                if (textContent == null || (text = textContent.getText()) == null) {
                    text = "";
                }
                jSONObject2.put("response", text);
            }
            bundle2.putString("enter_from", "chat");
            bundle2.putString("enter_method", "format_card");
            C1707530uQW c1707530uQW3 = (C1707530uQW) aCListenerS33S0300000_34.l0;
            FormatClickMsgLoggerLogic formatClickMsgLoggerLogic = c1707530uQW3.o5;
            if (formatClickMsgLoggerLogic != null) {
                Message message4 = c1707530uQW3.Y4;
                if (message4 != null) {
                    msgId = message4.getMsgId();
                }
                if (!Intrinsics.areEqual(formatClickMsgLoggerLogic.e.get(Long.valueOf(msgId)), Boolean.TRUE)) {
                    bundle.putString("sayhi_data", URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "UTF-8"));
                }
            }
            IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
            Context context = ((C1707530uQW) aCListenerS33S0300000_34.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iIMInternalFormatServiceLJ.enterFormat(context, jLIZJ, jLIZIZ, bundle, bundle2);
            C1707530uQW c1707530uQW4 = (C1707530uQW) aCListenerS33S0300000_34.l0;
            FormatClickMsgLoggerLogic formatClickMsgLoggerLogic2 = c1707530uQW4.o5;
            if (formatClickMsgLoggerLogic2 != null) {
                formatClickMsgLoggerLogic2.onEvent(new C1707580uQb(c1707530uQW4.Z2(), "chat", null));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS33S0300000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatCardViewHolder$bindCommon$2", "com_ss_android_ugc_aweme_im_format_viewholder_FormatCardViewHolder$bindCommon$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS33S0300000_34(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
