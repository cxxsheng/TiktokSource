package X;

import Y.AConsumerS100S0100000_13;
import Y.AObjectS738S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoClickType;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoEnterFrom;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.ExchangeAnswerRoute;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.fold.FoldStatus;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.manager.TickleRecallHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessageContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.EnterpriseChatReportClickApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.IMSendGuideToMayaMessageContentSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.RealNameCertClickSpan;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.TextGuideNoticeClickSpan;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.XrAbnormalTerminalSpan;
import com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.MyContentFeedbackAction;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.huolongguo.EnumTaskType;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.ABFullTestHuolongguoPad;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskDisableConfigSettings;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.RedPacketExchangeDownGradeSettings;
import com.ss.android.ugc.aweme.im.business.sleepremindpage.UserSleepReminderDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveNoticeWalletSchemaAppendParams;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextRecallRewriteExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.IMGuideToMayaServiceImpl;
import com.ss.android.ugc.aweme.im.service.guide2maya.IIMGuideToMayaService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneEnterMethod;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneNoticeType;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.IMClickUrlNoticeMobEventEnable;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.IIMNoticeClickSpanApi;
import com.ss.android.ugc.aweme.im.utils.ImDiggOperater;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581290MkG {
    public static final /* synthetic */ int LIZ = 0;

    public static C0MRP LIZ(final int i, final String uid, final String secUid, final Long l, Long l2, SystemContent.Key key, Function1 function1) {
        C0MRP c1732750v5C;
        final String string;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (key == null) {
            C0MRP c0mrp = new C0MRP(i, uid, secUid);
            c0mrp.e = function1;
            return c0mrp;
        }
        int action = key.getAction();
        if (action != 1 && action != 2) {
            if (action == 3) {
                c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkV
                    @Override // X.C0MRP
                    public final void LIZ(View widget, SystemContent.Key key2) {
                        Message message;
                        String strLJIIJJI;
                        C1733220v5x c1733220v5xLIZ;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Intrinsics.checkNotNullParameter(key2, "key");
                        if (widget.getTag() instanceof Bundle) {
                            Object tag = widget.getTag();
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.os.Bundle");
                            Serializable serializable = ((Bundle) tag).getSerializable("msg");
                            SystemContent systemContent = null;
                            if (serializable instanceof Message) {
                                message = (Message) serializable;
                            } else {
                                message = null;
                            }
                            User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                            if (curUser != null && !TextUtils.isEmpty(curUser.getUid()) && message != null && message.getSender() > 0) {
                                String conversationId = message.getConversationId();
                                long conversationShortId = message.getConversationShortId();
                                if (TextUtils.isEmpty(conversationId) && conversationShortId <= 0) {
                                    return;
                                }
                                try {
                                    JsonObject jsonObject = new JsonObject();
                                    jsonObject.addProperty("conversation_id", conversationId);
                                    jsonObject.addProperty("unique_id", curUser.getUid());
                                    strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.rep63", "ouscl", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    strLJIIJJI = "";
                                }
                                Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("owner_id", curUser.getUid()).appendQueryParameter("report_type", "im").appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI).appendQueryParameter("object_id", String.valueOf(message.getSender()));
                                InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
                                Context context = widget.getContext();
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                Intrinsics.checkNotNull(builderAppendQueryParameter);
                                securityCompliance.LIZIZ((Activity) context, builderAppendQueryParameter);
                                Object localCache = message.getLocalCache(1);
                                if (!(localCache instanceof BaseContent) || (c1733220v5xLIZ = (BaseContent) localCache) == null) {
                                    c1733220v5xLIZ = C576640Mcl.LIZ(message);
                                    Intrinsics.checkNotNullExpressionValue(c1733220v5xLIZ, "content(...)");
                                }
                                Object tag2 = widget.getTag();
                                Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.os.Bundle");
                                String string2 = ((BaseBundle) tag2).getString("uid");
                                if (c1733220v5xLIZ instanceof SystemContent) {
                                    systemContent = (SystemContent) c1733220v5xLIZ;
                                }
                                C1854550yFe.LLILL(string2, C1854550yFe.LLIL(systemContent), conversationId);
                                HashMap map = new HashMap();
                                map.put("enter_from", "chat");
                                map.put("enter_method", "click_notice");
                                map.put("process_id", C1854550yFe.LJJIIZ(conversationId));
                                map.put("conversation_id", conversationId);
                                C1866710yZG.LJFF("click_report", map);
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        Intrinsics.checkNotNullParameter(secUid, "secUid");
                    }
                };
            } else if (action != 4 && action != 6) {
                if (action == 5) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mb2
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            C575560Mb1.LIZ(widget.getContext(), key2.getName());
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 7) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkQ
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
                        /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
                        /* JADX WARN: Type inference failed for: r2v0, types: [X.0MkS] */
                        @Override // X.C0MRP
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(android.view.View r13, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key r14) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 259
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C581390MkQ.LIZ(android.view.View, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key):void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 8) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Maz
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            FragmentActivity fragmentActivity;
                            String str;
                            String str2;
                            Bundle bundle;
                            Serializable serializable;
                            Message message;
                            Serializable serializable2;
                            Message message2;
                            FragmentActivity fragmentActivity2;
                            Bundle bundle2;
                            BaseContent baseContent;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            if (!DefaultFlavorService.LIZIZ().LJJII()) {
                                C1745020vOz.LJIIIIZZ(widget.getContext(), DefaultFlavorService.LIZIZ().LJIJI(), 0, 12);
                                IMLog.i("MessageViewHelper", " click repacket action ,but flavor is not enable");
                                return;
                            }
                            Context context = widget.getContext();
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                if (platformAbility.getAwemeFund().LJJ()) {
                                    if (!platformAbility.getAwemeFund().LJJIIJ(fragmentActivity) && platformAbility.getAwemeFund().LJIIJJI(fragmentActivity)) {
                                        Map<String, String> extra = key2.getExtra();
                                        if (extra == null || (str = extra.get("order_no")) == null) {
                                            str = "";
                                        }
                                        Map<String, String> extra2 = key2.getExtra();
                                        if (extra2 == null || (str2 = extra2.get("sec_sender_uid")) == null) {
                                            str2 = null;
                                        }
                                        Object tag = widget.getTag();
                                        if (tag instanceof Bundle) {
                                            bundle = (Bundle) tag;
                                        } else {
                                            bundle = null;
                                        }
                                        if (bundle != null) {
                                            serializable = bundle.getSerializable("msg");
                                        } else {
                                            serializable = null;
                                        }
                                        if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                                            Object contentObj = message.getContentObj();
                                            if ((contentObj instanceof SystemContent) && (baseContent = (BaseContent) contentObj) != null && baseContent.getType() == 169) {
                                                C571100MLh.LIZ(message, true);
                                            }
                                            Object tag2 = widget.getTag();
                                            if ((tag2 instanceof Bundle) && (bundle2 = (Bundle) tag2) != null) {
                                                serializable2 = bundle2.getSerializable("msg");
                                            } else {
                                                serializable2 = null;
                                            }
                                            if (serializable2 instanceof Message) {
                                                message2 = (Message) serializable2;
                                            } else {
                                                message2 = null;
                                            }
                                            if (!TextUtils.isEmpty(str) && message2 != null) {
                                                InterfaceC1731900v3p awemeFund = platformAbility.getAwemeFund();
                                                String conversationId = message2.getConversationId();
                                                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                                awemeFund.LIZJ(conversationId, str, C568800MCl.LJIIIIZZ(str2), true);
                                                Context context2 = widget.getContext();
                                                if ((context2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context2) != null) {
                                                    platformAbility.getAwemeFund().LIZ(fragmentActivity2, message2, str);
                                                    return;
                                                }
                                                return;
                                            }
                                            IMLog.e("MessageViewHelper", "openRedPacketDetail orderNumber invalid");
                                            return;
                                        }
                                        return;
                                    }
                                    IMLog.e("MessageViewHelper", "openRedPacketDetail loading or view invalid");
                                    return;
                                }
                            }
                            IMLog.e("MessageViewHelper", "openRedPacketDetail service or activity null");
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 9) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mdv
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Serializable serializable;
                            Message message;
                            String str;
                            FragmentActivity fragmentActivity;
                            Bundle bundle;
                            C1719280ujT c1719280ujTLIZ;
                            GroupChatComponent groupChatComponent;
                            GroupChatPanelApiAdapter groupChatPanelApiAdapter;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Context context = widget.getContext();
                            String conversationId = null;
                            if ((context instanceof FragmentActivity) && (c1719280ujTLIZ = C1711330uWe.LIZ(context)) != null && (groupChatComponent = (GroupChatComponent) c1719280ujTLIZ.LJIILJJIL(GroupChatComponent.class)) != null && (groupChatPanelApiAdapter = groupChatComponent.h) != null && groupChatPanelApiAdapter.LIZIZ()) {
                                C1745020vOz.LJII(context, R.string.__res_0x7f114ad2, 0, 12);
                                return;
                            }
                            if (TextRecallRewriteExperiment.LIZ()) {
                                try {
                                    Object tag = widget.getTag();
                                    if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                        serializable = bundle.getSerializable("msg");
                                    } else {
                                        serializable = null;
                                    }
                                    if (serializable instanceof Message) {
                                        message = (Message) serializable;
                                    } else {
                                        message = null;
                                    }
                                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                    if (message != null) {
                                        conversationId = message.getConversationId();
                                    }
                                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                                    if (conversationLJII != null && conversationLJII.isThreadChat() && !ConversationExtKt.LLJZIJLIL(conversationLJII)) {
                                        C1745020vOz.LJIIIIZZ(context, context.getString(R.string.__res_0x7f114567, ImThreadConfigsSetting.LIZLLL()), 0, 12);
                                        return;
                                    }
                                    Context context2 = widget.getContext();
                                    if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                                        ((MutableLiveData) C577350Mdu.LIZ(fragmentActivity).a.getValue()).setValue(message);
                                    }
                                    if (conversationLJII != null) {
                                        boolean zIsGroupChat = conversationLJII.isGroupChat();
                                        String str2 = C1848800y6N.LIZ;
                                        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                                        if (zIsGroupChat) {
                                            str = "group";
                                        } else {
                                            str = "private";
                                        }
                                        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                                        c1849320y7D.LJJIFFI("chat_type", str);
                                        c1849320y7D.LJJIFFI("enter_from", "chat");
                                        C1866710yZG.LJFF("retext_message", c1849320y7D.builder());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.tex73", "ouscl", "java/lang/Exception", ProfileManager.VERSION);
                                    IMLog.e("MessageViewHelper", "rewrite recall text error");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 10) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.05f8
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            FragmentActivity fragmentActivity;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Context context = widget.getContext();
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                FragmentManager fragmentManagerLIZIZ = C1728220uxt.LIZIZ(12, widget);
                                C1448505ey c1448505ey = UserSleepReminderDialogFragment.Companion;
                                if (fragmentManagerLIZIZ == null) {
                                    fragmentManagerLIZIZ = fragmentActivity.getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(fragmentManagerLIZIZ, "getSupportFragmentManager(...)");
                                }
                                c1448505ey.getClass();
                                C1448505ey.LIZ(fragmentManagerLIZIZ);
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("enter_from", "chat");
                            c1849320y7D.LJJIFFI("click_position", "edit");
                            C1866710yZG.LJFF("sleep_alert_notice_click", c1849320y7D.builder());
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 16) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0LrK
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Serializable serializable;
                            Message message;
                            String str;
                            Bundle bundle;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            ClickUtils.LIZ.getClass();
                            if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                return;
                            }
                            Object tag = widget.getTag();
                            String conversationId = null;
                            if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                serializable = bundle.getSerializable("msg");
                            } else {
                                serializable = null;
                            }
                            if (serializable instanceof Message) {
                                message = (Message) serializable;
                            } else {
                                message = null;
                            }
                            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                            if (message != null) {
                                conversationId = message.getConversationId();
                            }
                            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                            if (conversationLJII != null) {
                                conversationLJII.isGroupChat();
                            }
                            Map<String, String> extra = key2.getExtra();
                            if (extra != null && (str = extra.get("server_message_id")) != null) {
                                C1731390v30 c1731390v30 = ExchangeAnswerRoute.Companion;
                                Context context = widget.getContext();
                                Long lValueOf = Long.valueOf(Long.parseLong(str));
                                c1731390v30.getClass();
                                C1731390v30.LIZLLL(context, lValueOf, message);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 11) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0LoY
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Serializable serializable;
                            Message message;
                            String str;
                            Bundle bundle;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Object tag = widget.getTag();
                            String str2 = null;
                            if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                serializable = bundle.getSerializable("msg");
                            } else {
                                serializable = null;
                            }
                            if (serializable instanceof Message) {
                                message = (Message) serializable;
                            } else {
                                message = null;
                            }
                            Map<String, String> extra = key2.getExtra();
                            if (extra != null && extra.containsKey("uri") && message != null) {
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 != null) {
                                    str = extra2.get("uri");
                                } else {
                                    str = null;
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 != null) {
                                    str2 = extra3.get("timestamp");
                                }
                                ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(message.getConversationId());
                                if (chatWallpaperHelperLIZ != null) {
                                    String conversationId = message.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                    if (str == null) {
                                        str = "";
                                    }
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    chatWallpaperHelperLIZ.LJIIJ(conversationId, str, str2);
                                    return;
                                }
                                IMLog.e("MessageViewHelper", "click share wallpaper, bug find chatWallpaperHelper is null");
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 12) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mks
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Serializable serializable;
                            Message message;
                            boolean z;
                            String strValueOf;
                            String str;
                            Bundle bundle;
                            Serializable serializable2;
                            Message message2;
                            String str2;
                            String str3;
                            String conversationId;
                            Bundle bundle2;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            String str4 = "";
                            String str5 = null;
                            if (key2.getExtra() != null) {
                                Object tag = widget.getTag();
                                if ((tag instanceof Bundle) && (bundle2 = (Bundle) tag) != null) {
                                    serializable2 = bundle2.getSerializable("msg");
                                } else {
                                    serializable2 = null;
                                }
                                if (serializable2 instanceof Message) {
                                    message2 = (Message) serializable2;
                                } else {
                                    message2 = null;
                                }
                                Map<String, String> extra = key2.getExtra();
                                if (extra != null) {
                                    str2 = extra.get("uid");
                                } else {
                                    str2 = null;
                                }
                                new C1854550yFe().LJIILIIL(str2, "chat", "click_name");
                                if (message2 == null || (message2.getMsgType() != 1 && message2.getMsgType() != 1006)) {
                                    str3 = "";
                                } else {
                                    str3 = "notice";
                                }
                                if (message2 != null) {
                                    conversationId = message2.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                C1748700vUv.LIZ.LJII(str2, conversationId, "", false, str3, null, "chat");
                            }
                            Object tag2 = widget.getTag();
                            if ((tag2 instanceof Bundle) && (bundle = (Bundle) tag2) != null) {
                                serializable = bundle.getSerializable("msg");
                            } else {
                                serializable = null;
                            }
                            if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                if (baseContentLIZ != null && baseContentLIZ.getType() == 170) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String str6 = "private";
                                if (z) {
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                                    String str7 = C1848800y6N.LIZ;
                                    String conversationId2 = message.getConversationId();
                                    if (conversationLJII == null) {
                                        str6 = null;
                                    } else if (!conversationLJII.isSingleChat()) {
                                        str6 = "group";
                                    }
                                    Map<String, String> extra2 = key2.getExtra();
                                    if (extra2 != null) {
                                        str5 = extra2.get("button_name");
                                    }
                                    C1848800y6N.LLII(str6, conversationId2, str5);
                                    return;
                                }
                                BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
                                if (baseContentLIZ2 == null || baseContentLIZ2.getType() != 180) {
                                    return;
                                }
                                if (!C20456814uR.LIZJ(message)) {
                                    str6 = "group";
                                }
                                if (!C20456814uR.LIZJ(message)) {
                                    strValueOf = "";
                                } else {
                                    strValueOf = String.valueOf(C1754620veT.LJ(message.getConversationId()));
                                }
                                String str8 = message.getExt().get("a:spring_notice_task_type");
                                if (str8 == null) {
                                    str8 = "";
                                }
                                String strLIZ = C1842380xw1.LIZ(StringsKt__StringNumberConversionsKt.toLongOrNull(str8));
                                String str9 = message.getExt().get("a:spring_notice_task_id");
                                if (str9 != null) {
                                    str4 = str9;
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 == null || (str = extra3.get("a:spring_notice_type")) == null || str.length() == 0) {
                                    str = message.getExt().get("a:spring_notice_type");
                                }
                                C1866710yZG.LJFF("sf_2024_chat_task_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("params_for_activity", "ug_activity"), TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "click_chat_notice"), TuplesKt.to("chat_type", str6), TuplesKt.to("to_user_id", strValueOf), TuplesKt.to("conversation_id", message.getConversationId()), TuplesKt.to("chat_game_type", strLIZ), TuplesKt.to("task_type", str8), TuplesKt.to("task_id", str4), TuplesKt.to("open_source", "open_by_click_notice"), TuplesKt.to("notice_type", str)));
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action == 14) {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0uvs
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Serializable serializable;
                            Message message;
                            List<String> listLIZIZ;
                            Bundle bundle;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Object tag = widget.getTag();
                            String conversationId = null;
                            if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                serializable = bundle.getSerializable("msg");
                            } else {
                                serializable = null;
                            }
                            if (serializable instanceof Message) {
                                message = (Message) serializable;
                            } else {
                                message = null;
                            }
                            Context context = widget.getContext();
                            if (message != null) {
                                conversationId = message.getConversationId();
                            }
                            if (context != null && conversationId != null) {
                                if (!C1726890uvk.LIZIZ()) {
                                    IMLog.i("onClickFinishNotice !isActivityOpen()");
                                    ToastUtils.showToast(context, "活动已结束");
                                    return;
                                }
                                C1726890uvk.LIZJ("activity_finish_group_notice_click", conversationId);
                                C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(conversationId);
                                if (c1726920uvnLIZ != null && (listLIZIZ = c1726920uvnLIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                                    C1726060uuP.LIZJ(listLIZIZ.get(0), "group_task", "smart_router");
                                } else {
                                    IMLog.i("onClickFinishNotice groupTaskSchemaList.isNullOrEmpty()");
                                }
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                } else if (action != 13 && action != 17 && action != 29 && action != 18) {
                    if (action == 15) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MCo
                            @Override // X.C0MRP
                            public final void LIZ(final View widget, SystemContent.Key key2) {
                                String str;
                                Serializable serializable;
                                Message message;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Map<String, String> extra = key2.getExtra();
                                if (extra != null) {
                                    str = extra.get("server_message_id");
                                } else {
                                    str = null;
                                }
                                Object tag = widget.getTag();
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    serializable = bundle.getSerializable("msg");
                                } else {
                                    serializable = null;
                                }
                                if (serializable instanceof Message) {
                                    message = (Message) serializable;
                                } else {
                                    message = null;
                                }
                                C1724700usD.LJIIL(message);
                                if (str != null && message != null) {
                                    String conversationId = message.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                    boolean z = ImDiggOperater.LIZ;
                                    if (ImDiggOperater.LIZ) {
                                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                                        if (longOrNull == null) {
                                            ImDiggOperater.LIZLLL(null, "msg_not_found");
                                            return;
                                        }
                                        Conversation conversationLIZIZ = C1754620veT.LIZ(conversationId).LIZIZ();
                                        if (conversationLIZIZ == null) {
                                            ImDiggOperater.LIZLLL(null, "conv_not_found");
                                            return;
                                        }
                                        Context context = widget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        final SessionInfo sessionInfo = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
                                        if (sessionInfo == null) {
                                            ImDiggOperater.LIZLLL(null, "session_info_not_found");
                                            return;
                                        } else {
                                            C1745320vPT.LIZ().LJFF(longOrNull.longValue(), conversationLIZIZ, new IRequestListener<Message>() { // from class: X.0MCp
                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onFailure(IMError iMError) {
                                                    ImDiggOperater.LIZLLL(null, "msg_not_found");
                                                }

                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onSuccess(Message message2) {
                                                    Message message3 = message2;
                                                    if (message3 == null) {
                                                        ImDiggOperater.LIZLLL(null, "msg_not_found");
                                                        return;
                                                    }
                                                    if (message3.isRecalled()) {
                                                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114cb7, 0, 12);
                                                        ImDiggOperater.LIZLLL(message3, "recalled_or_deleted");
                                                        return;
                                                    }
                                                    if (message3.isDeleted()) {
                                                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114caf, 0, 12);
                                                        ImDiggOperater.LIZLLL(message3, "recalled_or_deleted");
                                                        return;
                                                    }
                                                    View view = widget;
                                                    String strValueOf = String.valueOf(message3.getIndex());
                                                    SessionInfo sessionInfo2 = sessionInfo;
                                                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(message3);
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putString("enter_method", "like_share_notice");
                                                    bundle2.putInt("key_im_digg_notification_flag", 1);
                                                    C1732430v4g.LJFF(view, message3, strValueOf, true, null, sessionInfo2, listListOf, bundle2, false, false, C1732430v4g.LIZJ(message3, "chat", "like_share_notice"));
                                                }
                                            });
                                            return;
                                        }
                                    }
                                    return;
                                }
                                ImDiggOperater.LIZLLL(null, "msg_not_found");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 19) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mkn
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Message message;
                                String conversationId;
                                String conversationId2;
                                String conversationId3;
                                long conversationShortId;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Object tag = widget.getTag();
                                if (!(tag instanceof Bundle)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("tag=");
                                    sb.append(tag);
                                    C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 14);
                                    return;
                                }
                                Bundle bundle = (Bundle) tag;
                                Serializable serializable = bundle.getSerializable("msg");
                                Message message2 = null;
                                if (serializable instanceof Message) {
                                    message = (Message) serializable;
                                } else {
                                    message = null;
                                }
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                if (!(baseContentLIZ instanceof SystemContent)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("baseContent=");
                                    sb2.append(baseContentLIZ);
                                    C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb2)), false, false, 14);
                                    return;
                                }
                                String scene = ((SystemContent) baseContentLIZ).getScene();
                                if (message != null) {
                                    conversationId = message.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                C1854550yFe.LJJJJL(scene, conversationId);
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                if (message != null) {
                                    conversationId2 = message.getConversationId();
                                } else {
                                    conversationId2 = null;
                                }
                                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(c20433414qfLIZ.LJII(conversationId2), "MessageViewHelper.ClickSpan-handleB2CUrgeGuideClick");
                                if (iMUserLJIJJLI == null) {
                                    C559630LqQ.LIZLLL(new IllegalStateException("targetUser=null"), true);
                                    return;
                                }
                                C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                                if (message != null) {
                                    conversationId3 = message.getConversationId();
                                } else {
                                    conversationId3 = null;
                                }
                                if (c20433414qfLIZ2.LJII(conversationId3) == null) {
                                    C559630LqQ.LIZLLL(new IllegalStateException("conversation=null"), true);
                                    return;
                                }
                                Serializable serializable2 = bundle.getSerializable("last_non_system_msg");
                                if ((serializable2 instanceof Message) && (message2 = (Message) serializable2) != null) {
                                    String secUid2 = iMUserLJIJJLI.getSecUid();
                                    if (message != null) {
                                        conversationShortId = message.getConversationShortId();
                                    } else {
                                        conversationShortId = 0;
                                    }
                                    ChatRoomApiUtil.LIZ.b2cUrgeCommit(secUid2, conversationShortId, message2.getMsgId(), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS257S0300000_34(baseContentLIZ, message, widget, 17), 45), new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12(widget, 381), 45));
                                    return;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("lastNonSystemMessageSerializable=");
                                sb3.append(message2);
                                C559630LqQ.LIZLLL(new IllegalStateException(StringBuilderCache.release(sb3)), true);
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 20) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.05f9
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Bundle bundle;
                                Message message;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Object tag = widget.getTag();
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    Serializable serializable = bundle.getSerializable("msg");
                                    if (!(serializable instanceof Message) || (message = (Message) serializable) == null || C1723450uqC.LIZ().LJII(message.getConversationId()) == null) {
                                        return;
                                    }
                                    C1745020vOz.LJIIIIZZ(widget.getContext(), "已失效", 0, 12);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 26) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0v90
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                String str2;
                                EntryLightInteractionConf entryLightInteractionConfLIZ;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Map<String, String> extra = key2.getExtra();
                                String str3 = null;
                                if (extra != null) {
                                    str = extra.get("light_interaction_path");
                                } else {
                                    str = null;
                                }
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 != null) {
                                    str2 = extra2.get("sec_uid");
                                } else {
                                    str2 = null;
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 != null) {
                                    str3 = extra3.get("uid");
                                }
                                if (str != null && (entryLightInteractionConfLIZ = LightInteractionService.LIZIZ.LIZ(str, str2, null, false)) != null) {
                                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                                    C1735060v8v c1735060v8v = new C1735060v8v();
                                    c1735060v8v.LJFF(entryLightInteractionConfLIZ);
                                    c1735060v8v.LJIILIIL(str3);
                                    c1735060v8v.LJII(new C1382170lxk(true, 2));
                                    c1735060v8v.LJI(new C1734970v8m("click_chat_background_notice", null, null, null, null, false, true, null, null, true, null, null, null, null, null, null, null, 0, null, null, 1047998));
                                    lightInteractionService.LIZJ(c1735060v8v.LIZ());
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 30) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0vT0
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Serializable serializable;
                                Message message;
                                String conversationId;
                                String str;
                                boolean z;
                                String str2;
                                boolean z2;
                                IMUser iMUserLJIJJLI;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Object tag = widget.getTag();
                                String relationId = null;
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    serializable = bundle.getSerializable("msg");
                                } else {
                                    serializable = null;
                                }
                                if ((serializable instanceof Message) && (message = (Message) serializable) != null && (conversationId = message.getConversationId()) != null) {
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                                    C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                                    c1855070yGU.LJI().LJJIII().getValue();
                                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                    if (!(baseContentLIZ instanceof SystemContent)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("baseContent=");
                                        sb.append(baseContentLIZ);
                                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
                                        return;
                                    }
                                    SystemContent systemContent = (SystemContent) baseContentLIZ;
                                    String scene = systemContent.getScene();
                                    if (scene != null) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("activity_name", "incentive_chat");
                                        C1854550yFe.LJJJJLI(scene, message.getConversationId(), "", linkedHashMap);
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    Map<String, String> extra = key2.getExtra();
                                    if (extra != null) {
                                        str = extra.get("enter_from");
                                    } else {
                                        str = null;
                                    }
                                    linkedHashMap2.put("enter_from", str);
                                    if (conversationLJII != null && conversationLJII.isSingleChat()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z || ((iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "IncentiveChatClickSpan")) != null && iMUserLJIJJLI.getFollowStatus() == 2)) {
                                        if (systemContent.getType() == 237) {
                                            ChatRelation chatRelationLJJIJIL = c1855070yGU.LJI().LJJIJIL(conversationId);
                                            if (chatRelationLJJIJIL != null && chatRelationLJJIJIL.getRelationStatus() == 2) {
                                                Map<String, String> extra2 = key2.getExtra();
                                                if (extra2 != null) {
                                                    relationId = extra2.get("engage_schema");
                                                }
                                                Uri.Builder builderBuildUpon = Uri.parse(relationId).buildUpon();
                                                builderBuildUpon.appendQueryParameter("conversation_id", message.getConversationId());
                                                builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(message.getConversationShortId()));
                                                builderBuildUpon.appendQueryParameter("relation_id", chatRelationLJJIJIL.getRelationId());
                                                builderBuildUpon.appendQueryParameter("device_platform", "android");
                                                C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
                                                return;
                                            }
                                            Uri.Builder builderBuildUpon2 = Uri.parse(key2.getLink()).buildUpon();
                                            builderBuildUpon2.appendQueryParameter("conversation_id", message.getConversationId());
                                            builderBuildUpon2.appendQueryParameter("conversation_short_id", String.valueOf(message.getConversationShortId()));
                                            builderBuildUpon2.appendQueryParameter("device_platform", "android");
                                            if (chatRelationLJJIJIL != null) {
                                                builderBuildUpon2.appendQueryParameter("relation_id", chatRelationLJJIJIL.getRelationId());
                                            }
                                            C1726060uuP.LIZIZ(builderBuildUpon2.build().toString(), "jump_to_incentive_chat");
                                            return;
                                        }
                                        ChatRelation chatRelationLJJIJIL2 = c1855070yGU.LJI().LJJIJIL(conversationId);
                                        Map<String, String> extra3 = key2.getExtra();
                                        if (extra3 != null) {
                                            str2 = extra3.get("relation_id");
                                        } else {
                                            str2 = null;
                                        }
                                        if (chatRelationLJJIJIL2 == null || ((conversationLJII != null && conversationLJII.isGroupChat() && !Intrinsics.areEqual(chatRelationLJJIJIL2.getRelationId(), str2)) || chatRelationLJJIJIL2.getRelationStatus() != 2 || (conversationLJII != null && conversationLJII.isGroupChat() && !C1855640yHP.LIZ(chatRelationLJJIJIL2)))) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        String link = key2.getLink();
                                        if (!z2 && link != null && link.length() != 0) {
                                            if (chatRelationLJJIJIL2 != null) {
                                                relationId = chatRelationLJJIJIL2.getRelationId();
                                            }
                                            LIZLLL(conversationLJII, message, link, relationId, linkedHashMap2);
                                            return;
                                        } else {
                                            if (chatRelationLJJIJIL2 != null) {
                                                relationId = chatRelationLJJIJIL2.getRelationId();
                                            }
                                            LIZJ(key2, message, conversationLJII, relationId, linkedHashMap2);
                                            return;
                                        }
                                    }
                                    ChatRelation chatRelationLJJIJIL3 = c1855070yGU.LJI().LJJIJIL(conversationId);
                                    if (chatRelationLJJIJIL3 != null) {
                                        relationId = chatRelationLJJIJIL3.getRelationId();
                                    }
                                    LIZJ(key2, message, conversationLJII, relationId, linkedHashMap2);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }

                            public static void LIZIZ(Uri.Builder builder, Conversation conversation, Message message) {
                                String conversationId = message.getConversationId();
                                String strLJ = "";
                                if (conversationId == null) {
                                    conversationId = "";
                                }
                                builder.appendQueryParameter("conversation_id", conversationId);
                                if (conversation == null || conversation.isSingleChat()) {
                                    String strLIZ = C0FQE.LIZ();
                                    String conversationId2 = message.getConversationId();
                                    if (conversationId2 != null) {
                                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId2);
                                        Long l3 = null;
                                        if (conversationLJII == null || (strLJ = C11A6.LJII(conversationLJII)) == null || strLJ.length() <= 0) {
                                            Long lValueOf = Long.valueOf(C1754620veT.LJ(conversationId2));
                                            if (lValueOf.longValue() > 0) {
                                                l3 = lValueOf;
                                            }
                                            strLJ = C1749990vX0.LJ(l3);
                                        }
                                    }
                                    builder.appendQueryParameter("current_uid", strLIZ);
                                    builder.appendQueryParameter("opposite_uid", strLJ);
                                }
                                builder.appendQueryParameter("conversation_short_id", String.valueOf(message.getConversationShortId()));
                                builder.appendQueryParameter("click_time", String.valueOf(System.currentTimeMillis()));
                            }

                            public static void LIZJ(SystemContent.Key key2, Message message, Conversation conversation, String str, Map map) {
                                String str2;
                                String str3;
                                Map<String, String> extra = key2.getExtra();
                                if (extra == null || (str2 = extra.get("fallback_schema")) == null) {
                                    str2 = "";
                                }
                                if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                                    LIZLLL(conversation, message, str2, str, map);
                                    return;
                                }
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 != null && (str3 = extra2.get("wallet_schema")) != null) {
                                    Uri.Builder builderBuildUpon = Uri.parse(str3).buildUpon();
                                    builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
                                    builderBuildUpon.appendQueryParameter("device_platform", "android");
                                    builderBuildUpon.appendQueryParameter("is_from_notice", ProfileManager.VERSION);
                                    builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
                                    IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
                                    if (IMIncentiveMangoControlSettings.LIZ().LJII()) {
                                        Intrinsics.checkNotNull(builderBuildUpon);
                                        LIZIZ(builderBuildUpon, conversation, message);
                                    }
                                    if (((Boolean) IncentiveNoticeWalletSchemaAppendParams.LIZ.getValue()).booleanValue()) {
                                        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                            String str4 = (String) entry.getKey();
                                            String str5 = (String) entry.getValue();
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            builderBuildUpon.appendQueryParameter(str4, str5);
                                        }
                                        Intrinsics.checkNotNull(builderBuildUpon);
                                        if (str == null) {
                                            str = "";
                                        }
                                        HunterUtilsKt.addQueryParameter(builderBuildUpon, "relation_id", str);
                                    }
                                    C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
                                }
                            }

                            public static void LIZLLL(Conversation conversation, Message msg, String url, String str, Map map) {
                                Intrinsics.checkNotNullParameter(url, "url");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                                builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
                                builderBuildUpon.appendQueryParameter("device_platform", "android");
                                builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
                                IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
                                if (IMIncentiveMangoControlSettings.LIZ().LJII()) {
                                    Intrinsics.checkNotNull(builderBuildUpon);
                                    LIZIZ(builderBuildUpon, conversation, msg);
                                }
                                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                                while (true) {
                                    String str2 = "";
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Map.Entry entry = (Map.Entry) it.next();
                                    String str3 = (String) entry.getKey();
                                    String str4 = (String) entry.getValue();
                                    if (str4 != null) {
                                        str2 = str4;
                                    }
                                    builderBuildUpon.appendQueryParameter(str3, str2);
                                }
                                Intrinsics.checkNotNull(builderBuildUpon);
                                if (str == null) {
                                    str = "";
                                }
                                HunterUtilsKt.addQueryParameter(builderBuildUpon, "relation_id", str);
                                C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
                            }
                        };
                    } else if (action == 28) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mkc
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                String str2;
                                String str3;
                                Serializable serializable;
                                String conversationId;
                                Message message;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Map<String, String> extra = key2.getExtra();
                                if (extra != null) {
                                    str = extra.get("im_req_param");
                                } else {
                                    str = null;
                                }
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 != null) {
                                    str2 = extra2.get("biz_req_param");
                                } else {
                                    str2 = null;
                                }
                                if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
                                    return;
                                }
                                if (!NetworkStateManager.getInstance().LIZ()) {
                                    DuxToast.showText(widget.getContext(), R.string.__res_0x7f11b489);
                                    return;
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 != null && (str3 = extra3.get(Scene.SCENE_SERVICE)) != null) {
                                    Object tag = widget.getTag();
                                    if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                        serializable = bundle.getSerializable("msg");
                                    } else {
                                        serializable = null;
                                    }
                                    if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                                        conversationId = message.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    C1854550yFe.LJJJJL(str3, conversationId);
                                }
                                final WeakReference weakReference = new WeakReference(widget.getContext());
                                IIMNoticeClickSpanApi.LIZ.getClass();
                                C1831510xeU.LIZJ(IIMNoticeClickSpanApi.Companion.LIZIZ.getValue().notifyNoticeClickToServer(str, str2), new ApiObserver<BaseResponse>() { // from class: X.0FdZ
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super((LifecycleOwner) null);
                                    }

                                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        super.onError(e);
                                        IMLog.e("notifyNoticeClickToServer onError", e);
                                        Context context = weakReference.get();
                                        if (context != null) {
                                            if (e instanceof ApiServerException) {
                                                ApiServerException apiServerException = (ApiServerException) e;
                                                if (StringExtKt.isNotNullOrEmpty(apiServerException.getErrorMsg())) {
                                                    DuxToast.showText(context, apiServerException.getErrorMsg());
                                                    return;
                                                }
                                            }
                                            DuxToast.showText(context, R.string.__res_0x7f11452a);
                                        }
                                    }

                                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                                    public final void LIZJ(BaseResponse baseResponse) {
                                        Integer numValueOf;
                                        String str4;
                                        BaseResponse baseResponse2 = baseResponse;
                                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("notifyNoticeClickToServer failed, status_code=");
                                            String str5 = null;
                                            if (baseResponse2 != null) {
                                                numValueOf = Integer.valueOf(baseResponse2.status_code);
                                            } else {
                                                numValueOf = null;
                                            }
                                            sb.append(numValueOf);
                                            sb.append(", status_msg=");
                                            if (baseResponse2 != null) {
                                                str5 = baseResponse2.status_msg;
                                            }
                                            sb.append(str5);
                                            IMLog.LIZJ(StringBuilderCache.release(sb));
                                            Context context = weakReference.get();
                                            if (context != null && (str4 = baseResponse2.status_msg) != null && str4.length() > 0) {
                                                DuxToast.showText(context, baseResponse2.status_msg);
                                                return;
                                            }
                                            return;
                                        }
                                        Context context2 = weakReference.get();
                                        if (context2 == null) {
                                            return;
                                        }
                                        DuxToast.showText(context2, R.string.__res_0x7f11452a);
                                    }
                                }, null);
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 31) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkL
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                InterfaceC581370MkO interfaceC581370MkOLJIIIZ = C20553215Nv.LIZIZ.LJIIIZ();
                                key2.getAction();
                                key2.getExtra();
                                interfaceC581370MkOLJIIIZ.LJ(widget);
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 32) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0LrI
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Serializable serializable;
                                Message message;
                                String conversationId;
                                String str;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                ClickUtils.LIZ.getClass();
                                if (NoDoubleClickUtils.isDoubleClick(widget)) {
                                    return;
                                }
                                Object tag = widget.getTag();
                                Object objValueOf = null;
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    serializable = bundle.getSerializable("msg");
                                } else {
                                    serializable = null;
                                }
                                if ((serializable instanceof Message) && (message = (Message) serializable) != null && (conversationId = message.getConversationId()) != null) {
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                                    if (IMMsgSupportBubbleExp.LIZ()) {
                                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                        Context context = widget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        HashMap<String, String> map = new HashMap<>();
                                        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "SingleChatBGBBlock");
                                        if (iMUserLJIJJLI != null) {
                                            objValueOf = Integer.valueOf(iMUserLJIJJLI.getFollowStatus());
                                        }
                                        map.put("relation_tag", String.valueOf(objValueOf));
                                        map.put("enter_from", "notice");
                                        if (C20456814uR.LIZIZ(message)) {
                                            str = "group";
                                        } else {
                                            str = "private";
                                        }
                                        map.put("chat_type", str);
                                        String conversationId2 = message.getConversationId();
                                        conversationId2.toString();
                                        map.put("conversation_id", conversationId2);
                                        map.put("to_user_id", ConversationExtKt.LJIL(conversationLJII));
                                        iChatRoomServiceLIZIZ.LJIL(context, conversationId, map);
                                        return;
                                    }
                                    if (C1754270vdu.LIZIZ().LJLLJ()) {
                                        IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
                                        Context context2 = widget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                        iChatRoomServiceLIZIZ2.LLJ(context2, conversationId, "notice");
                                        return;
                                    }
                                    Map<String, String> extra = key2.getExtra();
                                    if (extra != null) {
                                        objValueOf = extra.get("downgrade_page");
                                    }
                                    if (Intrinsics.areEqual(objValueOf, ProfileManager.VERSION)) {
                                        C1754270vdu.LJFF().LJJIJ(conversationId);
                                        return;
                                    }
                                    IChatRoomService iChatRoomServiceLIZIZ3 = C1754270vdu.LIZIZ();
                                    Context context3 = widget.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    iChatRoomServiceLIZIZ3.LJJI(context3, conversationId, "notice", 237, null);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 34) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkH
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Context context = widget.getContext();
                                Map<String, String> extra = key2.getExtra();
                                if (extra != null) {
                                    str = extra.get("clipboard");
                                } else {
                                    str = null;
                                }
                                Options.copyToClipboard(context, str, "bpea-im_system_notice_copy");
                                UIUtils.displayToast(widget.getContext(), R.string.__res_0x7f111f2e);
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 100001) {
                        c1732750v5C = new TextGuideNoticeClickSpan(i, uid, secUid);
                    } else if (action == 35) {
                        if (l2 == null || (string = l2.toString()) == null) {
                            string = "";
                        }
                        c1732750v5C = new C0MRP(i, uid, secUid, string, l) { // from class: X.0Mk8
                            public final Long f;
                            public final String g;

                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                long jLongValue;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                super.LIZ(widget, key2);
                                HashMap map = new HashMap();
                                map.put("a:voip_room_id", "0");
                                map.put("enter_from", "chat");
                                map.put("enter_method", "co_play");
                                Map<String, String> extra = key2.getExtra();
                                ArrayList arrayList = null;
                                if (extra != null) {
                                    str = extra.get("user_list");
                                } else {
                                    str = null;
                                }
                                List list = (List) GsonProtectorUtils.fromJson(com.bytedance.im.core.internal.utils.GsonUtil.getGson(), str, new TypeToken<ArrayList<IMUser>>() { // from class: X.08BW
                                }.getType());
                                if (list != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        String secUid2 = ((IMContact) it.next()).getSecUid();
                                        if (secUid2 != null) {
                                            arrayList.add(secUid2);
                                        }
                                    }
                                }
                                Activity activityLJ = C1740710vI2.LJ();
                                if (activityLJ == null) {
                                    return;
                                }
                                IIMContactSelectPanelService contactSelectPanelService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getContactSelectPanelService();
                                Long l3 = this.f;
                                if (l3 != null) {
                                    jLongValue = l3.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                contactSelectPanelService.enterChooseContactForInjectUsers(activityLJ, map, jLongValue, this.g, "30", 16, null, new Pair<>("上次一起看的用户", "最近分享"), arrayList, null);
                                C1854550yFe.LJJJLL("chat", "click");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                                Intrinsics.checkNotNullParameter(string, "convShortId");
                                this.f = l;
                                this.g = string;
                            }
                        };
                    } else if (action == 36) {
                        c1732750v5C = new RealNameCertClickSpan(i, uid, secUid);
                    } else if (action == 100004) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkP
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                String str2;
                                String str3;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                IIMGuideToMayaService iIMGuideToMayaServiceLJFF = IMGuideToMayaServiceImpl.LJFF();
                                Map<String, String> extra = key2.getExtra();
                                String str4 = null;
                                if (extra != null) {
                                    str = extra.get("conversation_id");
                                } else {
                                    str = null;
                                }
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 != null) {
                                    str2 = extra2.get("schema");
                                } else {
                                    str2 = null;
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 != null) {
                                    str3 = extra3.get("toast");
                                } else {
                                    str3 = null;
                                }
                                iIMGuideToMayaServiceLJFF.LIZLLL(str, str2, str3);
                                Map<String, String> extra4 = key2.getExtra();
                                if (extra4 != null) {
                                    str4 = extra4.get("source");
                                }
                                C1866710yZG.LJFF("click_chat_notice", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("notice_type", str4)));
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uidInString");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 40) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkK
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Bundle bundle;
                                Message message;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Object tag = widget.getTag();
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    Serializable serializable = bundle.getSerializable("msg");
                                    if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                                        TickleRecallHelper tickleRecallHelper = new TickleRecallHelper();
                                        Context context = widget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        tickleRecallHelper.LIZJ(context, message, false);
                                    }
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 37) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mlf
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Message message;
                                String str;
                                Activity activity;
                                String str2;
                                Map<String, String> ext;
                                String conversationId;
                                String str3;
                                String conversationId2;
                                Pair<Message, List<Message>> next;
                                ListLogicApi listLogicApi;
                                Map<String, String> ext2;
                                String str4;
                                Map<String, String> ext3;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Object tag = widget.getTag();
                                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.os.Bundle");
                                Serializable serializable = ((Bundle) tag).getSerializable("msg");
                                List<Message> second = null;
                                if (serializable instanceof Message) {
                                    message = (Message) serializable;
                                } else {
                                    message = null;
                                }
                                if (message != null && (ext3 = message.getExt()) != null) {
                                    str = ext3.get("fold_status");
                                } else {
                                    str = null;
                                }
                                Context context = widget.getContext();
                                if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                                    Fragment fragmentLJJJIL = C1754270vdu.LIZIZ().LJJJIL(activity, true, true);
                                    if (fragmentLJJJIL == null) {
                                        IMLog2.LIZJ(IMModuleTag.FOLD_MSG, "FoldMsgActionClickSpan, chatFragment null");
                                        return;
                                    }
                                    FoldStatus foldStatus = FoldStatus.FOLD;
                                    if (Intrinsics.areEqual(str, foldStatus.getValue())) {
                                        str2 = "expand";
                                    } else {
                                        str2 = "fold";
                                    }
                                    C582190Mli c582190MliLIZ = C582170Mlg.LIZ(fragmentLJJJIL);
                                    if (Intrinsics.areEqual(str, foldStatus.getValue())) {
                                        Map<String, String> ext4 = message.getExt();
                                        if (ext4 != null) {
                                            ext4.put("fold_status", FoldStatus.EXPAND.getValue());
                                        }
                                    } else if (Intrinsics.areEqual(str, FoldStatus.EXPAND.getValue()) && (ext = message.getExt()) != null) {
                                        ext.put("fold_status", foldStatus.getValue());
                                    }
                                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                    if (message != null) {
                                        conversationId = message.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                                    String str5 = C1848800y6N.LIZ;
                                    if (message != null && C20456814uR.LIZIZ(message)) {
                                        str3 = "group";
                                    } else {
                                        str3 = "private";
                                    }
                                    if (message != null) {
                                        conversationId2 = message.getConversationId();
                                    } else {
                                        conversationId2 = null;
                                    }
                                    String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
                                    String str6 = "";
                                    if (strLJJJI == null) {
                                        strLJJJI = "";
                                    }
                                    String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
                                    String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
                                    if (strLJJLIIIJLLLLLLLZ == null) {
                                        strLJJLIIIJLLLLLLLZ = "";
                                    }
                                    if (message != null && (ext2 = message.getExt()) != null && (str4 = ext2.get("fold_msg_count")) != null) {
                                        str6 = str4;
                                    }
                                    C1848800y6N.LLIIIILZ(str3, conversationId2, str6, str2, strLJJJI, strLJJJJ, strLJJLIIIJLLLLLLLZ);
                                    if (c582190MliLIZ != null && message != null) {
                                        String extValue = message.getExtValue("fold_status");
                                        IMModuleTag iMModuleTag = IMModuleTag.FOLD_MSG;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onFoldMsgStatusChange msgId = ");
                                        sb.append(message.getMsgId());
                                        sb.append(", foldStatus = ");
                                        sb.append(extValue);
                                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                        Iterator<Pair<Message, List<Message>>> it = c582190MliLIZ.a.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (Intrinsics.areEqual(next.getFirst().getUuid(), message.getUuid())) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        Pair<Message, List<Message>> pair = next;
                                        if (pair != null) {
                                            second = pair.getSecond();
                                        }
                                        if (Intrinsics.areEqual(extValue, FoldStatus.FOLD.getValue())) {
                                            ListLogicApi listLogicApi2 = c582190MliLIZ.d;
                                            if (listLogicApi2 != null) {
                                                listLogicApi2.refresh(second, -1, "IMMsgFoldViewModel");
                                                return;
                                            }
                                            return;
                                        }
                                        if (!Intrinsics.areEqual(extValue, FoldStatus.EXPAND.getValue()) || (listLogicApi = c582190MliLIZ.d) == null) {
                                            return;
                                        }
                                        listLogicApi.refresh(second, -1, "IMMsgFoldViewModel");
                                        return;
                                    }
                                    return;
                                }
                                IMLog2.LIZJ(IMModuleTag.FOLD_MSG, "FoldMsgActionClickSpan, activity null");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 38) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0Mkk
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                Serializable serializable;
                                Message message;
                                SystemContent systemContent;
                                String scene;
                                SystemContent systemContent2;
                                String scene2;
                                BaseContent baseContent;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Activity validTopActivity = ActivityStack.getValidTopActivity();
                                if (validTopActivity == null) {
                                    IMLog2.LIZJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: current activity is null");
                                    return;
                                }
                                Object tag = widget.getTag();
                                JsonElement jsonTree = null;
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    serializable = bundle.getSerializable("msg");
                                } else {
                                    serializable = null;
                                }
                                if ((serializable instanceof Message) && (message = (Message) serializable) != null) {
                                    final String conversationId = message.getConversationId();
                                    if (conversationId == null) {
                                        IMLog2.LIZJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: current message conversation id is null");
                                        return;
                                    }
                                    Object contentObj = message.getContentObj();
                                    if ((contentObj instanceof SystemContent) && (systemContent = (SystemContent) contentObj) != null && (scene = systemContent.getScene()) != null) {
                                        Object obj = ((Map) IMSendGuideToMayaMessageContentSettings.LIZIZ.getValue()).get(scene);
                                        if (obj != null) {
                                            jsonTree = SerializeUtilKt.toJsonTree(obj);
                                        }
                                        final ShareWebContent shareWebContent = (ShareWebContent) GsonUtil.LJI(jsonTree, ShareWebContent.class);
                                        if (shareWebContent == null) {
                                            IMLog2.LIZJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: current message content parse fail");
                                            return;
                                        }
                                        Object contentObj2 = message.getContentObj();
                                        if ((contentObj2 instanceof SystemContent) && (systemContent2 = (SystemContent) contentObj2) != null && (scene2 = systemContent2.getScene()) != null) {
                                            boolean z = true;
                                            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("notice_type", scene2));
                                            Object contentObj3 = message.getContentObj();
                                            if ((contentObj3 instanceof SystemContent) && (baseContent = (BaseContent) contentObj3) != null && baseContent.getType() == 264) {
                                                IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
                                                String strValueOf = String.valueOf(message.getSender());
                                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                                boolean zAreEqual = Intrinsics.areEqual(strValueOf, platformAbility.getAccount().getCurUserId());
                                                if (platformAbility.getApplication().getAppVersionCode() <= 0) {
                                                    z = false;
                                                }
                                                iIMFlavorServiceLIZIZ.LJII(mapMutableMapOf, zAreEqual, z);
                                            }
                                            C1866710yZG.LJFF("click_chat_notice", mapMutableMapOf);
                                        }
                                        new C2348771Gq8(validTopActivity, new InterfaceC2348781Gq9() { // from class: X.0Mkl
                                            @Override // X.InterfaceC2348781Gq9
                                            public final void sendMsg() {
                                                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                                                c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                                                c1743650vMmLIZIZ.LJIIJ(shareWebContent);
                                                c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Mkm
                                                    @Override // X.InterfaceC1754480veF
                                                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                                                    }

                                                    @Override // X.InterfaceC1754480veF
                                                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message2) {
                                                    }

                                                    @Override // X.InterfaceC1709990uUU
                                                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                                                    }

                                                    @Override // X.InterfaceC1709990uUU
                                                    public final void LIZ(Conversation conversation, Message message2) {
                                                        IMLog2.LJIIJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: send success", null);
                                                    }

                                                    @Override // X.InterfaceC1709990uUU
                                                    public final void LIZIZ(Conversation conversation, Message message2, IMError iMError) {
                                                        String statusMsg;
                                                        String checkMsg;
                                                        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("on click send guide to maya message span: send failed, ");
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("status: ");
                                                        String str = "null";
                                                        if (iMError == null || (statusMsg = iMError.getStatusMsg()) == null) {
                                                            statusMsg = "null";
                                                        }
                                                        sb2.append(statusMsg);
                                                        sb2.append(", ");
                                                        sb.append(StringBuilderCache.release(sb2));
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("check: ");
                                                        if (iMError != null && (checkMsg = iMError.getCheckMsg()) != null) {
                                                            str = checkMsg;
                                                        }
                                                        sb3.append(str);
                                                        sb.append(StringBuilderCache.release(sb3));
                                                        String strRelease = StringBuilderCache.release(sb);
                                                        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                                                        IMLog2.LIZJ(iMModuleTag, strRelease);
                                                    }
                                                });
                                            }
                                        }).sendMsg();
                                        return;
                                    }
                                    IMLog2.LIZJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: current message scene is null");
                                    return;
                                }
                                IMLog2.LIZJ(IMModuleTag.GuideMaya, "on click send guide to maya message span: current message is null");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uIDInString");
                                Intrinsics.checkNotNullParameter(secUid, "secUID");
                            }
                        };
                    } else if (action == 39) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0uoz
                            @Override // X.C0MRP
                            public final void LIZ(View widget, SystemContent.Key key2) {
                                String str;
                                Serializable serializable;
                                String conversationId;
                                String conversationId2;
                                String strLJIL;
                                String str2;
                                String str3;
                                Message message;
                                Bundle bundle;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Map<String, String> extra = key2.getExtra();
                                String value = "";
                                if (extra == null || (str = extra.get("notice_type")) == null) {
                                    str = "";
                                }
                                Object tag = widget.getTag();
                                String str4 = null;
                                if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
                                    serializable = bundle.getSerializable("msg");
                                } else {
                                    serializable = null;
                                }
                                if (!(serializable instanceof Message) || (message = (Message) serializable) == null || (conversationId = message.getConversationId()) == null) {
                                    conversationId = "";
                                }
                                SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(conversationId);
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                if (sessionInfoLJJIJ != null) {
                                    conversationId2 = sessionInfoLJJIJ.getConversationId();
                                } else {
                                    conversationId2 = null;
                                }
                                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
                                if (conversationLJII == null || !conversationLJII.isSingleChat()) {
                                    strLJIL = "";
                                } else {
                                    strLJIL = ConversationExtKt.LJIL(conversationLJII);
                                }
                                if (sessionInfoLJJIJ != null && sessionInfoLJJIJ.getLoadingByHalfScreen()) {
                                    str2 = "chat_half";
                                } else {
                                    str2 = "chat";
                                }
                                Map<String, String> extra2 = key2.getExtra();
                                if (extra2 == null || (str3 = extra2.get("media_type")) == null) {
                                    str3 = "";
                                }
                                XrMobRingToneNoticeType xrMobRingToneNoticeType = XrMobRingToneNoticeType.COLD_START;
                                if (Intrinsics.areEqual(str, xrMobRingToneNoticeType.getValue())) {
                                    value = XrMobRingToneEnterMethod.COLD_START_NOTICE.getValue();
                                } else if (Intrinsics.areEqual(str, XrMobRingToneNoticeType.TUID_SET.getValue())) {
                                    value = XrMobRingToneEnterMethod.TUID_SET_NOTICE.getValue();
                                } else if (Intrinsics.areEqual(str, XrMobRingToneNoticeType.LIKE_RINGTONE.getValue())) {
                                    value = XrMobRingToneEnterMethod.LIKE_RINGTONE_NOTICE.getValue();
                                }
                                Map<String, String> extra3 = key2.getExtra();
                                if (extra3 != null) {
                                    str4 = extra3.get("music_id");
                                }
                                JumpRingToneParams jumpRingToneParams = new JumpRingToneParams(str4, str2, value, str, str3, strLJIL);
                                if (Intrinsics.areEqual(str, XrMobRingToneNoticeType.TUID_SET.getValue())) {
                                    PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJI(widget.getContext(), jumpRingToneParams);
                                } else if (Intrinsics.areEqual(str, xrMobRingToneNoticeType.getValue())) {
                                    PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIJL(widget.getContext(), jumpRingToneParams);
                                } else if (Intrinsics.areEqual(str, XrMobRingToneNoticeType.LIKE_RINGTONE.getValue())) {
                                    PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJI(widget.getContext(), jumpRingToneParams);
                                }
                                String str5 = C1848800y6N.LIZ;
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJJIFFI("media_type", str3);
                                c1849320y7D.LJJIFFI("notice_type", str);
                                c1849320y7D.LJJIFFI("enter_from", str2);
                                c1849320y7D.LJJIFFI("to_user_id", strLJIL);
                                C1866710yZG.LJFF("chat_call_ringtone_notice_click", c1849320y7D.builder());
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uIDInString");
                                Intrinsics.checkNotNullParameter(secUid, "secUID");
                            }
                        };
                    } else if (action == 41) {
                        c1732750v5C = new XrAbnormalTerminalSpan(i, uid, secUid);
                    } else if (action == 42) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0LsR
                            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
                            @Override // X.C0MRP
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(android.view.View r14, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key r15) {
                                /*
                                    r13 = this;
                                    java.lang.String r0 = "widget"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                    java.lang.String r0 = "key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                                    com.bytedance.ies.ugc.aha.util.ui.ClickUtils r0 = com.bytedance.ies.ugc.aha.util.ui.ClickUtils.LIZ
                                    r0.getClass()
                                    boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r14)
                                    if (r0 == 0) goto L16
                                    return
                                L16:
                                    java.lang.Object r1 = r14.getTag()
                                    boolean r0 = r1 instanceof android.os.Bundle
                                    r2 = 0
                                    if (r0 == 0) goto Laf
                                    android.os.Bundle r1 = (android.os.Bundle) r1
                                    if (r1 == 0) goto Laf
                                    java.lang.String r0 = "msg"
                                    java.io.Serializable r8 = r1.getSerializable(r0)
                                L29:
                                    boolean r0 = r8 instanceof com.bytedance.im.core.model.Message
                                    if (r0 == 0) goto Lac
                                    com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
                                    if (r8 == 0) goto Lad
                                    long r0 = r8.getConversationShortId()
                                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                                L39:
                                    java.lang.String r6 = java.lang.String.valueOf(r0)
                                    X.14qf r0 = X.C1723450uqC.LIZ()
                                    if (r8 == 0) goto L47
                                    java.lang.String r2 = r8.getConversationId()
                                L47:
                                    com.bytedance.im.core.model.Conversation r7 = r0.LJII(r2)
                                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp.LIZIZ()
                                    java.lang.String r1 = "getContext(...)"
                                    if (r0 == 0) goto Lb2
                                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp.LIZJ()
                                    if (r0 != 0) goto Lb2
                                    com.ss.android.ugc.aweme.im.internal.IChatRoomService r5 = X.C1754270vdu.LIZIZ()
                                    android.content.Context r4 = r14.getContext()
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
                                    java.util.HashMap r2 = new java.util.HashMap
                                    r2.<init>()
                                    java.lang.String r1 = "enter_from"
                                    java.lang.String r0 = "decorate_notice"
                                    r2.put(r1, r0)
                                    java.lang.String r3 = ""
                                    if (r8 == 0) goto L7a
                                    java.lang.String r1 = r8.getConversationId()
                                    if (r1 != 0) goto L7b
                                L7a:
                                    r1 = r3
                                L7b:
                                    java.lang.String r0 = "conversation_id"
                                    r2.put(r0, r1)
                                    if (r8 == 0) goto La9
                                    boolean r1 = X.C20456814uR.LIZIZ(r8)
                                    r0 = 1
                                    if (r1 != r0) goto La9
                                    java.lang.String r1 = "1"
                                L8b:
                                    java.lang.String r0 = "is_group_con"
                                    r2.put(r0, r1)
                                    r5.LJJIJL(r4, r6, r2)
                                    X.0uXp r2 = new X.0uXp
                                    if (r7 == 0) goto L9e
                                    java.lang.String r0 = r7.getConversationId()
                                    if (r0 == 0) goto L9e
                                    r3 = r0
                                L9e:
                                    java.lang.String r1 = "finish_decoreate"
                                    java.lang.String r0 = "click"
                                    r2.<init>(r3, r1, r0)
                                    r2.report()
                                    return
                                La9:
                                    java.lang.String r1 = "0"
                                    goto L8b
                                Lac:
                                    r8 = r2
                                Lad:
                                    r0 = r2
                                    goto L39
                                Laf:
                                    r8 = r2
                                    goto L29
                                Lb2:
                                    com.bytedance.dux.toast.DuxToastV2 r2 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                                    android.content.Context r3 = r14.getContext()
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                                    java.lang.String r4 = "功能暂未开放"
                                    r5 = 0
                                    r7 = 0
                                    r11 = 252(0xfc, float:3.53E-43)
                                    r6 = r5
                                    r8 = r7
                                    r9 = r5
                                    r10 = r7
                                    r12 = r5
                                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C560880LsR.LIZ(android.view.View, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key):void");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else if (action == 43) {
                        c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0LsS
                            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
                            @Override // X.C0MRP
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(android.view.View r14, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key r15) {
                                /*
                                    r13 = this;
                                    java.lang.String r0 = "widget"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                    java.lang.String r0 = "key"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                                    com.bytedance.ies.ugc.aha.util.ui.ClickUtils r0 = com.bytedance.ies.ugc.aha.util.ui.ClickUtils.LIZ
                                    r0.getClass()
                                    boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r14)
                                    if (r0 == 0) goto L16
                                    return
                                L16:
                                    java.lang.Object r1 = r14.getTag()
                                    boolean r0 = r1 instanceof android.os.Bundle
                                    r2 = 0
                                    if (r0 == 0) goto Lc1
                                    android.os.Bundle r1 = (android.os.Bundle) r1
                                    if (r1 == 0) goto Lc1
                                    java.lang.String r0 = "msg"
                                    java.io.Serializable r8 = r1.getSerializable(r0)
                                L29:
                                    boolean r0 = r8 instanceof com.bytedance.im.core.model.Message
                                    if (r0 == 0) goto Lbd
                                    com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
                                    if (r8 == 0) goto Lbe
                                    long r0 = r8.getConversationShortId()
                                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                                L39:
                                    java.lang.String r6 = java.lang.String.valueOf(r0)
                                    X.14qf r0 = X.C1723450uqC.LIZ()
                                    if (r8 == 0) goto L47
                                    java.lang.String r2 = r8.getConversationId()
                                L47:
                                    com.bytedance.im.core.model.Conversation r9 = r0.LJII(r2)
                                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp.LIZIZ()
                                    java.lang.String r1 = "getContext(...)"
                                    if (r0 == 0) goto Lc5
                                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp.LIZJ()
                                    if (r0 != 0) goto Lc5
                                    java.util.Map r0 = r15.getExtra()
                                    if (r0 == 0) goto Lc4
                                    java.lang.String r7 = "target_bubble_id"
                                    java.lang.Object r3 = r0.get(r7)
                                    if (r3 == 0) goto Lc4
                                    com.ss.android.ugc.aweme.im.internal.IChatRoomService r5 = X.C1754270vdu.LIZIZ()
                                    android.content.Context r4 = r14.getContext()
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
                                    java.util.HashMap r2 = new java.util.HashMap
                                    r2.<init>()
                                    java.lang.String r1 = "enter_from"
                                    java.lang.String r0 = "change_notice"
                                    r2.put(r1, r0)
                                    r2.put(r7, r3)
                                    java.lang.String r3 = ""
                                    if (r8 == 0) goto L8b
                                    java.lang.String r1 = r8.getConversationId()
                                    if (r1 != 0) goto L8c
                                L8b:
                                    r1 = r3
                                L8c:
                                    java.lang.String r0 = "conversation_id"
                                    r2.put(r0, r1)
                                    if (r8 == 0) goto Lba
                                    boolean r1 = X.C20456814uR.LIZIZ(r8)
                                    r0 = 1
                                    if (r1 != r0) goto Lba
                                    java.lang.String r1 = "1"
                                L9c:
                                    java.lang.String r0 = "is_group_con"
                                    r2.put(r0, r1)
                                    r5.LJJIJL(r4, r6, r2)
                                    X.0uXp r2 = new X.0uXp
                                    if (r9 == 0) goto Laf
                                    java.lang.String r0 = r9.getConversationId()
                                    if (r0 == 0) goto Laf
                                    r3 = r0
                                Laf:
                                    java.lang.String r1 = "finish_change"
                                    java.lang.String r0 = "click"
                                    r2.<init>(r3, r1, r0)
                                    r2.report()
                                    return
                                Lba:
                                    java.lang.String r1 = "0"
                                    goto L9c
                                Lbd:
                                    r8 = r2
                                Lbe:
                                    r0 = r2
                                    goto L39
                                Lc1:
                                    r8 = r2
                                    goto L29
                                Lc4:
                                    return
                                Lc5:
                                    com.bytedance.dux.toast.DuxToastV2 r2 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                                    android.content.Context r3 = r14.getContext()
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                                    java.lang.String r4 = "功能暂未开放"
                                    r5 = 0
                                    r7 = 0
                                    r11 = 252(0xfc, float:3.53E-43)
                                    r6 = r5
                                    r8 = r7
                                    r9 = r5
                                    r10 = r7
                                    r12 = r5
                                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C560890LsS.LIZ(android.view.View, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key):void");
                            }

                            {
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(secUid, "secUid");
                            }
                        };
                    } else {
                        c1732750v5C = new C0MRP(i, uid, secUid);
                    }
                } else {
                    c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0MkM
                        @Override // X.C0MRP
                        public final void LIZ(View widget, SystemContent.Key key2) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Intrinsics.checkNotNullParameter(key2, "key");
                            C20553215Nv.LIZIZ.LJIIIZ().LIZJ(key2.getAction(), widget, key2.getExtra());
                        }

                        {
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                        }
                    };
                }
            } else {
                c1732750v5C = new C0MRP(i, uid, secUid) { // from class: X.0vSH
                    @Override // X.C0MRP
                    public final void LIZ(View widget, SystemContent.Key key2) throws NumberFormatException {
                        String str;
                        Map<String, String> extra;
                        String str2;
                        String str3;
                        String link;
                        String scene;
                        String scene2;
                        ConversationCoreInfo coreInfo;
                        Long longOrNull;
                        List<Long> listLIZ;
                        String str4;
                        String str5;
                        List listSplit$default;
                        Member member;
                        String str6;
                        String str7;
                        String str8;
                        BaseContent baseContent;
                        String str9;
                        Observable<C1723230upq> observableSubscribeOn;
                        Observable<C1723230upq> observableObserveOn;
                        String str10;
                        CheckMessageContent checkMessageContent;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Intrinsics.checkNotNullParameter(key2, "key");
                        if (NoDoubleClickUtils.isDoubleClick(widget)) {
                            IMLog.i("zyh ttt is Double click");
                            return;
                        }
                        if (SystemContent.LinkTypeExtra.isSafeWarningLink(key2)) {
                            HashMap map = new HashMap();
                            map.put("action_type", "click");
                            C1866710yZG.LJFF("im_official_alert", map);
                        }
                        Object tag = widget.getTag();
                        Bundle bundle = tag instanceof Bundle ? (Bundle) tag : null;
                        Serializable serializable = bundle != null ? bundle.getSerializable("msg") : null;
                        Message message = serializable instanceof Message ? (Message) serializable : null;
                        DefaultFlavorService.LIZIZ().LJJIJLIJ();
                        if (message == null) {
                            SmartRouter.buildRoute(ActivityStack.getTopActivity(), key2.getLink()).open();
                            return;
                        }
                        try {
                            CheckMessage checkMessage = (CheckMessage) GsonUtil.LJ(CheckMessage.class, message.getLocalExt().get("s:send_response_check_msg"));
                            if (checkMessage != null) {
                                int i2 = checkMessage.status_code;
                                CheckMessage.StatusMsg statusMsg = checkMessage.status_msg;
                                boolean zAreEqual = (statusMsg == null || (checkMessageContent = statusMsg.msg_content) == null) ? false : Intrinsics.areEqual(checkMessageContent.getImBeenBan(), Boolean.TRUE);
                                if (i2 == 7398) {
                                    C1854550yFe.LJJJJL(String.valueOf(i2), message.getConversationId());
                                }
                                if (zAreEqual) {
                                    C1747070vSI c1747070vSILIZ = C1747100vSL.LIZ(ImBanInfoEnterFrom.CHAT.getValue());
                                    ImBanInfoClickType type = ImBanInfoClickType.DETAIL;
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    c1747070vSILIZ.LIZLLL = type;
                                    c1747070vSILIZ.LIZIZ(ImBanInfoShowType.MSG_NOTICE);
                                    c1747070vSILIZ.LIZ();
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.act22", "lifsaf2nottip", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Map<String, String> extra2 = key2.getExtra();
                        if (extra2 != null && (str10 = extra2.get("warning_type")) != null) {
                            C1854550yFe.LLILL(String.valueOf(message.getSender()), str10, message.getConversationId());
                        }
                        Map<String, String> extra3 = key2.getExtra();
                        str = "";
                        if (Intrinsics.areEqual(ProfileManager.VERSION, extra3 != null ? extra3.get("is_enterprise_user_notice") : null)) {
                            C571090MLg.LJ(message, "enterprise_click_company_message");
                            Map<String, String> extra4 = key2.getExtra();
                            if (extra4 == null || (str9 = extra4.get("report_type")) == null) {
                                str9 = "";
                            }
                            if (!TextUtils.isEmpty(str9)) {
                                try {
                                    int i3 = Integer.parseInt(str9);
                                    EnterpriseChatReportClickApi.LIZ.getClass();
                                    Object objLIZIZ = C1831510xeU.LIZIZ(EnterpriseChatReportClickApi.class, PlatformAbility.LIZIZ.getLegacy().LIZIZ(), null);
                                    Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getApi(...)");
                                    Observable<C1723230upq> clickResponse = ((EnterpriseChatReportClickApi) objLIZIZ).getClickResponse(Integer.valueOf(i3));
                                    if (clickResponse != null && (observableSubscribeOn = clickResponse.subscribeOn(ImThreadManager.LIZLLL())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                        observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS392S0000000_34.get$arr$(187), 45), new AConsumerS100S0100000_13((Function1) AFLambdaS383S0000000_25.get$arr$(404), 45));
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.ut.act22", "lcle", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        Object contentObj = message.getContentObj();
                        BaseContent baseContent2 = contentObj instanceof SystemContent ? (BaseContent) contentObj : null;
                        if (baseContent2 != null && baseContent2.getType() == 146) {
                            C1724700usD.LJIIL(message);
                        }
                        Map<String, String> extra5 = key2.getExtra();
                        if (Intrinsics.areEqual(ProfileManager.VERSION, extra5 != null ? extra5.get("is_douyin_rule_notice") : null)) {
                            C1866710yZG.onEventV3("douyin_rule_message_notify_click");
                        }
                        Object contentObj2 = message.getContentObj();
                        if ((contentObj2 instanceof SystemContent) && (baseContent = (BaseContent) contentObj2) != null && baseContent.getType() == 169) {
                            C571100MLh.LIZ(message, false);
                        }
                        String link2 = key2.getLink();
                        if ((link2 != null && StringsKt__StringsJVMKt.startsWith$default(link2, "https", false, 2, null)) || ((link = key2.getLink()) != null && StringsKt__StringsJVMKt.startsWith$default(link, "http", false, 2, null))) {
                            C1726060uuP.LIZIZ(key2.getLink(), "message_web");
                            if (((Boolean) IMClickUrlNoticeMobEventEnable.LIZ.getValue()).booleanValue() && (extra = key2.getExtra()) != null && (str2 = extra.get(Scene.SCENE_SERVICE)) != null) {
                                C1854550yFe.LJJJJL(str2, message.getConversationId());
                            }
                        } else if (!Intrinsics.areEqual(key2.getLink(), "aweme://chat/group_managment")) {
                            if (!Intrinsics.areEqual(key2.getLink(), "aweme://chat/group_management/welcome_setting")) {
                                if (!Intrinsics.areEqual(key2.getLink(), "GroupChatDetailActivity")) {
                                    if (!TextUtils.equals(key2.getLink(), "GroupMsgReminderSettingDialog")) {
                                        C1719590ujy c1719590ujy = MyContentFeedbackAction.Companion;
                                        String link3 = key2.getLink();
                                        c1719590ujy.getClass();
                                        if (link3 == null || !StringsKt__StringsKt.contains$default((CharSequence) link3, (CharSequence) "//im/MyContentFeedback", false, 2, (Object) null)) {
                                            String link4 = key2.getLink();
                                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                            platformAbility.getBullet().LJIIJ();
                                            if (!TextUtils.equals(link4, "aweme://chat/bullet_shop_card/block_setting")) {
                                                if (!TextUtils.equals(key2.getLink(), "aweme://systemPushSettings")) {
                                                    String link5 = key2.getLink();
                                                    if (!(link5 != null && StringsKt__StringsJVMKt.startsWith$default(link5, "aweme://im/group/BadMembersManagement", false, 2, null))) {
                                                        String link6 = key2.getLink();
                                                        if (!(link6 != null && StringsKt__StringsJVMKt.startsWith$default(link6, "aweme://im/manager_operation_log", false, 2, null))) {
                                                            String link7 = key2.getLink();
                                                            if (link7 == null || !StringsKt__StringsJVMKt.startsWith$default(link7, "aweme://user/profile/", false, 2, null)) {
                                                                String link8 = key2.getLink();
                                                                if (link8 == null || !StringsKt__StringsJVMKt.startsWith$default(link8, "aweme://chat/group_management", false, 2, null)) {
                                                                    if (!TextUtils.equals(key2.getLink(), "ChatWallpaperSettingAct")) {
                                                                        String str11 = "private";
                                                                        if (!TextUtils.equals(key2.getLink(), "enterprise_user_notice")) {
                                                                            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                                                            if (baseContentLIZ == null || baseContentLIZ.getType() != 143) {
                                                                                BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
                                                                                if (baseContentLIZ2 != null && baseContentLIZ2.getType() == 180) {
                                                                                    String link9 = key2.getLink();
                                                                                    if (link9 != null && StringsKt__StringsKt.contains$default((CharSequence) link9, (CharSequence) "scene_key=pitaya_plant_tree", false, 2, (Object) null)) {
                                                                                        String strLIZLLL = LIZLLL(message, key2.getLink());
                                                                                        LIZJ(key2, strLIZLLL, message);
                                                                                        C1726060uuP.LIZJ(strLIZLLL, "huolongguo_notice_reward", "smart_router");
                                                                                        StringBuilder sb = StringBuilderCache.get();
                                                                                        sb.append("click notice: ");
                                                                                        sb.append(strLIZLLL);
                                                                                        IMLog.i("pitaya", StringBuilderCache.release(sb));
                                                                                    } else {
                                                                                        C1745020vOz.LJIIIIZZ(widget.getContext(), "活动已结束", 0, 12);
                                                                                    }
                                                                                } else {
                                                                                    BaseContent baseContentLIZ3 = C576640Mcl.LIZ(message);
                                                                                    if (baseContentLIZ3 != null && baseContentLIZ3.getType() == 238) {
                                                                                        Uri.Builder builderAppendQueryParameter = Uri.parse(key2.getLink()).buildUpon().appendQueryParameter("id", String.valueOf(message.getMsgId()));
                                                                                        if (C20456814uR.LIZIZ(message)) {
                                                                                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                                                                                            String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(conversationLJII);
                                                                                            if (strLJJIIJ != null) {
                                                                                                builderAppendQueryParameter.appendQueryParameter("group_avatar", strLJJIIJ);
                                                                                            }
                                                                                            builderAppendQueryParameter.appendQueryParameter("group_name", (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null) ? null : coreInfo.getName());
                                                                                            builderAppendQueryParameter.appendQueryParameter("conversation_short_id", String.valueOf(message.getConversationShortId()));
                                                                                            builderAppendQueryParameter.appendQueryParameter("send_time", String.valueOf(platformAbility.getSpecAct().getServerTime()));
                                                                                            InterfaceC1854960yGJ interfaceC1854960yGJLJI = C1855070yGU.LIZIZ.LJI();
                                                                                            String conversationId = message.getConversationId();
                                                                                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                                                                            ChatRelation chatRelationLJJIJIL = interfaceC1854960yGJLJI.LJJIJIL(conversationId);
                                                                                            if (chatRelationLJJIJIL != null) {
                                                                                                builderAppendQueryParameter.appendQueryParameter("relation_id", chatRelationLJJIJIL.getRelationId());
                                                                                            }
                                                                                        }
                                                                                        C1726060uuP.LIZJ(builderAppendQueryParameter.build().toString(), "click_chat_notice", "smart_router");
                                                                                        BaseContent baseContentLIZ4 = C576640Mcl.LIZ(message);
                                                                                        if (!(baseContentLIZ4 instanceof SystemContent)) {
                                                                                            baseContentLIZ4 = null;
                                                                                        }
                                                                                        SystemContent systemContent = (SystemContent) baseContentLIZ4;
                                                                                        if (systemContent != null && (scene2 = systemContent.getScene()) != null) {
                                                                                            C1854550yFe.LJJJJL(scene2, message.getConversationId());
                                                                                        }
                                                                                    } else if (!TickleMessageInfoKt.isTickleGuideNotice(message)) {
                                                                                        BaseContent baseContentLIZ5 = C576640Mcl.LIZ(message);
                                                                                        if (baseContentLIZ5 == null || baseContentLIZ5.getType() != 170) {
                                                                                            String link10 = key2.getLink();
                                                                                            if (link10 != null && StringsKt__StringsJVMKt.startsWith$default(link10, "aweme://hunter", false, 2, null)) {
                                                                                                String conversationId2 = message.getConversationId();
                                                                                                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                                                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                                                sb2.append(key2.getLink());
                                                                                                sb2.append("&conversation_id=");
                                                                                                sb2.append(conversationId2);
                                                                                                C1726060uuP.LIZJ(StringBuilderCache.release(sb2), "click_chat_notice", "smart_router");
                                                                                            } else {
                                                                                                String link11 = key2.getLink();
                                                                                                if (link11 != null && StringsKt__StringsJVMKt.startsWith$default(link11, "aweme://im/chat/click_elfemoji_notice", false, 2, null)) {
                                                                                                    Uri.Builder builderBuildUpon = Uri.parse(key2.getLink()).buildUpon();
                                                                                                    Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(message.getConversationId());
                                                                                                    builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(conversationLJII2 != null ? Long.valueOf(conversationLJII2.getConversationShortId()) : null));
                                                                                                    builderBuildUpon.appendQueryParameter("conversation_id", String.valueOf(conversationLJII2 != null ? conversationLJII2.getConversationId() : null));
                                                                                                    C1726060uuP.LIZJ(builderBuildUpon.build().toString(), "click_chat_notice", "smart_router");
                                                                                                    BaseContent baseContentLIZ6 = C576640Mcl.LIZ(message);
                                                                                                    if (!(baseContentLIZ6 instanceof SystemContent)) {
                                                                                                        baseContentLIZ6 = null;
                                                                                                    }
                                                                                                    SystemContent systemContent2 = (SystemContent) baseContentLIZ6;
                                                                                                    if (systemContent2 != null && (scene = systemContent2.getScene()) != null) {
                                                                                                        C1854550yFe.LJJJJL(scene, message.getConversationId());
                                                                                                    }
                                                                                                } else {
                                                                                                    LIZIZ(key2, message, widget);
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(message.getConversationId());
                                                                                            String str12 = C1848800y6N.LIZ;
                                                                                            String conversationId3 = message.getConversationId();
                                                                                            if (conversationLJII3 == null) {
                                                                                                str11 = null;
                                                                                            } else if (!conversationLJII3.isSingleChat()) {
                                                                                                str11 = "group";
                                                                                            }
                                                                                            Map<String, String> extra6 = key2.getExtra();
                                                                                            C1848800y6N.LLII(str11, conversationId3, extra6 != null ? extra6.get("button_name") : null);
                                                                                            LIZIZ(key2, message, widget);
                                                                                        }
                                                                                    } else {
                                                                                        C1854550yFe.LJJJJLI("set_tanyitan", message.getConversationId(), null, C1725450utQ.LIZ(message));
                                                                                        LIZIZ(key2, message, widget);
                                                                                    }
                                                                                }
                                                                            } else if (((Number) RedPacketExchangeDownGradeSettings.LIZ.getValue()).intValue() != 1) {
                                                                                DuxToast.showText(C1740710vI2.LIZJ(), ((C1747080vSJ) IMTaskDisableConfigSettings.LIZIZ.getValue()).LIZIZ());
                                                                            } else {
                                                                                String strValueOf = String.valueOf(EnumTaskType.ExchangeRedPakcet.getTaskType());
                                                                                C1747080vSJ c1747080vSJ = IMTaskDisableConfigSettings.LIZ;
                                                                                if (strValueOf == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strValueOf)) == null || (listLIZ = ((C1747080vSJ) IMTaskDisableConfigSettings.LIZIZ.getValue()).LIZ()) == null || !listLIZ.contains(longOrNull)) {
                                                                                    Lazy lazy = ABFullTestHuolongguoPad.LIZIZ;
                                                                                    Integer numLIZ = ((C1747090vSK) lazy.getValue()).LIZ();
                                                                                    if (numLIZ != null && numLIZ.intValue() == 1) {
                                                                                        C1745020vOz.LJIIIIZZ(widget.getContext(), ((C1747090vSK) lazy.getValue()).LIZIZ(), 0, 12);
                                                                                    } else {
                                                                                        Conversation conversationLJII4 = C1723450uqC.LIZ().LJII(message.getConversationId());
                                                                                        if (Intrinsics.areEqual(conversationLJII4 != null ? conversationLJII4.getLocalKV("a:pitaya_downgrade") : null, ProfileManager.VERSION)) {
                                                                                            C1745020vOz.LJIIIIZZ(widget.getContext(), "活动太过火爆啦", 0, 12);
                                                                                        } else {
                                                                                            LIZIZ(key2, message, widget);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    DuxToast.showText(C1740710vI2.LIZJ(), ((C1747080vSJ) IMTaskDisableConfigSettings.LIZIZ.getValue()).LIZIZ());
                                                                                }
                                                                            }
                                                                        } else {
                                                                            Map<String, String> extra7 = key2.getExtra();
                                                                            if (extra7 != null && NetworkUtils.isNetworkAvailable(widget.getContext())) {
                                                                                final String str13 = extra7.get("uid");
                                                                                final String str14 = extra7.get("sec_uid");
                                                                                String str15 = extra7.get("open_url");
                                                                                String str16 = extra7.get("conversation_id");
                                                                                String str17 = extra7.get("company_name");
                                                                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                                                                c1849320y7D.LJJIFFI("conversation_id", str16);
                                                                                c1849320y7D.LJJIFFI("to_user_id", str13);
                                                                                c1849320y7D.LJJIFFI("company_name", str17);
                                                                                c1849320y7D.LJJIFFI("chat_type", "private");
                                                                                C1866710yZG.LJFF("staff_info_click", c1849320y7D.builder());
                                                                                if (str15 != null && str15.length() > 0) {
                                                                                    Observable.create(new ObservableOnSubscribe() { // from class: X.0FEk
                                                                                        @Override // io.reactivex.ObservableOnSubscribe
                                                                                        public final void subscribe(ObservableEmitter<IMUser> emitter) {
                                                                                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                                                                                            C0FF8 c0ff8 = new C0FF8();
                                                                                            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                                                                                            UserRequestParam userRequestParam = c0ff8.LIZ;
                                                                                            userRequestParam.LJ = "enterprise_user_notice";
                                                                                            userRequestParam.LIZ = str13;
                                                                                            userRequestParam.LIZIZ = str14;
                                                                                            c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
                                                                                            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
                                                                                            if (iMUserLJJ != null) {
                                                                                                emitter.onNext(iMUserLJJ);
                                                                                            } else {
                                                                                                emitter.onError(new NullPointerException("imUser=null"));
                                                                                            }
                                                                                            emitter.onComplete();
                                                                                        }
                                                                                    }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS85S1000000_34(str15, 11), 45), new AConsumerS100S0100000_13((Function1) AFLambdaS377S0000000_19.get$arr$(369), 45));
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (key2.getExtra() != null) {
                                                                        Map<String, String> extra8 = key2.getExtra();
                                                                        if (extra8 != null && (str4 = extra8.get("conversation_id")) != null) {
                                                                            str = str4;
                                                                        }
                                                                        if (C1723450uqC.LIZ().LJII(str) != null) {
                                                                            Context context = widget.getContext();
                                                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                                            C395760FWx.LIZ(context, null, str, "notice");
                                                                        }
                                                                    }
                                                                } else {
                                                                    Uri uri = Uri.parse(key2.getLink());
                                                                    String queryParameter = uri.getQueryParameter("conversation_id");
                                                                    Conversation conversationLJII5 = C1723450uqC.LIZ().LJII(queryParameter);
                                                                    if (queryParameter != null && conversationLJII5 != null) {
                                                                        if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII5)) {
                                                                            C1745020vOz.LJII(widget.getContext(), R.string.__res_0x7f1140b0, 0, 12);
                                                                        } else if (conversationLJII5.isDissolved()) {
                                                                            C1745020vOz.LJII(widget.getContext(), R.string.__res_0x7f114133, 0, 12);
                                                                        } else {
                                                                            C1854550yFe.LJJL(queryParameter, uri.getQueryParameter("enter_from"));
                                                                            Map<String, String> extra9 = key2.getExtra();
                                                                            if (extra9 != null && extra9.get("notice_click_event_type") != null && (str5 = extra9.get("notice_click_event_type")) != null && Intrinsics.areEqual(str5, "close_auto_syn_notice_type")) {
                                                                                HashMap map2 = new HashMap();
                                                                                map2.put("conversation_id", conversationLJII5.getConversationId());
                                                                                ConversationExtKt.LJJIJIIJI(conversationLJII5, new AObjectS738S0100000_13(map2, 1));
                                                                            }
                                                                            C1726060uuP.LIZJ(key2.getLink(), "group_manager_setting_page", "smart_router");
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                String conversationId4 = message.getConversationId();
                                                                Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                                                                Conversation conversationLJII6 = C1723450uqC.LIZ().LJII(conversationId4);
                                                                String path = Uri.parse(key2.getLink()).getPath();
                                                                if (path != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 3) {
                                                                    C1854550yFe.LJJLI("chat", "click_notice", (String) listSplit$default.get(2), conversationId4, ConversationExtKt.LJJJLZIJ(conversationLJII6), C1854550yFe.LJJIJIIJIL((conversationLJII6 == null || (member = conversationLJII6.getMember()) == null) ? 0 : member.getRole()));
                                                                }
                                                                C1726060uuP.LIZIZ(key2.getLink(), "enter_person_detail");
                                                            }
                                                        } else {
                                                            String queryParameter2 = Uri.parse(key2.getLink()).getQueryParameter("cid");
                                                            Conversation conversationLJII7 = C1723450uqC.LIZ().LJII(queryParameter2);
                                                            if (queryParameter2 != null && conversationLJII7 != null) {
                                                                Context context2 = widget.getContext();
                                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                                if (ConversationExtKt.LJI(context2, conversationLJII7)) {
                                                                    int role = conversationLJII7.getMember().getRole();
                                                                    if (role == GroupRole.MANAGER.getValue() || role == GroupRole.OWNER.getValue()) {
                                                                        C1726060uuP.LIZJ(key2.getLink(), "group_operate_log_page", "smart_router");
                                                                    } else {
                                                                        C1745020vOz.LJII(widget.getContext(), R.string.__res_0x7f113bfe, 0, 12);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        Uri uri2 = Uri.parse(key2.getLink());
                                                        String queryParameter3 = uri2.getQueryParameter("cid");
                                                        String queryParameter4 = uri2.getQueryParameter("conversation_id");
                                                        String queryParameter5 = uri2.getQueryParameter("enter_from");
                                                        if (queryParameter3 != null) {
                                                            queryParameter4 = queryParameter3;
                                                        }
                                                        Conversation conversationLJII8 = C1723450uqC.LIZ().LJII(queryParameter4);
                                                        if (queryParameter3 != null && conversationLJII8 != null) {
                                                            Map<String, String> extra10 = key2.getExtra();
                                                            C1854550yFe.LJJJJL(extra10 != null ? extra10.get(Scene.SCENE_SERVICE) : null, message.getConversationId());
                                                            Context context3 = widget.getContext();
                                                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                            if (ConversationExtKt.LJI(context3, conversationLJII8)) {
                                                                C1754270vdu.LJFF().LJJJJZI(widget.getContext(), queryParameter3, queryParameter5 != null ? queryParameter5 : "");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    Map<String, String> extra11 = key2.getExtra();
                                                    if (Intrinsics.areEqual(extra11 != null ? extra11.get(Scene.SCENE_SERVICE) : null, "rtv_voip")) {
                                                        PushGuideManager.LIZ.getClass();
                                                        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
                                                        if (pushGuideLJIIJ != null) {
                                                            pushGuideLJIIJ.LJ();
                                                        }
                                                    }
                                                    Map<String, String> extra12 = key2.getExtra();
                                                    if (extra12 != null) {
                                                        C1854550yFe.LJJJJL(extra12.get(Scene.SCENE_SERVICE), message.getConversationId());
                                                    }
                                                    C1747110vSM c1747110vSM = new C1747110vSM();
                                                    c1747110vSM.LIZ = new ALambdaS561S0200000_36(widget, this, 84);
                                                    DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
                                                }
                                            } else {
                                                Map<String, String> extra13 = key2.getExtra();
                                                if (C960240azD.LIZ.LIZ() && extra13 != null) {
                                                    Conversation conversationLJII9 = C1723450uqC.LIZ().LJII(extra13.get("conversation_id"));
                                                    if (conversationLJII9 != null) {
                                                        InterfaceC1718840uil bullet = platformAbility.getBullet();
                                                        Context context4 = widget.getContext();
                                                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                                        bullet.LJIILJJIL(context4, conversationLJII9);
                                                    }
                                                }
                                            }
                                        } else {
                                            Map<String, String> extra14 = key2.getExtra();
                                            C1854550yFe.LJJJJL(extra14 != null ? extra14.get(Scene.SCENE_SERVICE) : null, message.getConversationId());
                                            String link12 = key2.getLink();
                                            Context context5 = widget.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                            new MyContentFeedbackAction().innerOpen(link12, context5);
                                        }
                                    } else {
                                        Map<String, String> extra15 = key2.getExtra();
                                        if (extra15 != null && (str6 = extra15.get("conversation_id")) != null) {
                                            str = str6;
                                        }
                                        Conversation conversationLJII10 = C1723450uqC.LIZ().LJII(str);
                                        if (conversationLJII10 != null) {
                                            Map<String, String> extra16 = key2.getExtra();
                                            C1854550yFe.LJJJJL(extra16 != null ? extra16.get(Scene.SCENE_SERVICE) : null, message.getConversationId());
                                            Activity activityLJ = C1740710vI2.LJ();
                                            FragmentActivity fragmentActivity = activityLJ instanceof FragmentActivity ? (FragmentActivity) activityLJ : null;
                                            FragmentManager fragmentManagerLIZIZ = C1728220uxt.LIZIZ(12, widget);
                                            Context context6 = widget.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                            if (ConversationExtKt.LJI(context6, conversationLJII10) && fragmentActivity != null) {
                                                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                                                if (fragmentManagerLIZIZ == null) {
                                                    fragmentManagerLIZIZ = fragmentActivity.getSupportFragmentManager();
                                                    Intrinsics.checkNotNullExpressionValue(fragmentManagerLIZIZ, "getSupportFragmentManager(...)");
                                                }
                                                iLegacyServiceLJFF.LJJI(fragmentManagerLIZIZ, conversationLJII10, false, "group_mute_notice");
                                            }
                                        }
                                    }
                                } else if (key2.getExtra() != null) {
                                    Map<String, String> extra17 = key2.getExtra();
                                    String str18 = extra17 != null ? extra17.get("conversation_id") : null;
                                    Conversation conversationLJII11 = C1723450uqC.LIZ().LJII(str18);
                                    if (conversationLJII11 != null) {
                                        if (ImAbNewReportV2Experiment.LIZ()) {
                                            new C1711930uXc(str18 != null ? str18 : "").report();
                                        } else {
                                            C1854550yFe.LJJLIIIJLLLLLLLZ(0, Boolean.valueOf(!C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII11)), str18, ConversationExtKt.LJJJLZIJ(conversationLJII11), "click_notice", null);
                                        }
                                        Map<String, String> extra18 = key2.getExtra();
                                        C1854550yFe.LJJJJL(extra18 != null ? extra18.get(Scene.SCENE_SERVICE) : null, message.getConversationId());
                                        InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
                                        Context context7 = widget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                                        interfaceC1749770vWeLJFF.LJI(conversationLJII11, context7);
                                    }
                                }
                            } else {
                                Map<String, String> extra19 = key2.getExtra();
                                if (extra19 != null && (str7 = extra19.get("conversation_id")) != null) {
                                    str = str7;
                                }
                                String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(str));
                                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D2.LJJIFFI("enter_from", "chat");
                                c1849320y7D2.LJJIFFI("group_type", strLJJJLZIJ);
                                c1849320y7D2.LJJIFFI("conversation_id", str);
                                C1866710yZG.LJFF("chat_welcome_click", c1849320y7D2.builder());
                                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                                InterfaceC1754250vds legacy = platformAbility2.getLegacy();
                                C0MIK c0mikLJJIJIIJIL = platformAbility2.getLegacy().LJJIJIIJIL(key2.getLink());
                                c0mikLJJIJIIJIL.LIZ.LIZIZ("conversation_id", str);
                                c0mikLJJIJIIJIL.LIZ.LIZIZ("enter_from", "chat");
                                legacy.LJIIL(c0mikLJJIJIIJIL.LIZIZ());
                            }
                        } else {
                            Map<String, String> extra20 = key2.getExtra();
                            C1854550yFe.LJJJJL(extra20 != null ? extra20.get(Scene.SCENE_SERVICE) : null, message.getConversationId());
                            Map<String, String> extra21 = key2.getExtra();
                            if (extra21 != null && (str8 = extra21.get("conversation_id")) != null) {
                                str = str8;
                            }
                            Conversation conversationLJII12 = C1723450uqC.LIZ().LJII(str);
                            if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII12)) {
                                C1745020vOz.LJII(widget.getContext(), R.string.__res_0x7f1140b0, 0, 12);
                            } else if (conversationLJII12 != null && conversationLJII12.isDissolved()) {
                                C1745020vOz.LJII(widget.getContext(), R.string.__res_0x7f114133, 0, 12);
                            } else {
                                Map<String, String> extra22 = key2.getExtra();
                                String str19 = extra22 != null ? extra22.get("enter_from") : null;
                                C1854550yFe.LJJL(str, str19);
                                PlatformAbility platformAbility3 = PlatformAbility.LIZIZ;
                                InterfaceC1754250vds legacy2 = platformAbility3.getLegacy();
                                C0MIK c0mikLJJIJIIJIL2 = platformAbility3.getLegacy().LJJIJIIJIL(key2.getLink());
                                c0mikLJJIJIIJIL2.LIZ.LIZIZ("conversation_id", str);
                                c0mikLJJIJIIJIL2.LIZ.LIZIZ("enter_from", str19);
                                legacy2.LJIIL(c0mikLJJIJIIJIL2.LIZIZ());
                            }
                        }
                        String conversationId5 = message.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId5, "getConversationId(...)");
                        Map<String, String> extra23 = key2.getExtra();
                        if (extra23 == null || (str3 = extra23.get("event_name")) == null || !IMExtensionsKt.isNonNullOrEmpty(str3)) {
                            return;
                        }
                        C1854550yFe.LLIFFJFJJ(str3, conversationId5, "click");
                    }

                    public static String LIZLLL(Message message, String str) {
                        boolean z;
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("wrapperSchemaForHuolongguoNotice():schema :");
                            sb.append(str);
                            IMLog.e("pitaya", StringBuilderCache.release(sb));
                            return null;
                        }
                        Uri uri = Uri.parse(str);
                        String queryParameter = uri.getQueryParameter("c_short_id");
                        if (queryParameter == null || queryParameter.length() == 0) {
                            queryParameter = String.valueOf(message.getConversationShortId());
                        }
                        if (queryParameter.length() == 0) {
                            return str;
                        }
                        String queryParameter2 = uri.getQueryParameter("task_id");
                        String schema = C581710Mkw.LIZIZ(str, queryParameter, MapsKt__MapsKt.mapOf(TuplesKt.to("open_source", "open_by_click_notice"), TuplesKt.to("enter_method", "click_chat_notice")));
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        String queryParameter3 = Uri.parse(schema).getQueryParameter("scene_key");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("isRainRewardSchema(): ");
                        sb2.append(Intrinsics.areEqual(queryParameter3, "pitaya_rain_reward"));
                        IMLog.e("pitaya", StringBuilderCache.release(sb2));
                        if (Intrinsics.areEqual(queryParameter3, "pitaya_rain_reward")) {
                            if (queryParameter2 == null) {
                                IMLog.e("pitaya", "$#wrapperSchemaIfRainReward(): taskId == null");
                                return schema;
                            }
                            C581710Mkw.LIZ();
                            String string2 = Uri.parse(schema).buildUpon().appendQueryParameter("reward_status", String.valueOf(0)).appendQueryParameter("task_status", String.valueOf(1)).toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("#【领奖】wrapperSchemaIfRainReward: ");
                            sb3.append(string2);
                            IMLog.e("pitaya", StringBuilderCache.release(sb3));
                            return string2;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("$#【领奖】wrapperSchemaIfRainReward: not rain so :");
                        sb4.append(schema);
                        IMLog.e("pitaya", StringBuilderCache.release(sb4));
                        return schema;
                    }

                    {
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        Intrinsics.checkNotNullParameter(secUid, "secUid");
                    }

                    public static void LIZJ(SystemContent.Key key2, String str, Message message) {
                        String str2;
                        Uri uri = Uri.parse(str);
                        String queryParameter = uri.getQueryParameter("chat_type");
                        String queryParameter2 = uri.getQueryParameter("to_user_id");
                        String queryParameter3 = uri.getQueryParameter("cid");
                        String queryParameter4 = uri.getQueryParameter("chat_game_type");
                        String queryParameter5 = uri.getQueryParameter("task_type");
                        String queryParameter6 = uri.getQueryParameter("task_id");
                        String queryParameter7 = uri.getQueryParameter("open_source");
                        Map<String, String> extra = key2.getExtra();
                        if (extra != null) {
                            str2 = extra.get("a:spring_notice_type");
                        } else {
                            str2 = null;
                        }
                        if (str2 == null || str2.length() == 0) {
                            str2 = message.getExt().get("a:spring_notice_type");
                        }
                        Pair[] pairArr = new Pair[11];
                        pairArr[0] = TuplesKt.to("params_for_activity", "ug_activity");
                        pairArr[1] = TuplesKt.to("enter_from", "chat");
                        pairArr[2] = TuplesKt.to("enter_method", "click_chat_notice");
                        pairArr[3] = TuplesKt.to("chat_type", queryParameter);
                        pairArr[4] = TuplesKt.to("to_user_id", queryParameter2);
                        if (queryParameter3 == null || queryParameter3.length() == 0) {
                            queryParameter3 = message.getConversationId();
                        }
                        pairArr[5] = TuplesKt.to("conversation_id", queryParameter3);
                        pairArr[6] = TuplesKt.to("chat_game_type", queryParameter4);
                        pairArr[7] = TuplesKt.to("task_type", queryParameter5);
                        pairArr[8] = TuplesKt.to("task_id", queryParameter6);
                        pairArr[9] = TuplesKt.to("open_source", queryParameter7);
                        pairArr[10] = TuplesKt.to("notice_type", str2);
                        C1866710yZG.LJFF("sf_2024_chat_task_notice_click", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0107  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key r8, com.bytedance.im.core.model.Message r9, android.view.View r10) {
                        /*
                            Method dump skipped, instructions count: 376
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1747060vSH.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key, com.bytedance.im.core.model.Message, android.view.View):void");
                    }
                };
            }
        } else {
            c1732750v5C = new C1732750v5C(i, uid, secUid);
        }
        c1732750v5C.c = key;
        c1732750v5C.e = function1;
        return c1732750v5C;
    }
}
