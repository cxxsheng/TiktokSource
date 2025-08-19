package Y;

import X.AbstractC1707130uPs;
import X.C0FXG;
import X.C0LKR;
import X.C0XNL;
import X.C12KL;
import X.C1373505Ja;
import X.C1702470uIM;
import X.C1707360uQF;
import X.C1707370uQG;
import X.C1710270uUw;
import X.C1711350uWg;
import X.C1711360uWh;
import X.C1711390uWk;
import X.C1712320uYF;
import X.C1712390uYM;
import X.C1712550uYc;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1727110uw6;
import X.C1732580v4v;
import X.C1734900v8f;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1736950vBy;
import X.C1737610vD2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1745390vPa;
import X.C1746140vQn;
import X.C1748790vV4;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1831000xdf;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854630yFm;
import X.C1854680yFr;
import X.C1855830yHi;
import X.C1857410yKG;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C20433414qf;
import X.C561100Lsn;
import X.C561120Lsp;
import X.C576840Md5;
import X.C577040MdP;
import X.C579310Mh4;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1707260uQ5;
import X.InterfaceC1732600v4x;
import X.InterfaceC1747610vTA;
import X.InterfaceC1866720yZH;
import X.InterfaceC559030LpS;
import X.InterfaceC577420Me1;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.NoDoubleClickUtils;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.GroupMsgPublishHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloCellLogical;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar.SayHelloCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.XEmojiGuideCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMessageReplyServiceLogic;
import com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.search.DuoShanSessionSearchUI;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.guide.HadesGuideWindowManager;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesGuideItemView;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.rips.multichoose.FormatMultiChooseUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowApi;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateReceiveViewHolder;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchLogic;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACListenerS46S0200000_34 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$0(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$1(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$10(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$10(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$11(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$11(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$12(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$12(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$13(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$13(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$14(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$14(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$15(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$15(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$16(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$16(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$17(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$17(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$18(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$18(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$19(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$19(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$2(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$3(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$3(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$4(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$4(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$5(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$5(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$6(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$6(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$7(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$7(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$8(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$8(aCListenerS46S0200000_34, view);
        }
    }

    public static final void onClick$9(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS46S0200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0200000_34.class.getName());
            LIZ$9(aCListenerS46S0200000_34, view);
        }
    }

    public static void LIZ$10(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        aCListenerS46S0200000_34.getClass();
        C1857410yKG c1857410yKG = SearchLogic.Companion;
        String simpleName = null;
        Activity activity = (Activity) ((DuoShanSessionSearchUI) aCListenerS46S0200000_34.l0).getInjectionAware().get(Activity.class, null);
        DuxLineInputView duxLineInputView = (DuxLineInputView) aCListenerS46S0200000_34.l1;
        c1857410yKG.getClass();
        C1857410yKG.LIZ(true, duxLineInputView, activity, "click_message_tab");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.duoshan.ri.tit.sea.DuoShanSessionSearchUI$initSearchBar$1$1$1", "com_ss_android_ugc_aweme_im_business_duoshan_rips_titlebar_search_DuoShanSessionSearchUI$initSearchBar$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        Integer num;
        String chatType;
        String enterFrom;
        Long toUserId;
        String convId;
        C1734900v8f c1734900v8f = (C1734900v8f) aCListenerS46S0200000_34.l0;
        BaseEmoji baseEmoji = c1734900v8f.e;
        String simpleName = null;
        if (baseEmoji != null && c1734900v8f.d != null) {
            Function1 function1 = (Function1) aCListenerS46S0200000_34.l1;
            Intrinsics.checkNotNull(baseEmoji);
            function1.invoke(baseEmoji);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            if (((C1734900v8f) aCListenerS46S0200000_34.l0).getAdapterPosition() == 0) {
                num = null;
            } else {
                num = 0;
            }
            c1849320y7DLJI.LJI(num, "prop_id");
            c1849320y7DLJI.LJIL(((C1734900v8f) aCListenerS46S0200000_34.l0).getAdapterPosition(), "prop_position");
            EmojiExtParams emojiExtParams = ((C1734900v8f) aCListenerS46S0200000_34.l0).a.extParams;
            if (emojiExtParams != null) {
                chatType = emojiExtParams.getChatType();
            } else {
                chatType = null;
            }
            c1849320y7DLJI.LJJIFFI("chat_type", chatType);
            EmojiExtParams emojiExtParams2 = ((C1734900v8f) aCListenerS46S0200000_34.l0).a.extParams;
            if (emojiExtParams2 != null) {
                enterFrom = emojiExtParams2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
            EmojiExtParams emojiExtParams3 = ((C1734900v8f) aCListenerS46S0200000_34.l0).a.extParams;
            if (emojiExtParams3 != null) {
                toUserId = emojiExtParams3.getToUserId();
            } else {
                toUserId = null;
            }
            c1849320y7DLJI.LJI(toUserId, "to_user_id");
            EmojiExtParams emojiExtParams4 = ((C1734900v8f) aCListenerS46S0200000_34.l0).a.extParams;
            if (emojiExtParams4 != null) {
                convId = emojiExtParams4.getConvId();
            } else {
                convId = null;
            }
            c1849320y7DLJI.LJJIFFI("conversation_id", convId);
            mobEvent.onEventV3("im_panel_prop_click", c1849320y7DLJI.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.AIEmojiViewHolder$bindClickEvent$1", "com_ss_android_ugc_aweme_emoji_aiemoji_AIEmojiViewHolder$bindClickEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String str;
        String str2;
        String str3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS46S0200000_34.l0)) {
            IncentiveChatPrivateReceiveViewHolder incentiveChatPrivateReceiveViewHolder = (IncentiveChatPrivateReceiveViewHolder) aCListenerS46S0200000_34.l1;
            IncentiveChatPrivateReceiveViewHolder.E4(incentiveChatPrivateReceiveViewHolder, false, incentiveChatPrivateReceiveViewHolder.W4, null, null, 12);
            IncentiveChatPrivateReceiveViewHolder incentiveChatPrivateReceiveViewHolder2 = (IncentiveChatPrivateReceiveViewHolder) aCListenerS46S0200000_34.l1;
            C1855830yHi c1855830yHi = incentiveChatPrivateReceiveViewHolder2.Y4;
            if (c1855830yHi != null && c1855830yHi.LIZ == 2 && (str = c1855830yHi.LIZIZ) != null && str.length() != 0) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(incentiveChatPrivateReceiveViewHolder2.Z2().getConversationId());
                if (conversationLJII != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "rule_button");
                    C1855830yHi c1855830yHi2 = incentiveChatPrivateReceiveViewHolder2.Y4;
                    if (c1855830yHi2 == null || (str2 = c1855830yHi2.LIZIZ) == null) {
                        str2 = "";
                    }
                    linkedHashMap.put("relation_id", str2);
                    if (conversationLJII.isSingleChat()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "2";
                    }
                    linkedHashMap.put(Scene.SCENE_SERVICE, str3);
                    linkedHashMap.put("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
                    C1854680yFr.LIZ.LIZIZ(0, linkedHashMap);
                }
            } else {
                DuxToast.showText(incentiveChatPrivateReceiveViewHolder2.itemView.getContext(), R.string.__res_0x7f1142c5);
                IMLog.i("端上获取不到relationId，拦截点击事件");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatPrivateReceiveViewHolder$bindCommon$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_incentive_chat_impl_viewholder_IncentiveChatPrivateReceiveViewHolder$bindCommon$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$18(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String conversationId;
        BaseContent baseContent;
        String singleChatFromSecUserId;
        String conversationId2;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS46S0200000_34.l0)) {
            View view2 = (View) aCListenerS46S0200000_34.l0;
            T t2 = ((BaseNoticeCardViewHolder) aCListenerS46S0200000_34.l1).v2;
            if (t2 != 0 && (baseContent = (BaseContent) t2.LIZIZ) != null && baseContent.getType() == 139) {
                BaseNoticeCardViewHolder baseNoticeCardViewHolder = (BaseNoticeCardViewHolder) aCListenerS46S0200000_34.l1;
                baseNoticeCardViewHolder.getClass();
                LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                C1735060v8v c1735060v8v = new C1735060v8v();
                SessionInfo sessionInfo = baseNoticeCardViewHolder.n4;
                if (sessionInfo != null) {
                    singleChatFromSecUserId = sessionInfo.getSingleChatFromSecUserId();
                } else {
                    singleChatFromSecUserId = null;
                }
                c1735060v8v.LJFF(lightInteractionService.LIZ("highlight_streak", singleChatFromSecUserId, null, false));
                SessionInfo sessionInfo2 = baseNoticeCardViewHolder.n4;
                if (sessionInfo2 != null) {
                    conversationId2 = sessionInfo2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                c1735060v8v.LJ(conversationId2);
                C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
                c1734970v8m.LIZ = "continued_chat_notice";
                c1734970v8m.LIZIZ = "chat";
                c1734970v8m.LJ = "chat";
                c1734970v8m.LJI = true;
                c1735060v8v.LJI(c1734970v8m);
                lightInteractionService.LIZJ(c1735060v8v.LIZ());
            } else {
                BaseNoticeCardViewHolder baseNoticeCardViewHolder2 = (BaseNoticeCardViewHolder) aCListenerS46S0200000_34.l1;
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                baseNoticeCardViewHolder2.getClass();
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                SessionInfo sessionInfo3 = baseNoticeCardViewHolder2.n4;
                if (sessionInfo3 != null) {
                    conversationId = sessionInfo3.getConversationId();
                } else {
                    conversationId = null;
                }
                ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(baseNoticeCardViewHolder2, (BaseNoticeCardViewHolder<C577040MdP<? extends SystemContent>>) context, (Context) 124);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationId, aLambdaS507S0200000_34, false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.vh.BaseNoticeCardViewHolder$setActionClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_streak_pet_vh_BaseNoticeCardViewHolder$setActionClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String simpleName;
        C1854630yFm.LJFF(((XEmojiGuideCellUI) aCListenerS46S0200000_34.l0).getXEmojiId());
        Lazy lazy = XEmojiBiz.LIZ;
        Context activity = (Context) aCListenerS46S0200000_34.l1;
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        EmojiServiceProxy.get().LJJIJ();
        C1737610vD2.LIZ.LIZIZ(activity);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gif3.XEmojiGuideCellUI$onStubViewCreated$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_gif_XEmojiGuideCellUI$onStubViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        InterfaceC577420Me1 interfaceC577420Me1;
        C1707360uQF c1707360uQF = (C1707360uQF) aCListenerS46S0200000_34.l0;
        Message message = c1707360uQF.a;
        String simpleName = null;
        if (message != null) {
            View view2 = (View) aCListenerS46S0200000_34.l1;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("type", C1707370uQG.LIZ(c1707360uQF.a));
            C1866710yZG.LJFF("chat_video_quick_reply_click", c1849320y7D.builder());
            if (ImInputDrawerExp.LIZ(Integer.valueOf(c1707360uQF.d.getChatType()))) {
                RefMsgApi refMsgApiLIZIZ = C1710270uUw.LIZIZ(view2.getContext());
                if (refMsgApiLIZIZ != null) {
                    refMsgApiLIZIZ.onReferenceMsg(message, null);
                }
            } else {
                Context context = view2.getContext();
                if (context != null && (interfaceC577420Me1 = (InterfaceC577420Me1) InjectionViewModelKt.LIZIZ(context, "input_view_reference")) != null) {
                    interfaceC577420Me1.onReferenceMsg(message, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.backreply.BackReplyMsgViewRightLayout$init$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_backreply_BackReplyMsgViewRightLayout$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String xmojiId;
        StickerEmojiContent stickerEmojiContent = ((GifViewHolder) aCListenerS46S0200000_34.l0).c5;
        String simpleName = null;
        if (stickerEmojiContent != null) {
            xmojiId = stickerEmojiContent.getXmojiId();
        } else {
            xmojiId = null;
        }
        C1854630yFm.LJFF(xmojiId);
        Lazy lazy = XEmojiBiz.LIZ;
        Context activity = (Context) aCListenerS46S0200000_34.l1;
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        EmojiServiceProxy.get().LJJIJ();
        C1737610vD2.LIZ.LIZIZ(activity);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gif3.GifViewHolder$initView$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_gif_GifViewHolder$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS46S0200000_34 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS46S0200000_34.LIZ$1(Y.ACListenerS46S0200000_34, android.view.View):void");
    }

    public static void LIZ$12(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        List listEmptyList;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        String formatEnterFrom;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS46S0200000_34.l0)) {
            View view2 = (View) aCListenerS46S0200000_34.l0;
            Set<Message> value = ((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getListLogicApi().getSelectedData().getValue();
            if (value == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String str = "chat";
            if (((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo().isFormatChat() && ABFormatPublishExp.LIZ()) {
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listEmptyList, new AComparatorS62S0000000_8(12));
                List<Integer> list = C1745390vPa.LIZ;
                C1745390vPa.LIZIZ(view2.getContext(), ((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo(), listSortedWith, ((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo().getPreviousPage(), "bottom_tool_bar", MapsKt__MapsKt.emptyMap());
                SessionInfo sessionInfo = ((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                SessionInfo sessionInfo2 = ((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null && (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) != null && (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) != null) {
                    str = formatEnterFrom;
                }
                new C1711390uWk(sessionInfo, "click", str, "bottom_tool_bar").report();
            } else {
                FormatMultiChooseUI formatMultiChooseUI = (FormatMultiChooseUI) aCListenerS46S0200000_34.l1;
                if (formatMultiChooseUI.getSessionInfo().getLoadingByHalfScreen()) {
                    str = "chat_half";
                }
                MultiChooseFuncUI.reportMultiSelectPageClickEvent$default(formatMultiChooseUI, str, "publish", false, C1723450uqC.LIZ().LJII(((FormatMultiChooseUI) aCListenerS46S0200000_34.l1).getSessionInfo().getConversationId()), null, 16, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.multichoose.FormatMultiChooseUI$setupMsgPublishButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_rips_multichoose_FormatMultiChooseUI$setupMsgPublishButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        boolean z;
        Long lValueOf;
        String value;
        String value2;
        Integer numValueOf;
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value3;
        String str;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value4;
        Owner owner;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C1711350uWg c1711350uWg2 = ((FormatHalfTitleUI) aCListenerS46S0200000_34.l0).getFormatPlayServiceLogic().e;
        if (c1711350uWg2 != null && (interfaceC1162204ZtQl1 = c1711350uWg2.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
            Context context = ((View) aCListenerS46S0200000_34.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HashMap map = new HashMap();
            map.put("enter_from", "chat");
            map.put("enter_method", "click_head");
            iIMInternalFormatServiceLJ.openMyManagerPage(context, map);
        } else {
            SessionInfo sessionInfo = (SessionInfo) ((FormatHalfTitleUI) aCListenerS46S0200000_34.l0).getInjectionAware().get(SessionInfo.class, null);
            C1711360uWh c1711360uWh = C1711360uWh.LIZ;
            C1711350uWg c1711350uWg3 = ((FormatHalfTitleUI) aCListenerS46S0200000_34.l0).getFormatPlayServiceLogic().e;
            if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value4 = interfaceC1162704ZyKl1.getValue()) != null && (owner = value4.getOwner()) != null) {
                lValueOf = Long.valueOf(owner.getUserId());
            } else {
                lValueOf = null;
            }
            String avatarUid = String.valueOf(lValueOf);
            Context context2 = ((View) aCListenerS46S0200000_34.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            HashMap<String, String> map2 = new HashMap<>();
            FormatHalfTitleUI formatHalfTitleUI = (FormatHalfTitleUI) aCListenerS46S0200000_34.l0;
            map2.put("conversation_id", sessionInfo.getConversationId());
            C1711350uWg c1711350uWg4 = formatHalfTitleUI.getFormatPlayServiceLogic().e;
            String str2 = "";
            if (c1711350uWg4 == null || (interfaceC1702306eoFl1 = c1711350uWg4.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
                value = "";
            }
            map2.put("enter_from", value);
            C1711350uWg c1711350uWg5 = formatHalfTitleUI.getFormatPlayServiceLogic().e;
            if (c1711350uWg5 == null || (interfaceC1702306eoGl1 = c1711350uWg5.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
                value2 = "";
            }
            map2.put("enter_method", value2);
            FormatPlayServiceLogic formatPlayServiceLogic = formatHalfTitleUI.getFormatPlayServiceLogic();
            if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) != null && (value3 = interfaceC1162704ZyDl1.getValue()) != null && (str = value3.get("session_id")) != null) {
                str2 = str;
            }
            map2.put("chat_id", str2);
            FormatTitleFollowApi formatTitleFollowApi = formatHalfTitleUI.getFormatTitleFollowApi();
            if (formatTitleFollowApi != null) {
                numValueOf = Integer.valueOf(formatTitleFollowApi.getFollowStatus());
            } else {
                numValueOf = null;
            }
            map2.put("follow_status", String.valueOf(numValueOf));
            c1711360uWh.getClass();
            Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
            C1754270vdu.LJ().launchUserProfile(avatarUid, context2, true, map2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.tit1.FormatHalfTitleUI$onViewCreated$2$1$1", "com_ss_android_ugc_aweme_im_format_rips_title_FormatHalfTitleUI$onViewCreated$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String simpleName;
        long uid;
        aCListenerS46S0200000_34.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupMemberTagView groupMemberTagView = (GroupMemberTagView) aCListenerS46S0200000_34.l0;
            C1712550uYc c1712550uYc = (C1712550uYc) aCListenerS46S0200000_34.l1;
            groupMemberTagView.getClass();
            String tagDescriptionDialogSchema = ImGroupMemberTagSetting.LIZ().getTagDescriptionDialogSchema();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1712550uYc.LIZLLL);
            if (conversationLJII == null) {
                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "openTagDescriptionDialog, conversation is null");
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(C1748790vV4.LIZIZ(conversationLJII, c1712550uYc.LIZ.getTagKey(), c1712550uYc.LIZ.getLevelKey(), c1712550uYc.LIZ.getTagItem()));
                linkedHashMap.put("enter_from", c1712550uYc.LJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tagDescriptionDialogSchema);
                sb.append("&need_biz_data_scene=group_member_tag&conversation_id=");
                sb.append(conversationLJII.getConversationId());
                sb.append("&member_uid=");
                IMMember iMMember = c1712550uYc.LJ;
                if (iMMember != null) {
                    uid = iMMember.getUid();
                } else {
                    uid = 0;
                }
                sb.append(uid);
                sb.append("&tag_key=");
                sb.append(c1712550uYc.LIZ.getTagKey());
                sb.append("&enter_from=");
                sb.append(c1712550uYc.LJFF);
                sb.append("&extra_log_info=");
                sb.append(URLEncoder.encode(FormatExtensionKtKt.toJSONString(linkedHashMap), "UTF-8"));
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC1747610vTA hunter = PlatformAbility.LIZIZ.getHunter();
                Context context = groupMemberTagView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                hunter.LIZ(context, strRelease, conversationLJII, null, null, null, null, null);
                C1712550uYc c1712550uYc2 = groupMemberTagView.c;
                if (c1712550uYc2 != null) {
                    String str = c1712550uYc2.LIZLLL;
                    String tagKey = c1712550uYc2.LIZ.getTagKey();
                    String levelKey = c1712550uYc2.LIZ.getLevelKey();
                    TagItem tagItem = c1712550uYc2.LIZ.getTagItem();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("enter_from", c1712550uYc2.LJFF);
                    C1748790vV4.LIZJ(str, tagKey, levelKey, tagItem, linkedHashMap2);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagView$bindClick$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_tag_GroupMemberTagView$bindClick$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String simpleName;
        aCListenerS46S0200000_34.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getAnchorType(), "2")) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((IMStoryImageFeedViewHolder) aCListenerS46S0200000_34.l1).d, ((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getSchema());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getAnchorSceneName());
                sb.append("_view");
                smartRouteBuildRoute.withParam("track_detail", StringBuilderCache.release(sb));
                smartRouteBuildRoute.open();
                new C1746140vQn((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0, "_view").report();
            } else if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getAnchorType(), ProfileManager.VERSION)) {
                Context context = ((IMStoryImageFeedViewHolder) aCListenerS46S0200000_34.l1).d;
                String schema = ((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getSchema();
                Intrinsics.checkNotNullExpressionValue(schema, "getSchema(...)");
                C12KL.LIZIZ(context, schema, "screenshot_card_view_anchor");
                IMStoryImageFeedViewHolder iMStoryImageFeedViewHolder = (IMStoryImageFeedViewHolder) aCListenerS46S0200000_34.l1;
                String paramForSpecial = ((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getParamForSpecial();
                Intrinsics.checkNotNullExpressionValue(paramForSpecial, "getParamForSpecial(...)");
                String id = ((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                String title = ((StoryPictureContent.MicroGameData) aCListenerS46S0200000_34.l0).getTitle();
                Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                iMStoryImageFeedViewHolder.getClass();
                IMStoryImageFeedViewHolder.LJJIFFI("mp_click", paramForSpecial, id, title);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMStoryImageFeedViewHolder$bindMicroGameBtn$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_IMStoryImageFeedViewHolder$bindMicroGameBtn$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String string;
        Boolean boolValueOf;
        String conversationId;
        String conversationId2;
        boolean z;
        Object obj;
        String aid;
        CharSequence text;
        aCListenerS46S0200000_34.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            PineappleVideoRedPacketViewModel pineappleVideoRedPacketViewModel = ((C1732580v4v) aCListenerS46S0200000_34.l0).d;
            if (pineappleVideoRedPacketViewModel != null) {
                Context context = ((View) aCListenerS46S0200000_34.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1732580v4v c1732580v4v = (C1732580v4v) aCListenerS46S0200000_34.l0;
                Aweme aweme = c1732580v4v.b;
                SessionInfo sessionInfo = c1732580v4v.a;
                DmtTextView dmtTextView = c1732580v4v.c;
                if (dmtTextView != null && (text = dmtTextView.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                InterfaceC1732600v4x interfaceC1732600v4xYk1 = pineappleVideoRedPacketViewModel.Yk1();
                LifecycleOwner lifecycleOwner = pineappleVideoRedPacketViewModel.d;
                if (sessionInfo != null) {
                    boolValueOf = Boolean.valueOf(sessionInfo.isGroupChat());
                    conversationId = sessionInfo.getConversationId();
                } else {
                    boolValueOf = null;
                    conversationId = null;
                }
                interfaceC1732600v4xYk1.LJJIIJ(context, lifecycleOwner, aweme, boolValueOf, conversationId);
                if (sessionInfo != null) {
                    conversationId2 = sessionInfo.getConversationId();
                } else {
                    conversationId2 = null;
                }
                String str = "";
                if (string == null) {
                    string = "";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("conversation_id", conversationId2);
                c1849320y7D.LJJIFFI("anchor_type", "sf_redpacket");
                c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
                RPTypeStub rPTypeStubLJIIL = pineappleVideoRedPacketViewModel.Yk1().LJIIL(aweme);
                if (rPTypeStubLJIIL == RPTypeStub.RP || rPTypeStubLJIIL == RPTypeStub.RPM) {
                    c1849320y7D.LJJIFFI("redpacket_for", "usual");
                }
                if (sessionInfo != null && sessionInfo.isSingleChat()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c1849320y7D.LJJIFFI("chat_type", "private");
                } else if (sessionInfo != null && sessionInfo.isGroupChat()) {
                    c1849320y7D.LJJIFFI("chat_type", "group");
                }
                c1849320y7D.LJJIFFI("anchor_title", string);
                if (aweme == null || (obj = aweme.authorUserId) == null) {
                    obj = "";
                }
                c1849320y7D.LJI(obj, "author_id");
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str = aid;
                }
                c1849320y7D.LJJIFFI("group_id", str);
                C1866710yZG.LJFF("chat_video_anchor_click", c1849320y7D.builder());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.v.ShareAwemeBottomPineappleRedPacketViewStub$init$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_view_ShareAwemeBottomPineappleRedPacketViewStub$init$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        Resources resource;
        String secUid;
        boolean z;
        String str;
        String secUid2;
        ResourceInfo resourceInfo = (ResourceInfo) aCListenerS46S0200000_34.l0;
        String simpleName = null;
        if (resourceInfo != null && (resource = resourceInfo.getResource()) != null) {
            EmojiResourcesDetailActivity emojiResourcesDetailActivity = (EmojiResourcesDetailActivity) aCListenerS46S0200000_34.l1;
            if (resource.getDisplayName() != null && resource.getShowIconUrl() != null) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                IShareAbility share = platformAbility.getShare();
                long id = resource.getId();
                String displayName = resource.getDisplayName();
                Intrinsics.checkNotNull(displayName);
                String showIconUrl = resource.getShowIconUrl();
                Intrinsics.checkNotNull(showIconUrl);
                Author author = resource.getAuthor();
                String str2 = "";
                if (author == null || (secUid = author.getSecUid()) == null) {
                    secUid = "";
                }
                boolean z2 = true;
                if (emojiResourcesDetailActivity.c == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str3 = "chat";
                if (z) {
                    str = "chat";
                } else {
                    str = UGCMonitor.EVENT_COMMENT;
                }
                String str4 = emojiResourcesDetailActivity.f;
                if (str4 == null) {
                    str4 = "";
                }
                String description = resource.getDescription();
                if (description != null) {
                    str2 = description;
                }
                share.shareEmojiResource(emojiResourcesDetailActivity, id, displayName, showIconUrl, "store_emoji_detail", secUid, str, str4, str2);
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                long id2 = resource.getId();
                Author author2 = resource.getAuthor();
                if (author2 != null) {
                    secUid2 = author2.getSecUid();
                } else {
                    secUid2 = null;
                }
                if (emojiResourcesDetailActivity.c != 0) {
                    z2 = false;
                }
                InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
                C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                c1849320y7DLJI.LJJIFFI("enter_from", "store_emoji_detail");
                c1849320y7DLJI.LJIJJLI(id2, "emoji_set_id");
                c1849320y7DLJI.LJJIFFI("emoji_author_id", secUid2);
                if (!z2) {
                    str3 = UGCMonitor.EVENT_COMMENT;
                }
                c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str3);
                c1849320y7DLJI.LJJIFFI("enter_method", "click_share_button");
                mobEvent.onEventV3("share_emoji_panel", c1849320y7DLJI.builder());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.de.EmojiResourcesDetailActivity$refreshData$1", "com_ss_android_ugc_aweme_emoji_store_detail_EmojiResourcesDetailActivity$refreshData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS46S0200000_34 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS46S0200000_34.LIZ$3(Y.ACListenerS46S0200000_34, android.view.View):void");
    }

    public static void LIZ$4(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        List<Message> listEmptyList;
        String str;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        String formatEnterFrom;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS46S0200000_34.l0)) {
            View view2 = (View) aCListenerS46S0200000_34.l0;
            Set<Message> value = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getListLogicApi().getSelectedData().getValue();
            if (value == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String str2 = "chat";
            if (((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().isFormatChat() && ABFormatPublishExp.LIZ()) {
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listEmptyList, new AComparatorS62S0000000_8(8));
                C1727110uw6 c1727110uw6 = MsgPublishPreviewFragment.A;
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ActionType actionType = ActionType.FORMAT;
                SessionInfo sessionInfo = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                String previousPage = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().getPreviousPage();
                c1727110uw6.getClass();
                C1727110uw6.LIZ(context, actionType, sessionInfo, listSortedWith, "format_video", previousPage, "bottom_tool_bar", "format_message_publish_preview_page");
                SessionInfo sessionInfo2 = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                SessionInfo sessionInfo3 = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                if ((sessionInfo3 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo3) != null && (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) != null && (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) != null) {
                    str2 = formatEnterFrom;
                }
                new C1711390uWk(sessionInfo2, "click", str2, "bottom_tool_bar").report();
            } else if (((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().isSingleChat()) {
                IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "singlechat not support msg publish");
            } else {
                C1838840xqJ.LIZIZ.LJI().jg();
                Context context2 = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                SessionInfo sessionInfo4 = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo();
                String conversationId = ((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().getConversationId();
                String str3 = "chat_half";
                if (!((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().getLoadingByHalfScreen()) {
                    str = "chat";
                } else {
                    str = "chat_half";
                }
                GroupMsgPublishHelper.LIZ(new C1831000xdf(context2, view2, sessionInfo4, conversationId, listEmptyList, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_from", "long_press_multi_publish"))));
                MultiChooseFuncUI multiChooseFuncUI = (MultiChooseFuncUI) aCListenerS46S0200000_34.l1;
                if (!multiChooseFuncUI.getSessionInfo().getLoadingByHalfScreen()) {
                    str3 = "chat";
                }
                multiChooseFuncUI.reportMultiSelectPageClickEvent(str3, "publish", false, C1723450uqC.LIZ().LJII(((MultiChooseFuncUI) aCListenerS46S0200000_34.l1).getSessionInfo().getConversationId()), listEmptyList);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.multichoosemessage.MultiChooseFuncUI$setupMsgPublishButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_multichoosemessage_MultiChooseFuncUI$setupMsgPublishButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String strCellName;
        SessionInfo sessionInfoLJ;
        String str;
        SayHelloCellLogical sayHelloCellLogical;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = ((SayHelloCellUI) aCListenerS46S0200000_34.l0).getMHolderContext().LIZ();
        String simpleName = null;
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(SayHelloCellLogical.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = ((SayHelloCellUI) aCListenerS46S0200000_34.l0).getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null && (sessionInfoLJ = cellInteractLIZ2.LJ(strCellName)) != null) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = sessionInfoLJ.getConversationId();
            c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain((Emoji) aCListenerS46S0200000_34.l1));
            C1724660us9 c1724660us9 = new C1724660us9();
            Emoji emoji = (Emoji) aCListenerS46S0200000_34.l1;
            c1724660us9.LIZIZ = "mate_greeting";
            c1724660us9.LIZ = "chat";
            Map<String, String> map = c1724660us9.LJIIJJI;
            if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                str = "greet";
            } else {
                str = "click_greet_emoji";
            }
            map.put("emoji_from", str);
            Map<String, String> map2 = c1724660us9.LJIIJJI;
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            map2.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
            c1743650vMmLIZIZ.LJI(c1724660us9);
            c1743650vMmLIZIZ.LJII();
            CellInteract cellInteractLIZ3 = ((SayHelloCellUI) aCListenerS46S0200000_34.l0).getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null && (sayHelloCellLogical = (SayHelloCellLogical) cellInteractLIZ3.LJIJI(SayHelloCellLogical.class)) != null) {
                sayHelloCellLogical.reportEmojiClick((Emoji) aCListenerS46S0200000_34.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.SayHelloCellUI$onBindState$2$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_achievefriendavatar_SayHelloCellUI$onBindState$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String conversationId;
        Message message;
        Integer numValueOf;
        InterfaceC577420Me1 interfaceC577420Me1;
        SessionInfo sessionInfo;
        aCListenerS46S0200000_34.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Message message2 = ((C1702470uIM) aCListenerS46S0200000_34.l0).b;
            if (message2 != null) {
                conversationId = message2.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            C576840Md5 c576840Md5 = MessageEditManager.l;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c576840Md5.getClass();
            if (C576840Md5.LIZJ(context, conversationLJII) && (message = ((C1702470uIM) aCListenerS46S0200000_34.l0).b) != null) {
                Context context2 = ((View) aCListenerS46S0200000_34.l1).getContext();
                if (context2 != null && (sessionInfo = (SessionInfo) InjectionViewModelKt.LIZIZ(context2, "sessionInfo")) != null) {
                    numValueOf = Integer.valueOf(sessionInfo.getChatType());
                } else {
                    numValueOf = null;
                }
                if (ImInputDrawerExp.LIZ(numValueOf)) {
                    RefMsgApi refMsgApiLIZIZ = C1710270uUw.LIZIZ(((View) aCListenerS46S0200000_34.l1).getContext());
                    if (refMsgApiLIZIZ != null) {
                        refMsgApiLIZIZ.onReferenceMsg(message, null);
                    }
                } else {
                    Context context3 = ((View) aCListenerS46S0200000_34.l1).getContext();
                    if (context3 != null && (interfaceC577420Me1 = (InterfaceC577420Me1) InjectionViewModelKt.LIZIZ(context3, "input_view_reference")) != null) {
                        interfaceC577420Me1.onReferenceMsg(message, null);
                    }
                }
                Message message3 = ((C1702470uIM) aCListenerS46S0200000_34.l0).b;
                if (message3 != null) {
                    message3.addLocalExt("message_back_reply", "true");
                    IMInternalProxy.get().getMessageService().LJIIJ(message3);
                }
                GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = ((C1702470uIM) aCListenerS46S0200000_34.l0).c;
                if (groupMessageReplyServiceLogic != null) {
                    groupMessageReplyServiceLogic.LJIIZILJ(CollectionsKt___CollectionsKt.toMutableList((Collection) groupMessageReplyServiceLogic.LJIILLIIL().getMessageList()), "clickReply");
                }
                ((C1702470uIM) aCListenerS46S0200000_34.l0).setVisibility(8);
                String str = C1848800y6N.LIZ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                C1866710yZG.LJFF("click_group_ai_reply_button", c1849320y7D.builder());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.backreply.BottomBackReplyMsgView$init$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_backreply_BottomBackReplyMsgView$init$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        InterfaceC1707260uQ5 interfaceC1707260uQ5;
        LikeClickInteractor likeClickInteractorLIZ;
        String conversationId;
        int screenWidth;
        int screenHeight;
        Integer numValueOf;
        int[] inputViewLocation;
        int i;
        ChatPadServiceLogic chatPadServiceLogic;
        Activity activity;
        Lifecycle lifecycle;
        View view2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS46S0200000_34.l0) && (interfaceC1707260uQ5 = ((HadesGuideItemView) aCListenerS46S0200000_34.l1).b) != null && (likeClickInteractorLIZ = interfaceC1707260uQ5.LIZ()) != null) {
            HadesGuideItemView anchorView = (HadesGuideItemView) aCListenerS46S0200000_34.l1;
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            AbstractC1707130uPs abstractC1707130uPs = likeClickInteractorLIZ.LIZ;
            Message message = abstractC1707130uPs.LIZIZ;
            Conversation conversation = abstractC1707130uPs.LIZJ;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            if (message == null) {
                IMModuleTag iMModuleTag = IMModuleTag.HADES;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleGuideClick error due to currentMsg is null convId: ");
                sb.append(conversationId);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            } else {
                final HadesGuideWindowManager hadesGuideWindowManager = (HadesGuideWindowManager) likeClickInteractorLIZ.LJFF.getValue();
                AbstractC1707130uPs room = likeClickInteractorLIZ.LIZ;
                hadesGuideWindowManager.getClass();
                Intrinsics.checkNotNullParameter(room, "room");
                if (hadesGuideWindowManager.LIZ().isShowing()) {
                    IMLog2.LIZ(IMModuleTag.HADES, "HadesGuideWindowManager old popupWindow.isShowing return", null);
                } else {
                    hadesGuideWindowManager.f = message;
                    ((HadesEmojiWindowManager) hadesGuideWindowManager.e.getValue()).LIZIZ(message, hadesGuideWindowManager.LIZ(), room);
                    if (!((C1712320uYF) hadesGuideWindowManager.d.getValue()).LIZ((HadesEmojiWindowManager) hadesGuideWindowManager.e.getValue(), true) && (view2 = ((HadesEmojiWindowManager) hadesGuideWindowManager.e.getValue()).LJIIIZ) != null) {
                        view2.setVisibility(8);
                    }
                    Message message2 = hadesGuideWindowManager.f;
                    if (message2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                        message2 = null;
                    }
                    boolean zIsSelf = message2.isSelf();
                    int dimension = (int) hadesGuideWindowManager.a.getResources().getDimension(R.dimen.__res_0x7f07066c);
                    int iRoundToInt = (C1712390uYM.g * HadesGuideWindowManager.f10552m) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
                    Context context = anchorView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
                    if (chatScreenSizeLogic != null) {
                        screenWidth = chatScreenSizeLogic.LJIJI();
                    } else {
                        screenWidth = ScreenUtils.getScreenWidth(anchorView.getContext());
                    }
                    if (chatScreenSizeLogic != null) {
                        screenHeight = chatScreenSizeLogic.LJIJ();
                    } else {
                        screenHeight = ScreenUtils.getScreenHeight(anchorView.getContext());
                    }
                    View contentView = hadesGuideWindowManager.LIZ().getContentView();
                    SessionInfo sessionInfo = hadesGuideWindowManager.b;
                    if (sessionInfo != null) {
                        numValueOf = Integer.valueOf(sessionInfo.getChatType());
                    } else {
                        numValueOf = null;
                    }
                    if (ImInputDrawerExp.LIZ(numValueOf)) {
                        InputDrawerApi inputDrawerApi = hadesGuideWindowManager.i;
                        if (inputDrawerApi == null || (inputViewLocation = inputDrawerApi.getInputViewLocation()) == null) {
                            inputViewLocation = new int[]{0, 0};
                        }
                    } else {
                        InputApi inputApi = hadesGuideWindowManager.h;
                        if (inputApi == null || (inputViewLocation = inputApi.getInputViewLocation()) == null) {
                            inputViewLocation = new int[]{0, 0};
                        }
                    }
                    int[] iArrLIZ = Options.LIZ(anchorView, contentView, zIsSelf, inputViewLocation, new int[]{iRoundToInt, dimension}, screenWidth, screenHeight);
                    if (zIsSelf) {
                        i = 8388661;
                    } else {
                        i = 8388659;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(hadesGuideWindowManager.LIZ(), anchorView, i, iArrLIZ[0], iArrLIZ[1]);
                    hadesGuideWindowManager.LIZ().setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0uY5
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            Activity activity2;
                            Lifecycle lifecycle2;
                            HadesGuideWindowManager hadesGuideWindowManager2 = hadesGuideWindowManager;
                            Context context2 = hadesGuideWindowManager2.a;
                            if ((context2 instanceof FragmentActivity) && (activity2 = (Activity) context2) != null) {
                                C579310Mh4.LIZJ().getClass();
                                LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity2);
                                if (lifecycleOwnerLIZLLL != null && (lifecycle2 = lifecycleOwnerLIZLLL.getLifecycle()) != null) {
                                    lifecycle2.removeObserver(hadesGuideWindowManager2);
                                }
                            }
                            EventBusWrapper.unregister(hadesGuideWindowManager2);
                            ListLogicApi listLogicApi = hadesGuideWindowManager2.g;
                            if (listLogicApi != null) {
                                listLogicApi.unregisterMessageListener(hadesGuideWindowManager2.l);
                            }
                            ChatPadServiceLogic chatPadServiceLogic2 = hadesGuideWindowManager2.j;
                            if (chatPadServiceLogic2 != null) {
                                chatPadServiceLogic2.LJIJJ(hadesGuideWindowManager2.k);
                            }
                        }
                    });
                    Context context2 = hadesGuideWindowManager.a;
                    if ((context2 instanceof FragmentActivity) && (activity = (Activity) context2) != null) {
                        C579310Mh4.LIZJ().getClass();
                        LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
                        if (lifecycleOwnerLIZLLL != null && (lifecycle = lifecycleOwnerLIZLLL.getLifecycle()) != null) {
                            lifecycle.addObserver(hadesGuideWindowManager);
                        }
                    }
                    EventBusWrapper.register(hadesGuideWindowManager);
                    ListLogicApi listLogicApi = hadesGuideWindowManager.g;
                    if (listLogicApi != null) {
                        listLogicApi.registerMessageListener(hadesGuideWindowManager.l, false);
                    }
                    SessionInfo sessionInfo2 = hadesGuideWindowManager.b;
                    if (sessionInfo2 != null && sessionInfo2.isInPadMode() && (hadesGuideWindowManager.a instanceof LifecycleOwner) && (chatPadServiceLogic = hadesGuideWindowManager.j) != null) {
                        chatPadServiceLogic.LJIJI(hadesGuideWindowManager.k);
                    }
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, conversationId);
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("action_type", "click");
                    C561100Lsn.LIZ(c1849320y7D, "fast_emoji_guide");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.HadesGuideItemView$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_HadesGuideItemView$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS46S0200000_34 aCListenerS46S0200000_34, View view) {
        String innerPushEnterFrom;
        String str;
        String str2;
        Map<String, String> ext;
        Map<String, String> ext2;
        Long lValueOf;
        long orderIndex;
        Long lValueOf2;
        long orderIndex2;
        aCListenerS46S0200000_34.getClass();
        STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
        Conversation conversation = (Conversation) aCListenerS46S0200000_34.l0;
        Message message = (Message) aCListenerS46S0200000_34.l1;
        sTFinishNoticeHelper.getClass();
        Activity topActivity = ActivityStack.getTopActivity();
        int conversationType = conversation.getConversationType();
        boolean z = !C1865790yXm.LJIIL();
        if (z) {
            innerPushEnterFrom = "push_quickchat";
        } else {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy == null || (innerPushEnterFrom = proxy.getInnerPushEnterFrom()) == null) {
                innerPushEnterFrom = "others";
            }
        }
        String simpleName = null;
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            JSONObject jSONObject = new JSONObject();
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = String.valueOf(jLJ);
            c0lkr.LJI = innerPushEnterFrom;
            c0lkr.LJII = "inner_push";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(11);
            businessExtra.setNeedHalfScreen(z);
            if (message != null) {
                lValueOf2 = Long.valueOf(message.getMsgId());
            } else {
                lValueOf2 = null;
            }
            businessExtra.setTargetMsgId(lValueOf2);
            if (message != null) {
                orderIndex2 = message.getOrderIndex();
            } else {
                orderIndex2 = 0;
            }
            businessExtra.setTargetMsgOrderIndex(orderIndex2);
            businessExtra.setShareId(ConversationExtKt.LJJLIIIJL(conversation));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(topActivity, c0lkr.LIZ(), null);
        } else if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
            C0LKR c0lkr2 = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr2.LIZLLL = conversation.getConversationId();
            c0lkr2.LJI = innerPushEnterFrom;
            c0lkr2.LJII = "inner_push";
            EnterChatParamsV2.BusinessExtra businessExtra2 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra2.setEnterFromEnum(11);
            businessExtra2.setNeedHalfScreen(z);
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            businessExtra2.setTargetMsgId(lValueOf);
            if (message != null) {
                orderIndex = message.getOrderIndex();
            } else {
                orderIndex = 0;
            }
            businessExtra2.setTargetMsgOrderIndex(orderIndex);
            businessExtra2.setShareId(ConversationExtKt.LJJLIIIJL(conversation));
            c0lkr2.LJIIIIZZ = businessExtra2;
            iChatRoomServiceLIZIZ2.LJJLIIIJJI(topActivity, c0lkr2.LIZ(), null);
        } else if (conversationType == IMEnum.ConversationType.CONSULT_CHAT) {
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null && (ext2 = coreInfo.getExt()) != null) {
                str = ext2.get("a:s_service_provider_uid");
            } else {
                str = null;
            }
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null) {
                str2 = ext.get("a:s_service_provider_sec_uid");
            } else {
                str2 = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            C0FXG.LJFF(new ALambdaS161S1200000_34(jSONObject2, conversation, str2, 9));
            IChatRoomService iChatRoomServiceLIZIZ3 = C1754270vdu.LIZIZ();
            C0LKR c0lkr3 = new C0LKR(ChatRoomEnterType.TypeConsult.getIntValue());
            c0lkr3.LIZLLL = conversation.getConversationId();
            c0lkr3.LJFF = str;
            EnterChatParamsV2.BusinessExtra businessExtra3 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra3.setConsultRole(conversation.getRole());
            businessExtra3.setNeedHalfScreen(true);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            businessExtra3.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            c0lkr3.LJIIIIZZ = businessExtra3;
            iChatRoomServiceLIZIZ3.LJJLIIIJJI(topActivity, c0lkr3.LIZ(), AFLambdaS365S0000000_12.get$arr$(435));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeHelper$showSTFinishNoticeInnerPush$request$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_shoottogether_STFinishNoticeHelper$showSTFinishNoticeInnerPush$request$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS46S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
