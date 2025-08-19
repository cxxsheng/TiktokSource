package Y;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C0XNL;
import X.C1373505Ja;
import X.C1703320uJj;
import X.C1703330uJk;
import X.C1705010uMS;
import X.C1706450uOm;
import X.C1706460uOn;
import X.C1708070uRO;
import X.C1708430uRy;
import X.C1708440uRz;
import X.C1709040uSx;
import X.C1709360uTT;
import X.C1710440uVD;
import X.C1711390uWk;
import X.C1712830uZ4;
import X.C1712840uZ5;
import X.C1712920uZD;
import X.C1717130ug0;
import X.C1718210uhk;
import X.C1718230uhm;
import X.C1726060uuP;
import X.C1726380uuv;
import X.C1726410uuy;
import X.C1730820v25;
import X.C1732540v4r;
import X.C1732550v4s;
import X.C1732570v4u;
import X.C1732760v5D;
import X.C1732780v5F;
import X.C1732790v5G;
import X.C1733910v74;
import X.C1736770vBg;
import X.C1737330vCa;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739640vGJ;
import X.C1739780vGX;
import X.C1739920vGl;
import X.C1739950vGo;
import X.C1739970vGq;
import X.C1740110vH4;
import X.C1740530vHk;
import X.C1741480vJH;
import X.C1741590vJS;
import X.C1741650vJY;
import X.C1742510vKw;
import X.C1742520vKx;
import X.C1742570vL2;
import X.C1745020vOz;
import X.C1750010vX2;
import X.C1750020vX3;
import X.C1753330vcO;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1837460xo5;
import X.C1844710xzm;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1866920yZb;
import X.C2119008Bt;
import X.C2248421Csf;
import X.C503600JiF;
import X.C575930Mbc;
import X.InterfaceC1709370uTU;
import X.InterfaceC1709990uUU;
import X.InterfaceC1718330uhw;
import X.InterfaceC1718370ui0;
import X.InterfaceC1722610uoq;
import X.InterfaceC1849290y7A;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallPageVM;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMDanmuEmojiEntranceFixSetting;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.manager.EmojiManagerActivity;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo;
import com.ss.android.ugc.aweme.emoji.store.author.VipEmojiAuthorListActivity;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiState;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.abtest.EditMessageOptSettings;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.abtest.PrivateVoidRoleIdBlackList;
import com.ss.android.ugc.aweme.im.business.awemereplypage.ReplyKeyboardDialogFragment;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.StrangeGreetEmojiViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.call.ChatCallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.business.menusettingpage.FragmentType;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuPreviewFragment;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchLogic;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchUI;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ecommerce.IMVideoPlayViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.FansGroupBadMembersManageFragmentOld;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACListenerS71S0100000_34 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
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
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
        }
    }

    public static final void onClick$41(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ((EmojiManagerActivity) aCListenerS71S0100000_34.l0).finish();
    }

    public ACListenerS71S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$27(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        T t2 = ((C1732540v4r) aCListenerS71S0100000_34.l0).v2;
        if (t2 != 0) {
            C1732570v4u.LIZIZ((ShareAwemeContent) t2.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$28(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        T t2 = ((C1732540v4r) aCListenerS71S0100000_34.l0).v2;
        if (t2 != 0) {
            C1732570v4u.LIZIZ((ShareAwemeContent) t2.LIZIZ);
        }
    }

    public static final void onClick$0(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$0(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$1(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$10(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$10(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$11(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$11(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$12(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$12(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$13(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$13(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$14(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$14(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$15(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$15(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$16(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$16(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$17(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$17(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$18(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$18(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$19(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$19(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$2(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$20(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$20(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$21(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$21(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$22(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$22(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$23(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$23(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$24(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$24(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$25(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$25(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$26(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$26(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$3(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$3(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$30(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$27(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$31(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$28(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$32(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$29(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$33(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$30(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$34(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$31(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$35(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$32(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$36(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$33(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$37(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$34(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$38(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$35(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$39(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$36(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$4(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$4(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$40(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$37(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$45(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$38(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$5(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$5(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$6(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$6(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$7(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$7(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$8(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$8(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$9(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS71S0100000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS71S0100000_34.class.getName());
            LIZ$9(aCListenerS71S0100000_34, view);
        }
    }

    public static final void onClick$43(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        EmojiManagerActivity emojiManagerActivity = (EmojiManagerActivity) aCListenerS71S0100000_34.l0;
        emojiManagerActivity.getClass();
        DmtDialog.Builder builder = new DmtDialog.Builder(emojiManagerActivity);
        builder.setMessage(R.string.__res_0x7f113e52);
        builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS556S0100000_34(emojiManagerActivity, 3));
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        DmtDialog dmtDialogCreate = builder.create();
        Intrinsics.checkNotNullParameter(dmtDialogCreate, "<this>");
        dmtDialogCreate.showDefaultDialog();
    }

    public static void LIZ$19(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        InterfaceC1718370ui0 interfaceC1718370ui0;
        aCListenerS71S0100000_34.getClass();
        if (!C1866920yZb.LIZ(view.getContext()) && (interfaceC1718370ui0 = ((CommonActionBar) aCListenerS71S0100000_34.l0).LJI) != null) {
            Intrinsics.checkNotNull(view);
            interfaceC1718370ui0.LIZ(view, new C1718210uhk(((CommonActionBar) aCListenerS71S0100000_34.l0).LIZ), 0, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS71S0100000_34.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.CommonActionBar$sendClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_CommonActionBar$sendClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$42(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        EmojiManagerActivity emojiManagerActivity = (EmojiManagerActivity) aCListenerS71S0100000_34.l0;
        C1741590vJS c1741590vJS = emojiManagerActivity.a;
        if (c1741590vJS.b) {
            c1741590vJS.b = false;
            c1741590vJS.c.clear();
            emojiManagerActivity.c.setText(emojiManagerActivity.getString(R.string.__res_0x7f112acf));
            emojiManagerActivity.X3();
            emojiManagerActivity.b.getEndText().setText(R.string.__res_0x7f112aea);
            emojiManagerActivity.b.getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(emojiManagerActivity.getResources(), R.color.TextPrimary));
            emojiManagerActivity.e.setVisibility(8);
            C1741590vJS c1741590vJS2 = emojiManagerActivity.a;
            c1741590vJS2.notifyItemRangeChanged(0, c1741590vJS2.getItemCount(), 100);
            return;
        }
        emojiManagerActivity.Y3();
        C1741590vJS c1741590vJS3 = emojiManagerActivity.a;
        c1741590vJS3.notifyItemRangeChanged(0, c1741590vJS3.getItemCount(), 10);
    }

    public static final void onClick$44(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        EmojiManagerActivity emojiManagerActivity = (EmojiManagerActivity) aCListenerS71S0100000_34.l0;
        emojiManagerActivity.getClass();
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("favorite_emoji_top");
        emojiManagerActivity.showProgressDialog(emojiManagerActivity.getString(R.string.__res_0x7f113eb0));
        EmojiServiceProxy.get().LJIILLIIL();
        if (!C1741480vJH.LIZ.LJIIZILJ(true, false, "", null, (Emoji[]) ((ArrayList) emojiManagerActivity.a.LLLLLIL()).toArray(new Emoji[0]))) {
            emojiManagerActivity.dismissProgressDialog();
        }
    }

    public static void LIZ$1(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        C1740110vH4 c1740110vH4;
        Resources resources;
        Author author;
        String chatType;
        AbstractC1739910vGk abstractC1739910vGk = ((C1739640vGJ) aCListenerS71S0100000_34.l0).z;
        String simpleName = null;
        if ((abstractC1739910vGk instanceof C1740110vH4) && (c1740110vH4 = (C1740110vH4) abstractC1739910vGk) != null && (resources = c1740110vH4.LJIILIIL) != null && (author = resources.getAuthor()) != null) {
            C1739640vGJ c1739640vGJ = (C1739640vGJ) aCListenerS71S0100000_34.l0;
            Context context = c1739640vGJ.x;
            int callerType = c1739640vGJ.y.getCallerType();
            EmojiExtParams emojiExtParams = c1739640vGJ.y.extParams;
            if (emojiExtParams != null) {
                chatType = emojiExtParams.getChatType();
            } else {
                chatType = null;
            }
            C1741650vJY.LIZ(context, author, callerType, chatType);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.sto.StorePageAdapter$AuthorMoreViewHolder$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_store_StorePageAdapter$AuthorMoreViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        ((AnnouncementViewHolderRips) aCListenerS71S0100000_34.l0).getClass();
        ((AnnouncementViewHolderRips) aCListenerS71S0100000_34.l0).LIZIZ.requestToHide();
        AnnouncementInfo announcementInfo = ((AnnouncementViewHolderRips) aCListenerS71S0100000_34.l0).LJII;
        if (announcementInfo != null && announcementInfo.getType() == 1) {
            ((C1753330vcO) ((AnnouncementViewHolderRips) aCListenerS71S0100000_34.l0).LJI.getValue()).Zk1();
        }
        ((AnnouncementViewHolderRips) aCListenerS71S0100000_34.l0).LIZ("close");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.ann3.AnnouncementViewHolderRips$setClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_announcement_AnnouncementViewHolderRips$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS71S0100000_34 r7, android.view.View r8) {
        /*
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips) r0
            com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo r0 = r0.LJII
            if (r0 == 0) goto L4e
            int r0 = r0.getType()
            r6 = 1
            if (r0 != r6) goto L4e
        Lf:
            r5 = 10
            androidx.fragment.app.Fragment r4 = X.C1728220uxt.LIZ(r5, r8)
            X.0vcW r3 = com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog.Companion
            android.content.Context r2 = r8.getContext()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips) r0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r0.getSessionInfo()
            java.lang.String r1 = r0.getConversationId()
            r3.getClass()
            if (r2 == 0) goto L3b
            if (r1 == 0) goto L3b
            com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog r0 = new com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog
            r0.<init>(r2, r1, r6)
            X.C1451405fR.LIZ(r0, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
        L3b:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips) r1
            java.lang.String r0 = "read"
            r1.LIZ(r0)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementViewHolderRips) r0
            com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic r0 = r0.LIZIZ
            r0.requestToHide()
            goto L50
        L4e:
            r6 = 0
            goto Lf
        L50:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9a
            if (r0 == 0) goto La6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9a
            if (r0 == 0) goto La6
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L9a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9a
            r2.<init>()     // Catch: java.lang.Exception -> L9a
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9a
            r2.append(r0)     // Catch: java.lang.Exception -> L9a
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L9a
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L9a
            r2.append(r0)     // Catch: java.lang.Exception -> L9a
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> L9a
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L9a
            r2.append(r0)     // Catch: java.lang.Exception -> L9a
            r2.append(r1)     // Catch: java.lang.Exception -> L9a
            r2.append(r3)     // Catch: java.lang.Exception -> L9a
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L9a
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L9a
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L9a
            return
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.ann3.AnnouncementViewHolderRips$setClickListener$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_chat_feature_announcement_AnnouncementViewHolderRips$setClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$12(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    public static void LIZ$13(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        aCListenerS71S0100000_34.getClass();
        C1754050vdY.LJ().LJJLIIJ(((PigeonDarenTipUI) aCListenerS71S0100000_34.l0).sessionInfo.getConversationId());
        String simpleName = null;
        PigeonDarenTipUI.setVisibilityWithAnim$default((PigeonDarenTipUI) aCListenerS71S0100000_34.l0, 8, null, 2, null);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(((PigeonDarenTipUI) aCListenerS71S0100000_34.l0).sessionInfo.getChatType()))) {
            ((PigeonDarenTipUI) aCListenerS71S0100000_34.l0).getChatBottomApi().setDividerVisibility(8);
        } else {
            ((PigeonDarenTipUI) aCListenerS71S0100000_34.l0).getInputApi().setDividerVisibility(8);
        }
        ((PigeonDarenTipUI) aCListenerS71S0100000_34.l0).getLogic().requestCheckPriority();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.pigeondaren.PigeonDarenTipUI$obtainClickHandle$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_pigeondaren_PigeonDarenTipUI$obtainClickHandle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        C1709360uTT c1709360uTT;
        String str;
        InterfaceC1709370uTU interfaceC1709370uTUM858getActionParam = ((MoveMessageTopBarUI) aCListenerS71S0100000_34.l0).m858getActionParam();
        if (interfaceC1709370uTUM858getActionParam != null && interfaceC1709370uTUM858getActionParam.CN(((MoveMessageTopBarUI) aCListenerS71S0100000_34.l0).getSessionInfo().getConversationId()) && (c1709360uTT = (C1709360uTT) ((MoveMessageTopBarUI) aCListenerS71S0100000_34.l0).getUiState().getValue()) != null && (str = c1709360uTT.e) != null) {
            C1726060uuP.LIZJ(str, "conversation_top", "smart_router");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.transferentity.MoveMessageTopBarUI$onViewCreated$3", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_transferentity_MoveMessageTopBarUI$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String conversationId;
        aCListenerS71S0100000_34.getClass();
        new C1854550yFe();
        SessionInfo sessionInfo = ((C1712840uZ5) aCListenerS71S0100000_34.l0).LIZIZ;
        String simpleName = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        C1712920uZD c1712920uZD = ((C1712840uZ5) aCListenerS71S0100000_34.l0).LJIIJ;
        if (c1712920uZD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c1712920uZD = null;
        }
        C1854550yFe.LLILII(null, conversationId, c1712920uZD.LIZ(), true, new HashMap());
        C1712920uZD c1712920uZD2 = ((C1712840uZ5) aCListenerS71S0100000_34.l0).LJIIJ;
        if (c1712920uZD2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c1712920uZD2 = null;
        }
        Integer numLIZIZ = c1712920uZD2.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 100203) {
            Function0<Unit> function0LIZIZ = ((C1712840uZ5) aCListenerS71S0100000_34.l0).LIZIZ();
            if (function0LIZIZ != null) {
                function0LIZIZ.invoke();
            }
            C1754050vdY.LJ().LJJLIL(true);
            C1754050vdY.LJ().LJZI();
        }
        Function0<Unit> function0LIZIZ2 = ((C1712840uZ5) aCListenerS71S0100000_34.l0).LIZIZ();
        if (function0LIZIZ2 != null) {
            function0LIZIZ2.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gre2.GreetingEmojiBarView$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_emojihorizontal_greeting_GreetingEmojiBarView$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        AICommonServiceLogic aiCommonServiceLogic;
        SendMsgNlTipsApi sendMsgNlTipsApi;
        LiveData<List<MediaModel>> liveDataExposeState;
        List<MediaModel> value;
        aCListenerS71S0100000_34.getClass();
        if (!C1866920yZb.LIZ(view.getContext()) && ((aiCommonServiceLogic = ((InputDrawerUI) aCListenerS71S0100000_34.l0).getAiCommonServiceLogic()) == null || !aiCommonServiceLogic.LJIIZILJ())) {
            AlbumQuickSendApi albumQuickSendApi = ((InputDrawerUI) aCListenerS71S0100000_34.l0).getAlbumQuickSendApi();
            if (albumQuickSendApi != null && (liveDataExposeState = albumQuickSendApi.exposeState()) != null && (value = liveDataExposeState.getValue()) != null && !value.isEmpty()) {
                AlbumQuickSendApi albumQuickSendApi2 = ((InputDrawerUI) aCListenerS71S0100000_34.l0).getAlbumQuickSendApi();
                if (albumQuickSendApi2 != null) {
                    albumQuickSendApi2.sendImage((Context) ((InputDrawerUI) aCListenerS71S0100000_34.l0).getInjectionAware().get(Context.class, null), false, false);
                }
            } else {
                ((InputDrawerUI) aCListenerS71S0100000_34.l0).sendMsg(false);
                if (IMSendMsgWithNlExp.LIZ() && (sendMsgNlTipsApi = ((InputDrawerUI) aCListenerS71S0100000_34.l0).getSendMsgNlTipsApi()) != null) {
                    sendMsgNlTipsApi.onSendMsg();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS71S0100000_34.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.dra6.InputDrawerUI$setupSendButton$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_drawer_InputDrawerUI$setupSendButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS71S0100000_34 r6, android.view.View r7) {
        /*
            r6.getClass()
            r0 = 500(0x1f4, double:2.47E-321)
            boolean r0 = X.C1373505Ja.LIZIZ(r7, r0)
            r4 = 0
            if (r0 != 0) goto L61
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r0
            android.content.Context r0 = r0.getContext()
            boolean r0 = X.C1866920yZb.LIZ(r0)
            if (r0 != 0) goto L61
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r1
            X.0ui7 r0 = r1.f
            r1.LJ(r0)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r0
            X.0ui7 r2 = r0.f
            r5 = 0
            if (r2 == 0) goto L47
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LJII(r1, r4)
            if (r0 != 0) goto L47
        L3b:
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r1
            X.0ui7 r0 = r1.f
            if (r0 == 0) goto L61
            r1.LJI(r0)
            goto L61
        L47:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r3 = r0.getMIcon()
            if (r3 == 0) goto L3b
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView) r0
            X.0ui0 r2 = r0.e
            if (r2 == 0) goto L3b
            X.0ui7 r1 = r0.f
            int r0 = r0.g
            r2.LIZ(r3, r1, r0, r5)
            goto L3b
        L61:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lad
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Lb9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lad
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Lb9
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lad
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lad
            r2.<init>()     // Catch: java.lang.Exception -> Lad
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lad
            r2.append(r0)     // Catch: java.lang.Exception -> Lad
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lad
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lad
            r2.append(r0)     // Catch: java.lang.Exception -> Lad
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lad
            if (r7 == 0) goto L9a
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lad
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lad
        L9a:
            r2.append(r4)     // Catch: java.lang.Exception -> Lad
            r2.append(r1)     // Catch: java.lang.Exception -> Lad
            r2.append(r3)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lad
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lad
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lad
            return
        Lad:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.InputChannelItemView$initView$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_InputChannelItemView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$18(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS71S0100000_34 r8, android.view.View r9) {
        /*
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew) r0
            com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi r0 = r0.getBusinessTopBarApi()
            if (r0 == 0) goto Ld
            r0.close()
        Ld:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew) r0
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r0.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew) r0
            r0.onUnreadSkipClick()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew) r0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r0.unreadContentTv
            r4 = 0
            if (r0 != 0) goto L29
            java.lang.String r0 = "unreadContentTv"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r4
        L29:
            java.lang.CharSequence r6 = r0.getText()
            java.lang.String r5 = "getString(...)"
            r7 = 0
            r3 = 1
            if (r6 == 0) goto L86
            int r0 = r6.length()
            if (r0 <= 0) goto L82
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837368(0x7f1141b8, float:1.930793E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = kotlin.text.StringsKt.startsWith(r6, r0, r3)
            if (r0 == 0) goto L82
            r2 = 1
        L4e:
            int r0 = r6.length()
            if (r0 <= 0) goto L69
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838019(0x7f114443, float:1.930925E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = kotlin.text.StringsKt.startsWith(r6, r0, r3)
            if (r0 == 0) goto L69
            r7 = 1
        L69:
            if (r2 == 0) goto L7d
            java.lang.String r2 = "owner_msg"
        L6d:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsUINew) r0
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r1 = r0.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew) r1
            java.lang.String r0 = "chat_anchor_click"
            r1.logTipsEvent(r0, r2)
            goto L89
        L7d:
            if (r7 == 0) goto L86
            java.lang.String r2 = "mention_by_others"
            goto L6d
        L82:
            r2 = 0
            if (r6 == 0) goto L69
            goto L4e
        L86:
            java.lang.String r2 = "important_msg"
            goto L6d
        L89:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld5
            if (r0 == 0) goto Le1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld5
            if (r0 == 0) goto Le1
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld5
            r2.<init>()     // Catch: java.lang.Exception -> Ld5
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld5
            r2.append(r0)     // Catch: java.lang.Exception -> Ld5
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld5
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Ld5
            r2.append(r0)     // Catch: java.lang.Exception -> Ld5
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld5
            if (r9 == 0) goto Lc2
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Ld5
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld5
        Lc2:
            r2.append(r4)     // Catch: java.lang.Exception -> Ld5
            r2.append(r1)     // Catch: java.lang.Exception -> Ld5
            r2.append(r3)     // Catch: java.lang.Exception -> Ld5
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld5
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld5
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld5
            return
        Ld5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.msganchor.importantmsg.ImportantMsgTipsUINew$initViews$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_chat_feature_msganchor_importantmsg_ImportantMsgTipsUINew$initViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$20(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    public static void LIZ$21(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        aCListenerS71S0100000_34.getClass();
        int id = view.getId();
        TextView textView = ((StrangerBarUI) aCListenerS71S0100000_34.l0).blackView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackView");
            textView = null;
        }
        if (id == textView.getId()) {
            ((StrangerBarUI) aCListenerS71S0100000_34.l0).getLogic().clickBlock();
        } else {
            int id2 = view.getId();
            TextView textView3 = ((StrangerBarUI) aCListenerS71S0100000_34.l0).confirmView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmView");
                textView3 = null;
            }
            if (id2 == textView3.getId()) {
                ((StrangerBarUI) aCListenerS71S0100000_34.l0).getLogic().clickConfirm();
            } else {
                int id3 = view.getId();
                TextView textView4 = ((StrangerBarUI) aCListenerS71S0100000_34.l0).rejectView;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rejectView");
                } else {
                    textView2 = textView4;
                }
                if (id3 == textView2.getId()) {
                    StrangerBarUI strangerBarUI = (StrangerBarUI) aCListenerS71S0100000_34.l0;
                    if (strangerBarUI.isReject) {
                        strangerBarUI.getLogic().clickReject();
                    } else {
                        strangerBarUI.getLogic().clickDelete();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS71S0100000_34.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.str3.strangerbar.StrangerBarUI$obtainClickHandle$1", "com_ss_android_ugc_aweme_im_business_chat_feature_stranger_strangerbar_StrangerBarUI$obtainClickHandle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ChatCallContent chatCallContent;
        String str;
        XrMobEnterFrom xrMobEnterFrom;
        IMUser singleChatFromUser;
        ChatCallViewHolder chatCallViewHolder = (ChatCallViewHolder) aCListenerS71S0100000_34.l0;
        BaseContent baseContent = chatCallViewHolder.C1;
        String simpleName = null;
        if ((baseContent instanceof ChatCallContent) && (chatCallContent = (ChatCallContent) baseContent) != null) {
            if (chatCallContent.isNewStyle()) {
                str = "msg_new";
            } else {
                str = "msg";
            }
            PrivateVoidRoleIdBlackList privateVoidRoleIdBlackList = PrivateVoidRoleIdBlackList.LIZ;
            SessionInfo sessionInfo = chatCallViewHolder.n4;
            privateVoidRoleIdBlackList.getClass();
            if (!PrivateVoidRoleIdBlackList.LIZ(sessionInfo)) {
                SessionInfo sessionInfo2 = chatCallViewHolder.n4;
                if (sessionInfo2 != null && sessionInfo2.getLoadingByHalfScreen()) {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
                } else {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT;
                }
                XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
                SessionInfo sessionInfo3 = chatCallViewHolder.n4;
                if (sessionInfo3 != null) {
                    singleChatFromUser = sessionInfo3.getSingleChatFromUser();
                } else {
                    singleChatFromUser = null;
                }
                xrtcAwemeService.LJJJJZI(new StartIMSingleCallParams(singleChatFromUser, null, null, false, str, "chat", chatCallContent.getCameraOff(), null, null, false, null, null, null, null, null, null, xrMobParams), platformAbility.getXrtcAwemeService().LJJL(chatCallViewHolder.n4), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.call.ChatCallViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_call_ChatCallViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        aCListenerS71S0100000_34.getClass();
        Message message = LightCameraInteractiveHelper.LIZ;
        if (LightCameraInteractiveHelper.LJIIJ(((C1705010uMS) aCListenerS71S0100000_34.l0).Z2()) && !((C1705010uMS) aCListenerS71S0100000_34.l0).u2) {
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJJIL("click", "lite_emoji");
            PlatformAbility.LIZIZ.getCamera().LJFF(((C1705010uMS) aCListenerS71S0100000_34.l0).Z2(), view.getContext(), ((C1705010uMS) aCListenerS71S0100000_34.l0).n4, "doing_what_reply");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gif3.LightCameraInteractiveGifViewHolder$initView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_gif_LightCameraInteractiveGifViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        C1710440uVD c1710440uVD = (C1710440uVD) aCListenerS71S0100000_34.l0;
        if (c1710440uVD.e != null) {
            MessageEditManager messageEditManager = (MessageEditManager) c1710440uVD.h.getValue();
            if (messageEditManager != null) {
                messageEditManager.LIZ();
            }
            Function1<? super C1710440uVD, Unit> function1 = ((C1710440uVD) aCListenerS71S0100000_34.l0).e;
            Intrinsics.checkNotNull(function1);
            function1.invoke((C1710440uVD) aCListenerS71S0100000_34.l0);
        } else {
            c1710440uVD.b.setVisibility(8);
            MessageEditManager messageEditManager2 = (MessageEditManager) ((C1710440uVD) aCListenerS71S0100000_34.l0).h.getValue();
            if (messageEditManager2 != null) {
                messageEditManager2.LIZ();
            }
            if (ImInputDrawerExp.LIZ(Integer.valueOf(((C1710440uVD) aCListenerS71S0100000_34.l0).a.getChatType()))) {
                EditingMsgApi editingMsgApi = (EditingMsgApi) ((C1710440uVD) aCListenerS71S0100000_34.l0).i.getValue();
                if (editingMsgApi != null) {
                    editingMsgApi.clear(EditMessageOptSettings.LIZ());
                }
            } else {
                InputApi inputApi = (InputApi) ((C1710440uVD) aCListenerS71S0100000_34.l0).j.getValue();
                if (inputApi != null) {
                    inputApi.abortEditMsg(EditMessageOptSettings.LIZ());
                }
            }
            ((C1710440uVD) aCListenerS71S0100000_34.l0).panelClear();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.edi.EditSubDraftTitlePanel$closeIv$1$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_textd_edit_EditSubDraftTitlePanel$closeIv$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        List<C1726380uuv> listLIZ;
        Fragment iMChatMenuPreviewFragment;
        FragmentTransaction fragmentTransactionBeginTransaction;
        MutableLiveData<C1726410uuy> mutableLiveDataZk1;
        C1726410uuy value;
        IMChatMenuViewModel iMChatMenuViewModelIV = ((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).IV();
        String simpleName = null;
        if (iMChatMenuViewModelIV != null && (mutableLiveDataZk1 = iMChatMenuViewModelIV.Zk1()) != null && (value = mutableLiveDataZk1.getValue()) != null) {
            listLIZ = value.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ != null && !listLIZ.isEmpty()) {
            FragmentManager fragmentManager = ((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).getFragmentManager();
            if (fragmentManager == null || (iMChatMenuPreviewFragment = fragmentManager.findFragmentByTag("IMChatMenuPreviewFragment")) == null || !iMChatMenuPreviewFragment.isAdded()) {
                iMChatMenuPreviewFragment = new IMChatMenuPreviewFragment();
            }
            FragmentManager fragmentManager2 = ((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).getFragmentManager();
            if (fragmentManager2 != null && (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.hide((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0);
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, 0, 0, R.anim.__res_0x7f0101b8);
                fragmentTransactionBeginTransaction.replace(((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).f10545m, iMChatMenuPreviewFragment, "IMChatMenuPreviewFragment");
                fragmentTransactionBeginTransaction.addToBackStack("IMChatMenuPreviewFragment");
                fragmentTransactionBeginTransaction.commit();
            }
            IMChatMenuViewModel iMChatMenuViewModelIV2 = ((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).IV();
            if (iMChatMenuViewModelIV2 != null) {
                ((LiveData) iMChatMenuViewModelIV2.h.getValue()).setValue(Integer.valueOf(FragmentType.PREVIEW.getTpye()));
            }
        } else {
            C1745020vOz.LJIIIIZZ(((IMChatMenuMainFragment) aCListenerS71S0100000_34.l0).getContext(), "请先添加菜单", 0, 12);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.menusettingpage.IMChatMenuMainFragment$initClickListener$1", "com_ss_android_ugc_aweme_im_business_menusettingpage_IMChatMenuMainFragment$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$29(Y.ACListenerS71S0100000_34 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l0
            X.0uuw r0 = (X.C1726390uuw) r0
            X.0uuv r0 = r0.b
            r3 = 0
            if (r0 == 0) goto L33
            X.0uuu r0 = r0.LIZ()
            if (r0 == 0) goto L33
            java.lang.Integer r2 = r0.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuBarAuditStatus r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuBarAuditStatus.AUDITING
            int r1 = r0.getStatus()
            if (r2 == 0) goto L33
            int r0 = r2.intValue()
            if (r0 != r1) goto L33
            java.lang.Object r0 = r4.l0
            X.0uuw r0 = (X.C1726390uuw) r0
            android.view.View r0 = r0.itemView
            android.content.Context r2 = r0.getContext()
            java.lang.String r1 = "审核中暂不支持编辑"
            r0 = 12
            X.C1745020vOz.LJIIIIZZ(r2, r1, r3, r0)
            goto L81
        L33:
            java.lang.Object r0 = r4.l0
            X.0uuw r0 = (X.C1726390uuw) r0
            X.0uv1 r3 = r0.c
            X.0uuv r0 = r0.b
            r2 = -1
            if (r0 == 0) goto L7f
            int r1 = r0.LJIIIZ
            int r2 = r0.LJIIJ
            java.lang.String r0 = r0.LJI()
            if (r0 != 0) goto L4a
        L48:
            java.lang.String r0 = ""
        L4a:
            r3.LIZ(r1, r2, r0)
            java.lang.Object r0 = r4.l0
            X.0uuw r0 = (X.C1726390uuw) r0
            X.0uuv r0 = r0.b
            if (r0 == 0) goto L7c
            java.lang.Integer r2 = r0.LJIIIIZZ
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType.SHOW_MENU
            int r1 = r0.getType()
            if (r2 == 0) goto L7c
            int r0 = r2.intValue()
            if (r0 != r1) goto L7c
            java.lang.String r2 = "first"
        L67:
            X.0LpS r1 = X.C1866710yZG.LIZLLL()
            X.0y7D r1 = (X.C1849320y7D) r1
            java.lang.String r0 = "menu_level"
            r1.LJJIFFI(r0, r2)
            java.util.Map r1 = r1.builder()
            java.lang.String r0 = "delete_private_chat_menu"
            X.C1866710yZG.LJFF(r0, r1)
            goto L81
        L7c:
            java.lang.String r2 = "second"
            goto L67
        L7f:
            r1 = -1
            goto L48
        L81:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto Ldc
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto Ldc
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld0
            r2.<init>()     // Catch: java.lang.Exception -> Ld0
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld0
            r2.append(r0)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> Ld0
            r2.append(r0)     // Catch: java.lang.Exception -> Ld0
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld0
            if (r5 == 0) goto Lb3
            goto Lb5
        Lb3:
            r0 = 0
            goto Lbd
        Lb5:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld0
        Lbd:
            r2.append(r0)     // Catch: java.lang.Exception -> Ld0
            r2.append(r1)     // Catch: java.lang.Exception -> Ld0
            r2.append(r3)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld0
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld0
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld0
            return
        Ld0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.menusettingpage.vie.MenuItemViewHolder$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_menusettingpage_viewholder_MenuItemViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$29(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    public static void LIZ$30(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName = null;
        FormatHalfTitleUI.panelAnimation$default((FormatHalfTitleUI) aCListenerS71S0100000_34.l0, 0.0f, 1, null);
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_expand";
        chatRoomEvent.LIZIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("refer", "button"), TuplesKt.to("mode", "half"), TuplesKt.to("type", ChatRoomEnterType.TypeFormatSingle.getValue()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(chatRoomEvent.getEvent());
        IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb));
        EventBusWrapper.post(chatRoomEvent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.tit1.FormatHalfTitleUI$onViewCreated$1$1$1", "com_ss_android_ugc_aweme_im_format_rips_title_FormatHalfTitleUI$onViewCreated$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    public static void LIZ$31(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        FormatChatMode formatChatMode;
        aCListenerS71S0100000_34.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1708070uRO c1708070uRO = (C1708070uRO) ((FormatTitleModeSwitchUI) aCListenerS71S0100000_34.l0).getLogic().getState();
            if (c1708070uRO != null) {
                formatChatMode = c1708070uRO.a;
            } else {
                formatChatMode = null;
            }
            FormatChatMode formatChatMode2 = FormatChatMode.TEXT;
            if (formatChatMode == formatChatMode2) {
                ((FormatTitleModeSwitchLogic) ((FormatTitleModeSwitchUI) aCListenerS71S0100000_34.l0).getLogic()).switchChatMode(FormatChatMode.VOICE);
            } else {
                ((FormatTitleModeSwitchLogic) ((FormatTitleModeSwitchUI) aCListenerS71S0100000_34.l0).getLogic()).switchChatMode(formatChatMode2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.tit1.modeswitch.FormatTitleModeSwitchUI$onViewCreated$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_format_rips_title_modeswitch_FormatTitleModeSwitchUI$onViewCreated$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String formatEnterFrom;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        C1706460uOn c1706460uOn = (C1706460uOn) aCListenerS71S0100000_34.l0;
        Message message = c1706460uOn.h;
        String simpleName = null;
        if (message != null) {
            SessionInfo sessionInfo = c1706460uOn.g;
            if (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                formatEnterFrom = "chat";
            }
            new C1711390uWk(sessionInfo, "click", formatEnterFrom, "message_tool_bar").report();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RipsScene ripsScene = RipsScene.ChatRoom;
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
            if (listLogicApi != null) {
                listLogicApi.handleMsgSelected(true, message);
            }
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context2, ChatRoomStateServiceLogic.class, ripsScene);
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "msg_publish", "message_btn");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatAIMsgLikeView$init$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAIMsgLikeView$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String formatEnterFrom;
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        Message message = ((C1706450uOm) aCListenerS71S0100000_34.l0).f;
        String simpleName = null;
        if (message != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RipsScene ripsScene = RipsScene.ChatRoom;
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
            if (listLogicApi != null) {
                listLogicApi.handleMsgSelected(true, message);
            }
            SessionInfo sessionInfoLJIIIIZZ = ((C1706450uOm) aCListenerS71S0100000_34.l0).LJIIIIZZ();
            SessionInfo sessionInfoLJIIIIZZ2 = ((C1706450uOm) aCListenerS71S0100000_34.l0).LJIIIIZZ();
            if (!(sessionInfoLJIIIIZZ2 instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfoLJIIIIZZ2) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                formatEnterFrom = "chat";
            }
            new C1711390uWk(sessionInfoLJIIIIZZ, "click", formatEnterFrom, "message_tool_bar").report();
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context2, ChatRoomStateServiceLogic.class, ripsScene);
            if (chatRoomStateServiceLogic != null) {
                chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "msg_publish", "message_btn");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatAiLikeComponent$onInitView$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAiLikeComponent$onInitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        IMVideoPlayViewHolder iMVideoPlayViewHolder = (IMVideoPlayViewHolder) aCListenerS71S0100000_34.l0;
        if (iMVideoPlayViewHolder.i2().LJIIIZ()) {
            iMVideoPlayViewHolder.i2().LJIIJ();
        } else {
            iMVideoPlayViewHolder.i2().LJIIJJI();
            C1733910v74 c1733910v74 = C1733910v74.a;
            String str = iMVideoPlayViewHolder.i;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1733910v74.getClass();
            C1733910v74.LJFF(jCurrentTimeMillis, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.eco1.IMVideoPlayViewHolder$initClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_ecommerce_IMVideoPlayViewHolder$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        IMGameShareInviteContent iMGameShareInviteContent;
        C2248421Csf c2248421Csf = (C2248421Csf) aCListenerS71S0100000_34.l0;
        BaseContent baseContent = c2248421Csf.C1;
        String simpleName = null;
        if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
            if (iMGameShareInviteContent.getRoomStatus() == IMGameShareInviteContent.RoomStatus.INVALID.getValue()) {
                String localExtValue = c2248421Csf.Z2().getLocalExtValue("l:game_toast_info");
                if (!TextUtils.isEmpty(localExtValue)) {
                    DmtToast.makeNeutralToast(c2248421Csf.itemView.getContext(), localExtValue).show();
                }
                c2248421Csf.o4(IMGameShareInviteContent.JumpGameResult.INTERCEPT.getValue());
            } else {
                List<String> list = OpenPlatformSchemaUtils.LIZ;
                Context context = c2248421Csf.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                c2248421Csf.X4 = OpenPlatformSchemaUtils.LIZ((Activity) context, iMGameShareInviteContent).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(c2248421Csf, 803), 92));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.gam34.bas1.GameShareInviteViewHolder$obtainClickHandle$1", "com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_basic_GameShareInviteViewHolder$obtainClickHandle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) throws NumberFormatException {
        String conversationId;
        long j;
        String str;
        final C1708430uRy c1708430uRyZV = ((FansGroupBadMembersManageFragmentOld) aCListenerS71S0100000_34.l0).zV();
        final Conversation conversation = ((FansGroupBadMembersManageFragmentOld) aCListenerS71S0100000_34.l0).j;
        c1708430uRyZV.getClass();
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        List<C1708440uRz> value = c1708430uRyZV.e.getValue();
        if (value != null) {
            for (C1708440uRz c1708440uRz : value) {
                if (c1708440uRz != null) {
                    if (c1708440uRz.LJII) {
                        arrayList.add(c1708440uRz);
                    } else {
                        arrayList2.add(c1708440uRz);
                    }
                }
            }
        }
        c1708430uRyZV.a.setValue(Boolean.TRUE);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String simpleName = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1708440uRz c1708440uRz2 = (C1708440uRz) it.next();
            if (c1708440uRz2 != null && (str = c1708440uRz2.LIZ) != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            arrayList3.add(Long.valueOf(j));
        }
        GroupMemberManager.LJJIFFI(conversationId, arrayList3, null, new IRequestListener<List<? extends Member>>() { // from class: X.0uRx
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C0FEA.LIZ(R.string.__res_0x7f11452c), 0, 12);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Member> list) {
                String str2;
                List<? extends Member> list2 = list;
                c1708430uRyZV.a.setValue(Boolean.FALSE);
                Integer value2 = c1708430uRyZV.c.getValue();
                if (value2 != null && list2 != null) {
                    if (value2.intValue() == 1) {
                        str2 = "bad_user";
                    } else {
                        str2 = "non_active_user";
                    }
                    int size = list2.size();
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("clean_type", str2);
                    c1849320y7D.LJIL(size, "clean_cnt");
                    C1866710yZG.LJFF("group_one_click_clean", c1849320y7D.builder());
                }
                C1708430uRy c1708430uRy = c1708430uRyZV;
                Conversation conversation2 = conversation;
                c1708430uRy.getClass();
                if (conversation2 != null && list2 != null && !list2.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        sb.append(((Member) it2.next()).getUid());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    String string = sb.toString();
                    if (string != null && string.length() != 0) {
                        String strSubstring = string.substring(0, string.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strLJJJJZ = ConversationExtKt.LJJJJZ(conversation2);
                        String strLIZ = C0FQE.LIZ();
                        strLIZ.toString();
                        boolean zEquals = TextUtils.equals(strLJJJJZ, strLIZ);
                        String strLIZ2 = C0FQE.LIZ();
                        strLIZ2.toString();
                        new C1854550yFe();
                        C1854550yFe.LJJJ(conversation2.getConversationId(), strSubstring, "group_manage_member", zEquals, strLIZ2, false);
                    }
                }
                Integer value3 = c1708430uRyZV.c.getValue();
                if (value3 != null && value3.intValue() == 1) {
                    ((ArrayList) c1708430uRyZV.j).clear();
                    ((ArrayList) c1708430uRyZV.j).addAll(arrayList2);
                    C1708430uRy c1708430uRy2 = c1708430uRyZV;
                    c1708430uRy2.l = 0;
                    c1708430uRy2.e.setValue(c1708430uRy2.j);
                    C1708430uRy c1708430uRy3 = c1708430uRyZV;
                    c1708430uRy3.f.setValue(Integer.valueOf(c1708430uRy3.l));
                } else {
                    ((ArrayList) c1708430uRyZV.i).clear();
                    ((ArrayList) c1708430uRyZV.i).addAll(arrayList2);
                    C1708430uRy c1708430uRy4 = c1708430uRyZV;
                    c1708430uRy4.k = 0;
                    c1708430uRy4.e.setValue(c1708430uRy4.i);
                    C1708430uRy c1708430uRy5 = c1708430uRyZV;
                    c1708430uRy5.f.setValue(Integer.valueOf(c1708430uRy5.k));
                }
                if (arrayList2.size() == 0) {
                    c1708430uRyZV.g.setValue(Boolean.TRUE);
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.FansGroupBadMembersManageFragmentOld$initClickListener$2", "com_ss_android_ugc_aweme_im_sdk_detail_FansGroupBadMembersManageFragmentOld$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        List<Emoji> list;
        aCListenerS71S0100000_34.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        C1741590vJS c1741590vJS = (C1741590vJS) aCListenerS71S0100000_34.l0;
        if (c1741590vJS.b || ((list = c1741590vJS.d) != null && ((ArrayList) list).size() >= SelfEmojiPageLoadSetting.LIZ().LIZ())) {
            if (((C1741590vJS) aCListenerS71S0100000_34.l0).b) {
                C1745020vOz.LIZIZ(view.getContext(), R.string.__res_0x7f113fdb, 1, 8);
            } else {
                c1849320y7DLJI.LJJIFFI("is_upper_limit", ProfileManager.VERSION);
                C1745020vOz.LIZIZ(view.getContext(), R.string.__res_0x7f1143b7, 1, 8);
            }
            EmojiBusinessMobHelper.LJJIIJ();
        } else {
            c1849320y7DLJI.LJJIFFI("is_upper_limit", "0");
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, "chat");
            map.put("enter_from", "chat");
            map.put("enter_method", "click_plus");
            String str = ((C1741590vJS) aCListenerS71S0100000_34.l0).h;
            if (str != null && !str.isEmpty()) {
                map.put("conversation_id", ((C1741590vJS) aCListenerS71S0100000_34.l0).h);
            }
            IIMInternalService.CC.get().getEmojiService().LIZLLL((Activity) view.getContext(), map);
        }
        platformAbility.getMobEvent().onEventV3("favorite_emoji_add", c1849320y7DLJI.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS71S0100000_34.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.man.SelfEmojiAdapter$2", "com_ss_android_ugc_aweme_emoji_manager_SelfEmojiAdapter$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String chatType;
        String convId;
        EmojiExtParams emojiExtParams;
        EmojiExtParams emojiExtParams2;
        aCListenerS71S0100000_34.getClass();
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("manage_store_emoji");
        EmojiStoreActivity emojiStoreActivity = (EmojiStoreActivity) aCListenerS71S0100000_34.l0;
        int i = emojiStoreActivity.b;
        EmojiChooseParams emojiChooseParams = emojiStoreActivity.h;
        String simpleName = null;
        if (emojiChooseParams != null && (emojiExtParams2 = emojiChooseParams.extParams) != null) {
            chatType = emojiExtParams2.getChatType();
        } else {
            chatType = null;
        }
        EmojiChooseParams emojiChooseParams2 = ((EmojiStoreActivity) aCListenerS71S0100000_34.l0).h;
        if (emojiChooseParams2 != null && (emojiExtParams = emojiChooseParams2.extParams) != null) {
            convId = emojiExtParams.getConvId();
        } else {
            convId = null;
        }
        C1742570vL2.LJ("enter_mine_emoji_perf");
        Intent intent = new Intent(emojiStoreActivity, (Class<?>) MineEmojiActivity.class);
        intent.putExtra("call_type", i);
        intent.putExtra("chat_type", chatType);
        intent.putExtra("conversation_id", convId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(emojiStoreActivity, intent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.sto.EmojiStoreActivity$onCreate$3", "com_ss_android_ugc_aweme_emoji_store_store_EmojiStoreActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName = null;
        GroupAtApi groupAtApi = (GroupAtApi) ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).getRipsContext().LJI().LJ(GroupAtApi.class, null);
        if (groupAtApi != null && groupAtApi.isShowing()) {
            groupAtApi.dismiss(true);
        } else {
            ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).hideImeAndDismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.ReplyKeyboardDialogFragment$initView$6", "com_ss_android_ugc_aweme_im_business_awemereplypage_ReplyKeyboardDialogFragment$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String convId;
        Long convShortId;
        C1737330vCa c1737330vCa = (C1737330vCa) aCListenerS71S0100000_34.l0;
        EmojiExtParams emojiExtParams = c1737330vCa.a.extParams;
        String simpleName = null;
        if (emojiExtParams != null) {
            convId = emojiExtParams.getConvId();
        } else {
            convId = null;
        }
        EmojiExtParams emojiExtParams2 = ((C1737330vCa) aCListenerS71S0100000_34.l0).a.extParams;
        if (emojiExtParams2 != null) {
            convShortId = emojiExtParams2.getConvShortId();
        } else {
            convShortId = null;
        }
        if (convShortId == null) {
            IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "openElfEmojiAddDialog: params error!");
        }
        IIMInternalService.Companion.getClass();
        String strLJLLL = C1844710xzm.LIZ().getExperimentService().LJLLL();
        if (strLJLLL != null && strLJLLL.length() != 0) {
            String string = Uri.parse(strLJLLL).buildUpon().appendQueryParameter("conversation_short_id", String.valueOf(convShortId)).appendQueryParameter("conversation_id", convId).appendQueryParameter("user_id", PlatformAbility.LIZIZ.getAccount().getCurUser().getUid()).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url = ");
            sb.append(string);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            SmartRouter.buildRoute(c1737330vCa.itemView.getContext(), string).open();
        } else {
            IMModuleTag iMModuleTag2 = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jump error, source:");
            sb2.append("emoji_panel");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.elf.ElfEmojiTitleHandleTitleVH$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_elf_ElfEmojiTitleHandleTitleVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$10(Y.ACListenerS71S0100000_34 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$10(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    public static void LIZ$15(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String str;
        long jLongValue;
        String imprId;
        Function2<? super View, ? super Integer, Unit> function2 = ((C1730820v25) aCListenerS71S0100000_34.l0).c;
        if (function2 != null) {
            Intrinsics.checkNotNull(view);
            function2.invoke(view, Integer.valueOf(((C1730820v25) aCListenerS71S0100000_34.l0).getAdapterPosition()));
        }
        C1730820v25 c1730820v25 = (C1730820v25) aCListenerS71S0100000_34.l0;
        Emoji emoji = c1730820v25.b;
        int adapterPosition = c1730820v25.getAdapterPosition();
        String simpleName = null;
        if (emoji != null) {
            String str2 = "";
            if (!ABIMEmojiMobOpt.LIZ() && !ABIMSendMessageResponseMobRefactor.LIZ()) {
                str = c1730820v25.d.get("emoji_from");
                if (str == null) {
                    str = "";
                }
            } else {
                str = "greet";
            }
            C1739040vFL c1739040vFL = new C1739040vFL();
            c1739040vFL.LIZ.LJIIJ = c1730820v25.d.get("chat_type");
            c1739040vFL.LIZ.LJJIFFI = str;
            String str3 = c1730820v25.d.get("enter_from");
            if (str3 != null) {
                str2 = str3;
            }
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LIZ = str2;
            c1739000vFH.LJIILLIIL = "chat";
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
            Long l = c1730820v25.e;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LJIIJJI = jLongValue;
            c1739000vFH2.LJIIIIZZ = c1730820v25.f;
            c1739040vFL.LIZ.LJJIII = c1730820v25.d.get("relation_tag");
            LogPbBean logPb = emoji.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            c1739040vFL.LIZ.LJJII = imprId;
            String str4 = c1730820v25.d.get("enter_method");
            C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
            c1739000vFH3.LIZLLL = str4;
            int stickerType = emoji.getStickerType();
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LIZLLL = emoji;
            EmojiBusinessMobHelper.LJIIIZ(stickerType, c1739000vFH3, baseEmoji, adapterPosition);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gre2.GreetEmojiViewHolder$1", "com_ss_android_ugc_aweme_im_business_chat_feature_emojihorizontal_greeting_GreetEmojiViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String enterFrom;
        String chatType;
        String convId;
        long jLongValue;
        Long toUserId;
        List<Emoji> listLIZ;
        boolean zLIZLLL;
        AbstractC1740950vIQ abstractC1740950vIQ = ((C1739780vGX) aCListenerS71S0100000_34.l0).z.LIZIZ;
        if (abstractC1740950vIQ != null && (listLIZ = abstractC1740950vIQ.LIZ()) != null) {
            List listLIZ2 = C1739950vGo.LIZ(listLIZ);
            C1739780vGX c1739780vGX = (C1739780vGX) aCListenerS71S0100000_34.l0;
            if (c1739780vGX.z instanceof SelfPageVM) {
                ArrayList arrayList = new ArrayList();
                SelfPageVM selfPageVM = (SelfPageVM) c1739780vGX.z;
                if (selfPageVM.LJIILIIL) {
                    arrayList.add(selfPageVM.LJIILLIIL());
                }
                Iterator it = ((ArrayList) listLIZ2).iterator();
                while (it.hasNext()) {
                    ((BaseEmoji) it.next()).LJIIIIZZ = "click_favorite_emoji_panel";
                }
                if (ABIMDanmuEmojiEntranceFixSetting.LIZ()) {
                    zLIZLLL = c1739780vGX.y.showDanmuEmojiEntrance;
                } else {
                    zLIZLLL = ((SelfPageVM) c1739780vGX.z).LJIIL.LIZLLL();
                }
                if (zLIZLLL && !c1739780vGX.y.isLandscape) {
                    arrayList.add(((SelfPageVM) c1739780vGX.z).LJIIZILJ());
                }
                arrayList.addAll(listLIZ2);
                c1739780vGX.z.LJFF.setValue(new C1739970vGq(C1740530vHk.LIZ, arrayList));
            }
        }
        C1739780vGX c1739780vGX2 = (C1739780vGX) aCListenerS71S0100000_34.l0;
        c1739780vGX2.F = false;
        String simpleName = null;
        if (c1739780vGX2.y.isIMScene()) {
            if (c1739780vGX2.y.isIMHalfScreen) {
                enterFrom = "chat_half";
            } else {
                enterFrom = "chat";
            }
        } else {
            EmojiExtParams emojiExtParams = c1739780vGX2.y.extParams;
            if (emojiExtParams != null) {
                enterFrom = emojiExtParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        c1739040vFL.LIZ.LIZ = enterFrom;
        EmojiExtParams emojiExtParams2 = c1739780vGX2.y.extParams;
        if (emojiExtParams2 != null) {
            chatType = emojiExtParams2.getChatType();
        } else {
            chatType = null;
        }
        c1739040vFL.LIZ.LJIIJ = chatType;
        EmojiExtParams emojiExtParams3 = c1739780vGX2.y.extParams;
        if (emojiExtParams3 != null) {
            convId = emojiExtParams3.getConvId();
        } else {
            convId = null;
        }
        c1739040vFL.LIZ.LJIIIIZZ = convId;
        EmojiExtParams emojiExtParams4 = c1739780vGX2.y.extParams;
        if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null) {
            jLongValue = toUserId.longValue();
        } else {
            jLongValue = 0;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJIIJJI = jLongValue;
        c1739000vFH.LJJIIJZLJL.put("action_type", "close");
        AbstractC1739910vGk abstractC1739910vGk = c1739780vGX2.z;
        Intrinsics.checkNotNull(abstractC1739910vGk, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM");
        ((SelfPageVM) abstractC1739910vGk).LJIILJJIL = false;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIIL(c1739000vFH);
        ((C1739780vGX) aCListenerS71S0100000_34.l0).getClass();
        C1739920vGl.LIZ().LIZ.edit().putLong("key_last_close_self_emoji_recommend_emoji_view_time", System.currentTimeMillis()).apply();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.self.SelfPageAdapter$getCloseIvClickListener$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_self_SelfPageAdapter$getCloseIvClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        boolean z;
        SayHelloContent sayHelloContent;
        String string;
        String conversationId;
        List<Emoji> emojiList;
        String conversationId2;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Message message = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage;
        if (message != null && message.getMsgType() == 1010) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(((GreetMessageCellUI) aCListenerS71S0100000_34.l0).getItemView().getContext());
            if (strangeGreetEmojiViewModelLIZ != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
                mutableLiveDataYk1.setValue(Boolean.FALSE);
            }
        } else {
            Message message2 = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage;
            if (message2 != null && message2.getMsgType() == 9997) {
                Message message3 = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage;
                if (message3 != null) {
                    conversationId2 = message3.getConversationId();
                } else {
                    conversationId2 = null;
                }
                long jLJ = C1754620veT.LJ(conversationId2);
                new C1854550yFe();
                String strValueOf = String.valueOf(jLJ);
                HashMap map = new HashMap();
                map.put("to_user_id", strValueOf);
                C1866710yZG.LJFF("birthday_gif_close", map);
                ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).deleteCurrentMessage();
            } else {
                Message message4 = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage;
                if (message4 != null && message4.getMsgType() == 1011) {
                    ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).deleteCurrentMessage();
                } else {
                    GreetMessageCellUI greetMessageCellUI = (GreetMessageCellUI) aCListenerS71S0100000_34.l0;
                    SayHelloContent sayHelloContent2 = greetMessageCellUI.currentContent;
                    if (sayHelloContent2 != null) {
                        new C1854550yFe();
                        Long l = greetMessageCellUI.uid;
                        if (l == null || (string = l.toString()) == null) {
                            string = "";
                        }
                        Message message5 = greetMessageCellUI.currentMessage;
                        if (message5 != null) {
                            conversationId = message5.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        Message message6 = greetMessageCellUI.currentMessage;
                        if (message6 != null) {
                            emojiList = sayHelloContent2.getEmojiList(message6);
                        } else {
                            emojiList = null;
                        }
                        C1854550yFe.LLILII(string, conversationId, emojiList, true, new HashMap());
                    }
                    C1736770vBg.LIZIZ(((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage);
                    Message message7 = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentMessage;
                    if (message7 != null && message7.getMsgType() == 1002 && (sayHelloContent = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentContent) != null && sayHelloContent.getType() == 100202) {
                        EventBusWrapper.post(new C1703330uJk(((GreetMessageCellUI) aCListenerS71S0100000_34.l0).sessionInfo));
                    } else {
                        SayHelloContent sayHelloContent3 = ((GreetMessageCellUI) aCListenerS71S0100000_34.l0).currentContent;
                        if (sayHelloContent3 != null && sayHelloContent3.getType() == 100203) {
                            C1754050vdY.LJ().LJJLIL(true);
                            C1754050vdY.LJ().LJZI();
                            EventBusWrapper.post(new C1703320uJj(((GreetMessageCellUI) aCListenerS71S0100000_34.l0).sessionInfo));
                        }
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
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.greetmessage.GreetMessageCellUI$onSetClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_greetmessage_GreetMessageCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$23(Y.ACListenerS71S0100000_34 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$23(Y.ACListenerS71S0100000_34, android.view.View):void");
    }

    public static void LIZ$26(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        SayHelloContent sayHelloContent;
        BaseContent baseContent;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        String simpleName = null;
        if (((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2().getMsgType() == 1010) {
            StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(((C1712830uZ4) aCListenerS71S0100000_34.l0).itemView.getContext());
            if (strangeGreetEmojiViewModelLIZ != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
                mutableLiveDataYk1.setValue(Boolean.FALSE);
            }
        } else if (((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2().getMsgType() == 9997) {
            long jLJ = C1754620veT.LJ(((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2().getConversationId());
            new C1854550yFe();
            String strValueOf = String.valueOf(jLJ);
            HashMap map = new HashMap();
            map.put("to_user_id", strValueOf);
            C1866710yZG.LJFF("birthday_gif_close", map);
            C1712830uZ4 c1712830uZ4 = (C1712830uZ4) aCListenerS71S0100000_34.l0;
            c1712830uZ4.getClass();
            EventBusWrapper.post(new C503600JiF(c1712830uZ4.Z2()));
        } else if (((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2().getMsgType() == 1011) {
            C1712830uZ4 c1712830uZ42 = (C1712830uZ4) aCListenerS71S0100000_34.l0;
            c1712830uZ42.getClass();
            EventBusWrapper.post(new C503600JiF(c1712830uZ42.Z2()));
        } else {
            C1712830uZ4 c1712830uZ43 = (C1712830uZ4) aCListenerS71S0100000_34.l0;
            BaseContent baseContent2 = c1712830uZ43.C1;
            if (baseContent2 instanceof SayHelloContent) {
                sayHelloContent = (SayHelloContent) baseContent2;
            } else {
                sayHelloContent = null;
            }
            if (sayHelloContent != null) {
                new C1854550yFe();
                C1854550yFe.LLILII(c1712830uZ43.Z, c1712830uZ43.Z2().getConversationId(), sayHelloContent.getEmojiList(c1712830uZ43.Z2()), true, new HashMap());
            }
            C1736770vBg.LIZIZ(((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2());
            if (((C1712830uZ4) aCListenerS71S0100000_34.l0).Z2().getMsgType() == 1002 && (baseContent = ((C1712830uZ4) aCListenerS71S0100000_34.l0).C1) != null && baseContent.getType() == 100202) {
                EventBusWrapper.post(new C1703330uJk(((C1712830uZ4) aCListenerS71S0100000_34.l0).n4));
            } else {
                BaseContent baseContent3 = ((C1712830uZ4) aCListenerS71S0100000_34.l0).C1;
                if (baseContent3 != null && baseContent3.getType() == 100203) {
                    C1754050vdY.LJ().LJJLIL(true);
                    C1754050vdY.LJ().LJZI();
                    EventBusWrapper.post(new C1703320uJj(((C1712830uZ4) aCListenerS71S0100000_34.l0).n4));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.GreetMessageViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_group_GreetMessageViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String str;
        String awemeId;
        String commentId;
        String groupId;
        String convId;
        String searchParams;
        String fromPage;
        String enterFrom;
        SmallEmoticonHolder smallEmoticonHolder = (SmallEmoticonHolder) aCListenerS71S0100000_34.l0;
        BaseEmoji baseEmoji = smallEmoticonHolder.c;
        String simpleName = null;
        if (baseEmoji != null) {
            if (baseEmoji.LIZ == R.drawable.__res_0x7f081c0a) {
                smallEmoticonHolder.a.LIZ.LIZJ.onKeyCode(67);
            } else if (!TextUtils.isEmpty(baseEmoji.getText())) {
                SmallPageVM smallPageVM = smallEmoticonHolder.a;
                smallPageVM.getClass();
                String text = baseEmoji.getText();
                if (!TextUtils.isEmpty(text)) {
                    MutableStateFlow<List<String>> mutableStateFlow = RecentSmallEmojiRepo.LIZ;
                    Intrinsics.checkNotNull(text);
                    RecentSmallEmojiRepo.LIZIZ(text);
                    smallPageVM.LIZ.LIZJ.inputEmoji(text, 1);
                    if (smallPageVM.LIZJ.getCallerType() == 0) {
                        int i = baseEmoji.LJIIJ;
                        if (i == 2) {
                            smallPageVM.LIZ.LIZJ.inputEmojiClick(text, "recent");
                        } else if (i == 4) {
                            smallPageVM.LIZ.LIZJ.inputEmojiClick(text, "all");
                        }
                    }
                }
                if (((Boolean) ImAnimateEmojiDiskOpt.LIZJ.getValue()).booleanValue()) {
                    SmallPageVM smallPageVM2 = smallEmoticonHolder.a;
                    String text2 = baseEmoji.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    smallPageVM2.LJIIZILJ(text2);
                }
            }
            if (smallEmoticonHolder.a.LIZ.LIZIZ.getCallerType() == 0) {
                str = "chat_half";
            } else {
                str = "chat";
            }
            EmojiExtParams emojiExtParams = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams != null && (enterFrom = emojiExtParams.getEnterFrom()) != null) {
                str = enterFrom;
            }
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            String strLJI = EmojiBusinessMobHelper.LJI(smallEmoticonHolder.a.LIZ.LIZIZ);
            C1739040vFL c1739040vFL = new C1739040vFL();
            c1739040vFL.LIZ.LIZ = str;
            c1739040vFL.LIZ("system");
            EmojiExtParams emojiExtParams2 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams2 != null) {
                awemeId = emojiExtParams2.getAwemeId();
            } else {
                awemeId = null;
            }
            c1739040vFL.LIZ.LJFF = awemeId;
            EmojiExtParams emojiExtParams3 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams3 != null) {
                commentId = emojiExtParams3.getCommentId();
            } else {
                commentId = null;
            }
            c1739040vFL.LIZ.LJI = commentId;
            EmojiExtParams emojiExtParams4 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams4 != null) {
                groupId = emojiExtParams4.getGroupId();
            } else {
                groupId = null;
            }
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LJII = groupId;
            c1739000vFH.LJIILLIIL = strLJI;
            c1739000vFH.LJJI = true;
            smallEmoticonHolder.a.LIZ.LIZIZ.getCallerType();
            c1739040vFL.LIZ.getClass();
            EmojiExtParams emojiExtParams5 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams5 != null) {
                convId = emojiExtParams5.getConvId();
            } else {
                convId = null;
            }
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LJIIIIZZ = convId;
            c1739000vFH2.LJJIIJ = "system_provider";
            EmojiExtParams emojiExtParams6 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams6 != null) {
                searchParams = emojiExtParams6.getSearchParams();
            } else {
                searchParams = null;
            }
            c1739040vFL.LIZ.LJIJJLI = searchParams;
            EmojiExtParams emojiExtParams7 = smallEmoticonHolder.a.LIZ.LIZIZ.extParams;
            if (emojiExtParams7 != null) {
                fromPage = emojiExtParams7.getFromPage();
            } else {
                fromPage = null;
            }
            C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
            c1739000vFH3.LJJ = fromPage;
            c1739000vFH3.LIZLLL = baseEmoji.LJIIIIZZ;
            smallEmoticonHolder.a.getClass();
            C1739000vFH mobParams = c1739040vFL.LIZ;
            int i2 = smallEmoticonHolder.d;
            Intrinsics.checkNotNullParameter(mobParams, "mobParams");
            EmojiBusinessMobHelper.LJIIIZ(1, mobParams, baseEmoji, i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.small.SmallEmoticonHolder$bindClickEvent$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_small_SmallEmoticonHolder$bindClickEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) throws JSONException {
        String simpleName;
        String itemId;
        C1732780v5F c1732780v5F;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfo;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int conversationType;
        String conversationId;
        aCListenerS71S0100000_34.getClass();
        String str2 = "";
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ShareAwemeContent shareAwemeContent = ((C1732780v5F) aCListenerS71S0100000_34.l0).k;
            if (shareAwemeContent != null && (itemId = shareAwemeContent.getItemId()) != null && (anchorCommerceInfo = (c1732780v5F = (C1732780v5F) aCListenerS71S0100000_34.l0).l) != null && (str = anchorCommerceInfo.productId) != null) {
                ShareAwemeContent shareAwemeContent2 = c1732780v5F.f3709m;
                Message message = c1732780v5F.j;
                Intrinsics.checkNotNull(message);
                Bundle bundleLIZ = C1732570v4u.LIZ(message, shareAwemeContent2);
                if (bundleLIZ == null) {
                    bundleLIZ = new Bundle();
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ecom_entrance_form", "chat_video_product_cart_tag");
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.v.ShareAwemeBottomCommerceViewStub$initEvent$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_view_ShareAwemeBottomCommerceViewStub$initEvent$$inlined$setNoDoubleClickListener$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                bundleLIZ.putString("open_product_id", str);
                bundleLIZ.putString("tracker", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1732780v5F c1732780v5F2 = (C1732780v5F) aCListenerS71S0100000_34.l0;
                C1732570v4u.LIZJ(view, itemId, c1732780v5F2.j, c1732780v5F2.n, c1732780v5F2.o, c1732780v5F2.p, bundleLIZ, null);
                C1732780v5F c1732780v5F3 = (C1732780v5F) aCListenerS71S0100000_34.l0;
                c1732780v5F3.getClass();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getShopping().LJIJJLI("product_entrance_click", c1732780v5F3.j, c1732780v5F3.k);
                InterfaceC1849290y7A shopping = platformAbility.getShopping();
                C1732780v5F c1732780v5F4 = (C1732780v5F) aCListenerS71S0100000_34.l0;
                String strLIZIZ = C1732760v5D.LIZIZ(c1732780v5F4.k, c1732780v5F4, c1732780v5F4.j, "product");
                platformAbility.getShopping().LJIJJ();
                Message message2 = ((C1732780v5F) aCListenerS71S0100000_34.l0).j;
                if (message2 != null) {
                    conversationType = message2.getConversationType();
                } else {
                    conversationType = IMEnum.ConversationType.SINGLE_CHAT;
                }
                Message message3 = ((C1732780v5F) aCListenerS71S0100000_34.l0).j;
                if (message3 != null && (conversationId = message3.getConversationId()) != null) {
                    str2 = conversationId;
                }
                shopping.LJI(conversationType, strLIZIZ, UGCMonitor.TYPE_VIDEO, null, str2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.v.ShareAwemeBottomCommerceViewStub$initEvent$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_view_ShareAwemeBottomCommerceViewStub$initEvent$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        String simpleName;
        Resources resource;
        Author author;
        Resources resource2;
        String secUid;
        Resources resource3;
        Author author2;
        ResourceInfo resourceInfo = ((EmojiResourcesDetailActivity) aCListenerS71S0100000_34.l0).g;
        if (resourceInfo != null && (resource = resourceInfo.getResource()) != null && (author = resource.getAuthor()) != null) {
            EmojiResourcesDetailActivity emojiResourcesDetailActivity = (EmojiResourcesDetailActivity) aCListenerS71S0100000_34.l0;
            if (!author.getNotFromAweme()) {
                ResourceInfo resourceInfo2 = emojiResourcesDetailActivity.g;
                if (resourceInfo2 != null && (resource2 = resourceInfo2.getResource()) != null && resource2.getStickerType() == 19) {
                    int size = emojiResourcesDetailActivity.F.size();
                    if (size != 0) {
                        if (size != 1) {
                            String[] authorNameList = (String[]) emojiResourcesDetailActivity.G.toArray(new String[0]);
                            String[] authorUrlList = (String[]) emojiResourcesDetailActivity.H.toArray(new String[0]);
                            String[] authorUidList = (String[]) emojiResourcesDetailActivity.F.toArray(new String[0]);
                            int i = emojiResourcesDetailActivity.c;
                            String str = emojiResourcesDetailActivity.f;
                            Intrinsics.checkNotNullParameter(authorNameList, "authorNameList");
                            Intrinsics.checkNotNullParameter(authorUrlList, "authorUrlList");
                            Intrinsics.checkNotNullParameter(authorUidList, "authorUidList");
                            Intent intent = new Intent(emojiResourcesDetailActivity, (Class<?>) VipEmojiAuthorListActivity.class);
                            intent.putExtra("call_type", i);
                            intent.putExtra("chat_type", str);
                            intent.putExtra("author_name_list", authorNameList);
                            intent.putExtra("author_url_list", authorUrlList);
                            intent.putExtra("author_uid_list", authorUidList);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(emojiResourcesDetailActivity, intent);
                        } else {
                            String str2 = emojiResourcesDetailActivity.F.get(0);
                            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                            EmojiResourcesDetailActivity.Z3(str2);
                        }
                    } else {
                        ResourceInfo resourceInfo3 = emojiResourcesDetailActivity.g;
                        if (resourceInfo3 == null || (resource3 = resourceInfo3.getResource()) == null || (author2 = resource3.getAuthor()) == null || (secUid = author2.getSecUid()) == null) {
                            secUid = "";
                        }
                        EmojiResourcesDetailActivity.Z3(secUid);
                    }
                } else {
                    C1741650vJY.LIZ(emojiResourcesDetailActivity, author, emojiResourcesDetailActivity.c, emojiResourcesDetailActivity.f);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.de.EmojiResourcesDetailActivity$onCreate$4", "com_ss_android_ugc_aweme_emoji_store_detail_EmojiResourcesDetailActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        List list;
        Collection collection;
        C1742510vKw c1742510vKw;
        List<T> list2;
        MineEmojiActivity mineEmojiActivity = (MineEmojiActivity) aCListenerS71S0100000_34.l0;
        String simpleName = null;
        if (mineEmojiActivity.i == 1) {
            C1742510vKw c1742510vKw2 = mineEmojiActivity.h;
            if (c1742510vKw2 != null && (collection = c1742510vKw2.mItems) != null && !collection.isEmpty() && (c1742510vKw = mineEmojiActivity.h) != null && (list2 = c1742510vKw.mItems) != 0 && list2.size() > 2) {
                mineEmojiActivity.i = 2;
                mineEmojiActivity.a4().f.setValue(MineEmojiState.EDIT);
                mineEmojiActivity.Y3().attachToRecyclerView(mineEmojiActivity.Z3());
                mineEmojiActivity.getTitleBar().getBackBtn().setVisibility(8);
                mineEmojiActivity.getTitleBar().getTitleView().setText(mineEmojiActivity.getString(R.string.__res_0x7f112aef));
                mineEmojiActivity.getTitleBar().getEndText().setText(mineEmojiActivity.getString(R.string.__res_0x7f112aed));
                mineEmojiActivity.getTitleBar().getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mineEmojiActivity, R.color.__res_0x7f060156));
            }
        } else {
            mineEmojiActivity.i = 1;
            if (mineEmojiActivity.j) {
                C1742520vKx c1742520vKxA4 = mineEmojiActivity.a4();
                C1742510vKw c1742510vKw3 = mineEmojiActivity.h;
                if (c1742510vKw3 != null) {
                    list = c1742510vKw3.mItems;
                } else {
                    list = null;
                }
                c1742520vKxA4.el1(list);
                mineEmojiActivity.j = false;
            }
            mineEmojiActivity.a4().f.setValue(MineEmojiState.NORMAL);
            mineEmojiActivity.Y3().attachToRecyclerView(null);
            mineEmojiActivity.getTitleBar().getBackBtn().setVisibility(0);
            mineEmojiActivity.getTitleBar().getTitleView().setText(mineEmojiActivity.getString(R.string.__res_0x7f112aeb));
            mineEmojiActivity.getTitleBar().getEndText().setText(mineEmojiActivity.getString(R.string.__res_0x7f112aee));
            mineEmojiActivity.getTitleBar().getEndText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mineEmojiActivity, R.color.TextPrimary));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS71S0100000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.min73.MineEmojiActivity$onCreate$3", "com_ss_android_ugc_aweme_emoji_store_mine_MineEmojiActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0ukV] */
    public static void LIZ$8(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View v) {
        Editable text;
        InterfaceC1718330uhw interfaceC1718330uhw;
        String strLIZIZ;
        aCListenerS71S0100000_34.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C1373505Ja.LIZIZ(v, 500L)) {
            ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).getClass();
            List<C1717130ug0> mentionSpans = null;
            String conversationId = null;
            String conversationId2 = null;
            Editable text2 = null;
            if (Intrinsics.areEqual(v, (Object) null)) {
                C1837460xo5.LIZ(((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).getContext());
                if (IMResourceManager.LJIIIIZZ()) {
                    if (IMResourceManager.LJFF() != null) {
                        EmojiConfig emojiConfigLJFF = IMResourceManager.LJFF();
                        Intrinsics.checkNotNull(emojiConfigLJFF);
                        strLIZIZ = emojiConfigLJFF.LIZIZ();
                    } else {
                        strLIZIZ = "";
                    }
                    new C1854550yFe();
                    SessionInfo sessionInfo = ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).mSessionInfo;
                    if (sessionInfo != null) {
                        conversationId = sessionInfo.getConversationId();
                    }
                    C1854550yFe.LJFF(conversationId, strLIZIZ);
                } else {
                    new C1854550yFe();
                    SessionInfo sessionInfo2 = ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).mSessionInfo;
                    if (sessionInfo2 != null) {
                        conversationId2 = sessionInfo2.getConversationId();
                    }
                    C1854550yFe.LJFF(conversationId2, "heart_old");
                }
                final ReplyKeyboardDialogFragment replyKeyboardDialogFragment = (ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0;
                InputPanelParams inputPanelParams = replyKeyboardDialogFragment.mInputPanelParams;
                if (inputPanelParams != null && (interfaceC1718330uhw = replyKeyboardDialogFragment.lightMsgDelegate) != null && interfaceC1718330uhw.LIZ()) {
                    C1718230uhm.LIZ(inputPanelParams, new InterfaceC1709990uUU() { // from class: X.0ukV
                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Intrinsics.checkNotNullParameter(error, "error");
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message msg) {
                            boolean z;
                            Context context;
                            IMUser iMUser;
                            Context context2;
                            Conversation conversation2;
                            ConversationCoreInfo coreInfo;
                            SessionInfo sessionInfo3;
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            replyKeyboardDialogFragment.hideImeAndDismiss();
                            ReplyInputManager replyInputManager = replyKeyboardDialogFragment.mReplyInputManager;
                            if (replyInputManager != null && (sessionInfo3 = replyInputManager.f10442m) != null && sessionInfo3.isGroupChat()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String displayName = null;
                            if (z) {
                                DmtEditText mEditText = replyKeyboardDialogFragment.getMEditText();
                                if (mEditText != null) {
                                    context2 = mEditText.getContext();
                                } else {
                                    context2 = null;
                                }
                                Context contextLIZJ = C1740710vI2.LIZJ();
                                Object[] objArr = new Object[1];
                                ReplyInputManager replyInputManager2 = replyKeyboardDialogFragment.mReplyInputManager;
                                if (replyInputManager2 != null && (conversation2 = replyInputManager2.p) != null && (coreInfo = conversation2.getCoreInfo()) != null) {
                                    displayName = coreInfo.getName();
                                }
                                objArr[0] = displayName;
                                UIUtils.displayToast(context2, contextLIZJ.getString(R.string.__res_0x7f11489b, objArr));
                                return;
                            }
                            DmtEditText mEditText2 = replyKeyboardDialogFragment.getMEditText();
                            if (mEditText2 != null) {
                                context = mEditText2.getContext();
                            } else {
                                context = null;
                            }
                            Context contextLIZJ2 = C1740710vI2.LIZJ();
                            Object[] objArr2 = new Object[1];
                            ReplyInputManager replyInputManager3 = replyKeyboardDialogFragment.mReplyInputManager;
                            if (replyInputManager3 != null && (iMUser = replyInputManager3.r) != null) {
                                displayName = iMUser.getDisplayName();
                            }
                            objArr2[0] = displayName;
                            UIUtils.displayToast(context, contextLIZJ2.getString(R.string.__res_0x7f11489b, objArr2));
                        }
                    });
                }
            } else {
                ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).getClass();
                if (Intrinsics.areEqual(v, (Object) null)) {
                    ReplyKeyboardDialogFragment replyKeyboardDialogFragment2 = (ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0;
                    DmtEditText mEditText = replyKeyboardDialogFragment2.getMEditText();
                    if (mEditText != null) {
                        text2 = mEditText.getText();
                    }
                    replyKeyboardDialogFragment2.doReplyMsg(String.valueOf(text2));
                } else if (Intrinsics.areEqual(v, ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).mPublishView)) {
                    ReplyKeyboardDialogFragment replyKeyboardDialogFragment3 = (ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0;
                    SearchableEditText mSearchEditText = replyKeyboardDialogFragment3.getMSearchEditText();
                    if (mSearchEditText != null) {
                        text = mSearchEditText.getText();
                    } else {
                        text = null;
                    }
                    String strValueOf = String.valueOf(text);
                    SearchableEditText mSearchEditText2 = ((ReplyKeyboardDialogFragment) aCListenerS71S0100000_34.l0).getMSearchEditText();
                    if (mSearchEditText2 != null) {
                        mentionSpans = mSearchEditText2.getMentionSpans();
                    }
                    replyKeyboardDialogFragment3.doReplyMsg(strValueOf, mentionSpans);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS71S0100000_34.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.awemereplypage.ReplyKeyboardDialogFragment$initListenerAndWatcher$1", "com_ss_android_ugc_aweme_im_business_awemereplypage_ReplyKeyboardDialogFragment$initListenerAndWatcher$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$29(ACListenerS71S0100000_34 aCListenerS71S0100000_34, View view) {
        ShareAwemeContent.PoiTrackParams poiTrackParams;
        String str;
        String str2;
        String itemId;
        C1732780v5F c1732780v5F;
        int conversationType;
        String conversationId;
        C1732540v4r c1732540v4r = (C1732540v4r) aCListenerS71S0100000_34.l0;
        T t2 = c1732540v4r.v2;
        if (t2 != 0 && t2.LIZIZ != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            ShareAwemeContent shareAwemeContent = c1732540v4r.f5;
            C1732550v4s c1732550v4s = c1732540v4r.n5;
            if (c1732550v4s != null) {
                c1732780v5F = c1732550v4s.LJII;
            } else {
                c1732780v5F = null;
            }
            String strLIZIZ = C1732760v5D.LIZIZ(shareAwemeContent, c1732780v5F, c1732540v4r.v1, UGCMonitor.TYPE_VIDEO);
            platformAbility.getShopping().LJIJJ();
            Message message = c1732540v4r.v1;
            if (message != null) {
                conversationType = message.getConversationType();
            } else {
                conversationType = IMEnum.ConversationType.SINGLE_CHAT;
            }
            Message message2 = c1732540v4r.v1;
            if (message2 == null) {
                conversationId = "";
            } else {
                conversationId = message2.getConversationId();
            }
            shopping.LJI(conversationType, strLIZIZ, UGCMonitor.TYPE_VIDEO, null, conversationId);
            C1732570v4u.LIZJ(view, ((ShareAwemeContent) c1732540v4r.v2.LIZIZ).getItemId(), c1732540v4r.Z2(), c1732540v4r.r5, c1732540v4r.s5, c1732540v4r.t5, C1732570v4u.LIZ(c1732540v4r.v1, c1732540v4r.f5), null);
        }
        c1732540v4r.w4("sdk_share_card_click");
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1732540v4r.getClass();
        long j = jCurrentTimeMillis - 0;
        ShareAwemeContent shareAwemeContent2 = c1732540v4r.f5;
        if (shareAwemeContent2 != null) {
            C1854550yFe.LLILIL(j, shareAwemeContent2.getItemId());
        }
        String strValueOf = String.valueOf(c1732540v4r.v1.getSender());
        ShareAwemeContent shareAwemeContent3 = c1732540v4r.f5;
        if (shareAwemeContent3 != null) {
            poiTrackParams = shareAwemeContent3.getPoiTrackParams();
        } else {
            poiTrackParams = null;
        }
        HashMap map = new HashMap();
        c1732540v4r.o4(map);
        if (C1709040uSx.LJI(c1732540v4r.v1)) {
            str = "ai_clone";
        } else {
            str = "share_video";
        }
        if (c1732540v4r.x3(c1732540v4r.v1)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        boolean z = false;
        String strValueOf2 = String.valueOf(0);
        String conversationId2 = c1732540v4r.v1.getConversationId();
        boolean z2 = c1732540v4r.g2;
        String str3 = c1732540v4r.q5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1732540v4r.v1.getMsgId());
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        ShareAwemeContent shareAwemeContent4 = c1732540v4r.f5;
        if (shareAwemeContent4 != null) {
            itemId = shareAwemeContent4.getItemId();
        } else {
            itemId = null;
        }
        SessionInfo sessionInfo = c1732540v4r.r5;
        boolean zBooleanValue = c1732540v4r.v1.isGraphicOrVideoSync().booleanValue();
        String strLIZIZ2 = C575930Mbc.LIZIZ(c1732540v4r.v1);
        ShareAwemeContent shareAwemeContent5 = c1732540v4r.f5;
        if ((shareAwemeContent5 != null && shareAwemeContent5.isStory()) || c1732540v4r.v1.isStoryWork().booleanValue()) {
            z = true;
        }
        C1750010vX2.LIZ(new C1750020vX3("chat_video_share_click", str2, strValueOf2, conversationId2, str, z2, str3, strRelease, false, itemId, strValueOf, sessionInfo, poiTrackParams, false, "0", zBooleanValue, strLIZIZ2, z, C575930Mbc.LIZ(c1732540v4r.r5), Boolean.valueOf(C575930Mbc.LIZLLL(c1732540v4r.v1)), map, false, C1732790v5G.LIZJ(c1732540v4r.v1), C1709040uSx.LJIILL(c1732540v4r.v1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0330  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$36(Y.ACListenerS71S0100000_34 r93, android.view.View r94) {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS71S0100000_34.LIZ$36(Y.ACListenerS71S0100000_34, android.view.View):void");
    }
}
