package Y;

import X.AbstractC1718440ui7;
import X.AbstractC1744600vOJ;
import X.C1708260uRh;
import X.C1712100uXt;
import X.C1715240ucx;
import X.C1715460udJ;
import X.C1715530udQ;
import X.C1718240uhn;
import X.C1718260uhp;
import X.C1718450ui8;
import X.C1718460ui9;
import X.C1718490uiC;
import X.C1719250ujQ;
import X.C1720070ukk;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1724860usT;
import X.C1725140usv;
import X.C1730100v0v;
import X.C1731240v2l;
import X.C1733170v5s;
import X.C1736770vBg;
import X.C1737400vCh;
import X.C1737420vCj;
import X.C1740940vIP;
import X.C1741160vIl;
import X.C1742240vKV;
import X.C1742520vKx;
import X.C1743250vM8;
import X.C1743260vM9;
import X.C1744480vO7;
import X.C1744520vOB;
import X.C1744610vOK;
import X.C1752400vat;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2177331A3c;
import X.C532290KnQ;
import X.C576640Mcl;
import X.InterfaceC1711580uX3;
import X.InterfaceC1714930ucS;
import X.InterfaceC1725130usu;
import X.InterfaceC1725230ut4;
import X.InterfaceC1729180uzR;
import X.InterfaceC559030LpS;
import X.RunnableC1729150uzO;
import Y.ACallableS31S0400000_34;
import android.content.Context;
import android.content.res.Resources;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.store.EmojiShopApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.RecommendSayHelloFriend;
import com.ss.android.ugc.aweme.im.abtest.ImEnterChatPreloadVhWhiteListSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.ResourceTriggerType;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomTopBannerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.format.rips.actionbar.FormatActionBarLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePipSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ConversationTopBannerConf;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.CommonListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.report.DeleteFrom;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ACallableS127S0200000_34 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            default:
                return null;
        }
    }

    public static final Object call$17(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ((InputPanelUI) aCallableS127S0200000_34.l0).loadEmojiFileOpt((LinkedHashMap) aCallableS127S0200000_34.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS127S0200000_34 aCallableS127S0200000_34) throws JSONException {
        AwemePreloadHandler.LJ((AwemePreloadHandler) aCallableS127S0200000_34.l0, (List) aCallableS127S0200000_34.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1719250ujQ c1719250ujQ = (C1719250ujQ) aCallableS127S0200000_34.l0;
        Resources resources = ((Context) aCallableS127S0200000_34.l1).getResources();
        ((C1719250ujQ) aCallableS127S0200000_34.l0).getClass();
        c1719250ujQ.LIZLLL = VectorDrawableCompat.create(resources, R.drawable.im_selector_audio_btn_ui_opt, null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPanelChannel: vectorDrawableCompat:");
        sb.append(((C1719250ujQ) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ((AbstractC1718440ui7) aCallableS127S0200000_34.l0).LIZLLL = VectorDrawableCompat.create(((Context) aCallableS127S0200000_34.l1).getResources(), ((AbstractC1718440ui7) aCallableS127S0200000_34.l0).LJIIJ(), null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_camera_icon: vectorDrawableCompat:");
        sb.append(((AbstractC1718440ui7) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1718460ui9 c1718460ui9 = (C1718460ui9) aCallableS127S0200000_34.l0;
        Resources resources = ((Context) aCallableS127S0200000_34.l1).getResources();
        ((C1718460ui9) aCallableS127S0200000_34.l0).getClass();
        c1718460ui9.LIZLLL = VectorDrawableCompat.create(resources, R.drawable.im_selector_emoji_btn_ui_opt, null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_emoji_icon: vectorDrawableCompat:");
        sb.append(((C1718460ui9) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ((C1718450ui8) aCallableS127S0200000_34.l0).LIZLLL = VectorDrawableCompat.create(((Context) aCallableS127S0200000_34.l1).getResources(), ((C1718450ui8) aCallableS127S0200000_34.l0).LJIIJ(), null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGifChannel: vectorDrawableCompat:");
        sb.append(((C1718450ui8) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1718490uiC c1718490uiC = (C1718490uiC) aCallableS127S0200000_34.l0;
        Resources resources = ((Context) aCallableS127S0200000_34.l1).getResources();
        ((C1718490uiC) aCallableS127S0200000_34.l0).getClass();
        c1718490uiC.LIZLLL = VectorDrawableCompat.create(resources, R.drawable.im_input_menu_switch, null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputMenuChannel: vectorDrawableCompat:");
        sb.append(((C1718490uiC) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1718260uhp c1718260uhp = (C1718260uhp) aCallableS127S0200000_34.l0;
        Resources resources = ((Context) aCallableS127S0200000_34.l1).getResources();
        ((C1718260uhp) aCallableS127S0200000_34.l0).getClass();
        c1718260uhp.LIZLLL = VectorDrawableCompat.create(resources, R.drawable.im_input_selector_answer_btn, null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMInputAnswerChannel: vectorDrawableCompat:");
        sb.append(((C1718260uhp) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ((C1718240uhn) aCallableS127S0200000_34.l0).LIZLLL = VectorDrawableCompat.create(((Context) aCallableS127S0200000_34.l1).getResources(), ((C1718240uhn) aCallableS127S0200000_34.l0).LJIIJ(), null);
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPanelChannel: vectorDrawableCompat:");
        sb.append(((C1718240uhn) aCallableS127S0200000_34.l0).LIZLLL);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1708260uRh c1708260uRh = (C1708260uRh) aCallableS127S0200000_34.l0;
        if (c1708260uRh != null) {
            Message currentMessage = ((ReplyEmojiCellLogic) aCallableS127S0200000_34.l1).getCurrentMessage();
            String json = GsonUtil.toJson(c1708260uRh);
            Intrinsics.checkNotNullParameter(currentMessage, "<this>");
            Map<String, String> localExt = currentMessage.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("key_emoji_cache_data", json);
            C1736770vBg.LJJII(currentMessage);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        List<InterfaceC1729180uzR> list = (List) aCallableS127S0200000_34.l0;
        RunnableC1729150uzO runnableC1729150uzO = (RunnableC1729150uzO) aCallableS127S0200000_34.l1;
        for (InterfaceC1729180uzR interfaceC1729180uzR : list) {
            runnableC1729150uzO.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            interfaceC1729180uzR.call();
            runnableC1729150uzO.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, interfaceC1729180uzR.name());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        List list = (List) aCallableS127S0200000_34.l0;
        InteractiveResourceLoader interactiveResourceLoader = (InteractiveResourceLoader) aCallableS127S0200000_34.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            interactiveResourceLoader.LIZLLL((InteractiveEmojiResource) it.next());
        }
        ((InteractiveResourceLoader) aCallableS127S0200000_34.l1).LJIJJ((List) aCallableS127S0200000_34.l0);
        ((InteractiveResourceLoader) aCallableS127S0200000_34.l1).LJII = true;
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        Message message = (Message) aCallableS127S0200000_34.l0;
        Conversation conversation = (Conversation) aCallableS127S0200000_34.l1;
        if (C1754270vdu.LIZIZ().LJLIL(message, true) == null) {
            IMLog.LIZJ("baseContent == null");
        } else if (message.getMsgType() == 119) {
            String conversationId = conversation.getConversationId();
            String str = C1848800y6N.LIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1848800y6N.LJZL(conversationId, "related_room", null);
            return null;
        }
        return null;
    }

    public static final Object call$8(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        String uid;
        IMUser fromUser;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        SingleSessionInfo sessionInfo = ((BirthdayLogic) aCallableS127S0200000_34.l0).getSessionInfo();
        if (sessionInfo == null || (fromUser = sessionInfo.getFromUser()) == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        c1754050vdYLJ.LJJLJ(uid, ((GreetEmojiList) aCallableS127S0200000_34.l1).getEmojiList());
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = (MsgCardCheckAndUpdateHelper) aCallableS127S0200000_34.l0;
        List<Message> list = (List) aCallableS127S0200000_34.l1;
        msgCardCheckAndUpdateHelper.getClass();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Message message : list) {
                Iterator it = ((ArrayList) msgCardCheckAndUpdateHelper.LJI).iterator();
                C1733170v5s c1733170v5s = null;
                while (true) {
                    if (it.hasNext()) {
                        C1733170v5s c1733170v5sLIZ = ((InterfaceC1714930ucS) it.next()).LIZ(message);
                        if (c1733170v5sLIZ != null) {
                            c1733170v5s = c1733170v5sLIZ;
                            break;
                        }
                    } else if (0 != 0) {
                    }
                }
                arrayList.add(c1733170v5s);
            }
            Iterator it2 = ((ArrayList) msgCardCheckAndUpdateHelper.LJI).iterator();
            while (it2.hasNext()) {
                Disposable disposableLIZIZ = ((InterfaceC1714930ucS) it2.next()).LIZIZ(arrayList);
                if (disposableLIZIZ != null) {
                    ((CompositeDisposable) msgCardCheckAndUpdateHelper.LIZJ.getValue()).add(disposableLIZIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1743260vM9 c1743260vM9 = (C1743260vM9) aCallableS127S0200000_34.l0;
        CloneXEmojiRawData cloneXEmojiRawData = (CloneXEmojiRawData) aCallableS127S0200000_34.l1;
        c1743260vM9.getClass();
        try {
            c1743260vM9.LIZIZ.writeLock().lock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CLONE_X_EMOJIS");
            sb.append(C1740940vIP.LIZLLL());
            C2177331A3c.LJ(StringBuilderCache.release(sb), CollectionsKt__CollectionsJVMKt.listOf(cloneXEmojiRawData));
        } finally {
            try {
                c1743260vM9.LIZIZ.writeLock().unlock();
                return Unit.INSTANCE;
            } catch (Throwable th) {
            }
        }
        c1743260vM9.LIZIZ.writeLock().unlock();
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        DeleteFrom deleteFrom;
        List<Message> list = (List) aCallableS127S0200000_34.l0;
        MultiChooseFuncUI multiChooseFuncUI = (MultiChooseFuncUI) aCallableS127S0200000_34.l1;
        for (Message message : list) {
            if (ImAbNewReportExperiment.LIZ()) {
                if (list.size() > 1) {
                    deleteFrom = DeleteFrom.CLICK_MULTI_DELETE_MORE;
                } else {
                    deleteFrom = DeleteFrom.CLICK_MULTI_DELETE_SINGLE;
                }
                new C1712100uXt(deleteFrom, multiChooseFuncUI.getSessionInfo(), message).report();
            } else {
                C1724700usD.LJIIJJI(message, C576640Mcl.LIZ(message));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1743250vM8 c1743250vM8 = (C1743250vM8) aCallableS127S0200000_34.l0;
        CloneXMultiEmojiRawData cloneXMultiEmojiRawData = (CloneXMultiEmojiRawData) aCallableS127S0200000_34.l1;
        c1743250vM8.getClass();
        try {
            c1743250vM8.LIZJ.writeLock().lock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1741160vIl.LIZ());
            sb.append(c1743250vM8.LIZIZ);
            String fileName = StringBuilderCache.release(sb);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(cloneXMultiEmojiRawData);
            synchronized (C2177331A3c.class) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                C2177331A3c.LIZLLL(new File(fileName), listListOf);
            }
        } finally {
            try {
                c1743250vM8.LIZJ.writeLock().unlock();
                return Unit.INSTANCE;
            } catch (Throwable th) {
            }
        }
        c1743250vM8.LIZJ.writeLock().unlock();
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        C1730100v0v c1730100v0v = new C1730100v0v(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65535);
        ChatRoomTopBannerServiceLogic chatRoomTopBannerServiceLogic = (ChatRoomTopBannerServiceLogic) aCallableS127S0200000_34.l0;
        IMUser iMUser = (IMUser) aCallableS127S0200000_34.l1;
        c1730100v0v.LIZ = C1723450uqC.LIZ().LJII(chatRoomTopBannerServiceLogic.d.getConversationId());
        c1730100v0v.LIZIZ = iMUser;
        List<IBusinessData> listLJFF = StrategyConfigManager.LJFF("conversation_banner", c1730100v0v);
        ArrayList arrayList = new ArrayList();
        for (IBusinessData iBusinessData : listLJFF) {
            if ((iBusinessData instanceof ConversationTopBannerConf) && iBusinessData != null) {
                arrayList.add(iBusinessData);
            }
        }
        ((ChatRoomTopBannerServiceLogic) aCallableS127S0200000_34.l0).f.postValue(arrayList);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        BaseContent baseContent;
        C1744520vOB c1744520vOB;
        final AbstractC1744600vOJ abstractC1744600vOJ = (AbstractC1744600vOJ) aCallableS127S0200000_34.l0;
        final C1744610vOK c1744610vOK = (C1744610vOK) aCallableS127S0200000_34.l1;
        abstractC1744600vOJ.getClass();
        C1744480vO7 c1744480vO7 = c1744610vOK.LIZ;
        String str = null;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null) {
            baseContent = c1744520vOB.LJIILL;
        } else {
            baseContent = null;
        }
        C1737420vCj c1737420vCj = c1744610vOK.LIZIZ;
        Intrinsics.checkNotNull(c1737420vCj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.MessageActionParams");
        final boolean z = ((C1737400vCh) c1737420vCj).LIZ;
        C1737420vCj c1737420vCj2 = c1744610vOK.LIZIZ;
        Intrinsics.checkNotNull(c1737420vCj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.MessageActionParams");
        String str2 = ((C1737400vCh) c1737420vCj2).LIZLLL;
        C1744480vO7 c1744480vO72 = c1744610vOK.LIZ;
        if ((c1744480vO72 instanceof C1744520vOB) && c1744480vO72 != null) {
            str = c1744480vO72.LJIIIZ;
        }
        C1752400vat.LIZJ(str, str2, abstractC1744600vOJ.LIZLLL(), "new_message_sender_action", baseContent, z, new Function2<BaseContent, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.MessageSenderAction$preProcessDoSendMessage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(BaseContent baseContent2, String str3) {
                BaseContent ct = baseContent2;
                String inlineStr = str3;
                Intrinsics.checkNotNullParameter(ct, "ct");
                Intrinsics.checkNotNullParameter(inlineStr, "inlineStr");
                abstractC1744600vOJ.LIZJ(c1744610vOK, ct, inlineStr, !z);
                return Unit.INSTANCE;
            }
        }, new ALambdaS559S0200000_34(abstractC1744600vOJ, c1744610vOK, 57));
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        IMUser value;
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        AbsUserInfoServiceLogic userInfoServiceLogic = ((FormatActionBarLogic) aCallableS127S0200000_34.l0).getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic.LJIIZILJ()) != null) {
            value = mutableLiveDataLJIIZILJ.getValue();
        } else {
            value = null;
        }
        if (((FormatActionBarLogic) aCallableS127S0200000_34.l0).isNeedRefreshWhenGetNetUser(value, (IMUser) aCallableS127S0200000_34.l1)) {
            IMLog.i("refresh acb when net user get");
            ActionBarLogic.refresh$default((FormatActionBarLogic) aCallableS127S0200000_34.l0, new C1720070ukk(true, false, true, 10), false, false, true, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$29(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        if (ABIMLivePipSetting.LIZ() && Intrinsics.areEqual(((ChatRoomEvent) aCallableS127S0200000_34.l0).getEvent(), "event_destroy_page") && ((MessagesFragment3) aCallableS127S0200000_34.l1).isVisible() && PlatformAbility.LIZIZ.getLive().floatWindowIsShowing()) {
            String str = C1848800y6N.LIZ;
            MessagesFragment3 messagesFragment3 = (MessagesFragment3) aCallableS127S0200000_34.l1;
            long j = messagesFragment3.k;
            messagesFragment3.k = 1 + j;
            C1848800y6N.LJJLIL(j, "message");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        String str;
        HashMap map;
        if (C1754270vdu.LIZIZ().LJLIL((Message) aCallableS127S0200000_34.l0, true) == null) {
            IMLog.LIZJ("baseContent == null");
        } else {
            int msgType = ((Message) aCallableS127S0200000_34.l0).getMsgType();
            if (msgType != 119) {
                if (msgType == 135) {
                    str = "transfer_accounts";
                }
            } else {
                str = "related_room";
            }
            if (((Message) aCallableS127S0200000_34.l0).getMsgType() == 135) {
                map = new HashMap();
                map.put("params_for_special", "tppp");
            } else {
                map = null;
            }
            String conversationId = ((Conversation) aCallableS127S0200000_34.l1).getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1848800y6N.LJZL(conversationId, str, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        String str;
        String str2;
        List list = (List) ((Ref.ObjectRef) aCallableS127S0200000_34.l0).element;
        InputPanelParams param = ((ActionBarLogic) aCallableS127S0200000_34.l1).getParams();
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (list != null && !list.isEmpty()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("is_success", str);
        if (list != null && !list.isEmpty()) {
            C1721670unK c1721670unK = (C1721670unK) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (c1721670unK != null) {
                str2 = c1721670unK.LJIJJ;
            } else {
                str2 = null;
            }
            c1849320y7D.LJJIFFI("show_type", str2);
        }
        c1849320y7D.LJJIFFI("group_type", param.LIZLLL());
        c1849320y7D.LJJIFFI("chat_type", param.LIZJ());
        C1866710yZG.LJFF("chat_action_bar_preload_data", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        C1725140usv c1725140usv = (C1725140usv) aCallableS127S0200000_34.l0;
        List<InterfaceC1725130usu> list = c1725140usv.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC1725130usu) obj).LIZJ() == ResourceTriggerType.CONVERSATION.getValue()) {
                arrayList.add(obj);
            }
        }
        InterfaceC1711580uX3 interfaceC1711580uX3 = (InterfaceC1711580uX3) aCallableS127S0200000_34.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1725130usu interfaceC1725130usu = (InterfaceC1725130usu) it.next();
            InterfaceC1725230ut4 interfaceC1725230ut4LIZLLL = interfaceC1725130usu.LIZLLL(interfaceC1711580uX3);
            if (interfaceC1725230ut4LIZLLL != null) {
                if (interfaceC1725230ut4LIZLLL.LIZ()) {
                    c1725140usv.LIZLLL(interfaceC1725230ut4LIZLLL);
                } else {
                    interfaceC1725130usu.LIZIZ(new ALambdaS610S0200000_34(c1725140usv, interfaceC1725230ut4LIZLLL, 5), interfaceC1725230ut4LIZLLL);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ArrayList arrayList = new ArrayList();
        try {
            List list = (List) aCallableS127S0200000_34.l0;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS127S0200000_34.l1;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Message message = (Message) obj;
                SplitDataEx<?> splitDataExLIZLLL = C1715240ucx.LIZ.LIZLLL(message);
                if (i < 12 && ArraysKt___ArraysKt.contains((int[]) ImEnterChatPreloadVhWhiteListSetting.LIZIZ.getValue(), message.getMsgType())) {
                    arrayList.addAll(C1731240v2l.LIZIZ(message, splitDataExLIZLLL, (List) objectRef.element));
                }
                i = i2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.NitaPreloader$preloadNativeViewHolder$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the exception preload layoutId  ");
            sb.append(e);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        NitaPreloader.LIZIZ.getClass();
        C1715460udJ.LIZ(NitaPreloader.LIZJ, null, new ALambdaS918S0100000_34(arrayList, (List<C1721670unK>) 664));
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        ((CommonListUserActiveViewModel) aCallableS127S0200000_34.l0).d.clear();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : (List) aCallableS127S0200000_34.l1) {
            if (obj instanceof Aweme) {
                Aweme aweme = (Aweme) obj;
                if (aweme.getAuthor() != null) {
                    CommonListUserActiveViewModel commonListUserActiveViewModel = (CommonListUserActiveViewModel) aCallableS127S0200000_34.l0;
                    User author = aweme.getAuthor();
                    Intrinsics.checkNotNull(author);
                    String uid = author.getUid();
                    User author2 = aweme.getAuthor();
                    Intrinsics.checkNotNull(author2);
                    commonListUserActiveViewModel.Yk1(linkedHashSet, uid, author2.getSecUid(), null);
                }
            } else if (obj instanceof String) {
                ((CommonListUserActiveViewModel) aCallableS127S0200000_34.l0).Yk1(linkedHashSet, null, (String) obj, null);
            } else if (obj instanceof IMUser) {
                IMUser iMUser = (IMUser) obj;
                ((CommonListUserActiveViewModel) aCallableS127S0200000_34.l0).Yk1(linkedHashSet, iMUser.getUid(), iMUser.getSecUid(), null);
            } else if (obj instanceof User) {
                if (obj instanceof RecommendSayHelloFriend) {
                    User user = (User) obj;
                    ((CommonListUserActiveViewModel) aCallableS127S0200000_34.l0).Yk1(linkedHashSet, user.getUid(), user.getSecUid(), null);
                } else {
                    User user2 = (User) obj;
                    ((CommonListUserActiveViewModel) aCallableS127S0200000_34.l0).Yk1(linkedHashSet, user2.getUid(), user2.getSecUid(), user2);
                }
            } else {
                if (obj instanceof IMConversation) {
                    IMConversation iMConversation = (IMConversation) obj;
                    if (iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        String conversationId = iMConversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        linkedHashSet.add(C1724860usT.LIZ(conversationId));
                    }
                }
                if (obj instanceof Conversation) {
                    Conversation conversation = (Conversation) obj;
                    if (conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        String conversationId2 = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                        linkedHashSet.add(C1724860usT.LIZ(conversationId2));
                    }
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$33(ACallableS127S0200000_34 aCallableS127S0200000_34) {
        if (((C1715530udQ) aCallableS127S0200000_34.l0).LJFF.compareAndSet(false, true)) {
            try {
                C1715530udQ c1715530udQ = (C1715530udQ) aCallableS127S0200000_34.l0;
                if (c1715530udQ.LIZLLL == null || c1715530udQ.LJ != null) {
                    c1715530udQ.LIZJ.onPreloadStart();
                    C1715530udQ c1715530udQ2 = (C1715530udQ) aCallableS127S0200000_34.l0;
                    String conversationId = c1715530udQ2.LIZ.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    c1715530udQ2.LIZLLL = C532290KnQ.LIZ(conversationId, true, true);
                    if (((PreloadScene) aCallableS127S0200000_34.l1) == PreloadScene.COLD_START) {
                        int iC4 = ChatRoomActivity.c4(((C1715530udQ) aCallableS127S0200000_34.l0).LIZ);
                        MessageModelImpl messageModelImpl = ((C1715530udQ) aCallableS127S0200000_34.l0).LIZLLL;
                        if (messageModelImpl != null) {
                            messageModelImpl.LJJIII(iC4, PlatformAbility.LIZIZ.getPerfOpt().LJJJJZI());
                        }
                    }
                    ((C1715530udQ) aCallableS127S0200000_34.l0).LJ = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload task messageModel start at ");
                sb.append(System.currentTimeMillis());
                IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
                final C1715530udQ c1715530udQ3 = (C1715530udQ) aCallableS127S0200000_34.l0;
                MessageModelImpl messageModelImpl2 = c1715530udQ3.LIZLLL;
                if (messageModelImpl2 != null) {
                    final PreloadScene preloadScene = (PreloadScene) aCallableS127S0200000_34.l1;
                    messageModelImpl2.LIZJ.LLLLLJLJLL(new IRequestListener<List<? extends Message>>() { // from class: X.0udP
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            c1715530udQ3.LIZJ.LIZ();
                            ((ArrayList) c1715530udQ3.LJII).clear();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<? extends Message> list) {
                            List<? extends Message> list2 = list;
                            ImPreloadHelper.LJI.put(c1715530udQ3.LIZ.getConversationId(), Long.valueOf(System.currentTimeMillis()));
                            c1715530udQ3.LIZJ.LIZ();
                            if (list2 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cid: ");
                                sb2.append(c1715530udQ3.LIZ.getConversationId());
                                sb2.append(" message update action finish");
                                IMLog.i("IMPreloadManager", StringBuilderCache.release(sb2));
                                ((ArrayList) c1715530udQ3.LJII).clear();
                                ((ArrayList) c1715530udQ3.LJII).addAll(list2);
                                C1715530udQ c1715530udQ4 = c1715530udQ3;
                                List<InterfaceC1715540udR<Object>> list3 = c1715530udQ4.LIZIZ;
                                PreloadScene preloadScene2 = preloadScene;
                                Iterator<T> it = list3.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1715540udR interfaceC1715540udR = (InterfaceC1715540udR) it.next();
                                    if (interfaceC1715540udR.LIZIZ(preloadScene2) == ActionMultiThreadMode.MULTI) {
                                        ImTask.callInBackground("MessageListPreloader_runTask", new ACallableS31S0400000_34(c1715530udQ4, interfaceC1715540udR, list2, preloadScene2, 5));
                                    } else {
                                        c1715530udQ4.LIZJ(interfaceC1715540udR, list2, preloadScene2);
                                    }
                                }
                            }
                        }
                    });
                }
                MessageModelImpl messageModelImpl3 = ((C1715530udQ) aCallableS127S0200000_34.l0).LIZLLL;
                if (messageModelImpl3 != null) {
                    messageModelImpl3.LJII(20, "PreloadScheduler", false);
                }
            } finally {
                ((C1715530udQ) aCallableS127S0200000_34.l0).LJFF.set(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS127S0200000_34 aCallableS127S0200000_34) throws ExecutionException, InterruptedException {
        C1742520vKx c1742520vKx = (C1742520vKx) aCallableS127S0200000_34.l0;
        List list = (List) aCallableS127S0200000_34.l1;
        c1742520vKx.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources resources = ((C1742240vKV) it.next()).LIZIZ;
            if (resources != null) {
                arrayList.add(resources);
                arrayList2.add(Long.valueOf(resources.getId()));
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        EmojiShopApi emojiShopApi = EmojiApiUtil.LIZIZ;
        String string = pair.getSecond().toString();
        Iterable iterable = (Iterable) pair.getFirst();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) it2.next()).getStickerType()));
        }
        BaseResponse baseResponse = emojiShopApi.sortResources(string, arrayList3.toString()).get();
        if (baseResponse != null && baseResponse.status_code == 0) {
            return pair.getFirst();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS127S0200000_34 r14) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS127S0200000_34.call$7(Y.ACallableS127S0200000_34):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$18(Y.ACallableS127S0200000_34 r12) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS127S0200000_34.call$18(Y.ACallableS127S0200000_34):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS127S0200000_34 r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS127S0200000_34.call$5(Y.ACallableS127S0200000_34):java.lang.Object");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x02b2: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:155:? (LINE:17302194), block:B:114:0x02b2 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$21(Y.ACallableS127S0200000_34 r13) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS127S0200000_34.call$21(Y.ACallableS127S0200000_34):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$27(Y.ACallableS127S0200000_34 r35) {
        /*
            Method dump skipped, instructions count: 1475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS127S0200000_34.call$27(Y.ACallableS127S0200000_34):java.lang.Object");
    }

    public ACallableS127S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ACallableS127S0200000_34(Conversation conversation, Message message, int i) {
        this.$t = i;
        if (30 - i != 0) {
            this.l0 = message;
            this.l1 = conversation;
        } else {
            this.l0 = message;
            this.l1 = conversation;
        }
    }
}
