package Y;

import X.AbstractC1730540v1d;
import X.C037A;
import X.C0FEA;
import X.C0G0H;
import X.C0HQ8;
import X.C0MPA;
import X.C1262180iqD;
import X.C1281950jM6;
import X.C162X;
import X.C1703350uJm;
import X.C1708980uSr;
import X.C1715530udQ;
import X.C1715560udT;
import X.C1715600udX;
import X.C1715640udb;
import X.C1715670ude;
import X.C1719490ujo;
import X.C1719500ujp;
import X.C1719980ukb;
import X.C1719990ukc;
import X.C1722950upO;
import X.C1723450uqC;
import X.C1726800uvb;
import X.C1726810uvc;
import X.C1726890uvk;
import X.C1727930uxQ;
import X.C1729330uzg;
import X.C1729390uzm;
import X.C1734750v8Q;
import X.C1735930vAK;
import X.C1735950vAM;
import X.C1736060vAX;
import X.C1737230vCQ;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C1737680vD9;
import X.C1737970vDc;
import X.C1737980vDd;
import X.C1738000vDf;
import X.C1738380vEH;
import X.C1738420vEL;
import X.C1739920vGl;
import X.C1740480vHf;
import X.C1740710vI2;
import X.C1740810vIC;
import X.C1740940vIP;
import X.C1741020vIX;
import X.C1741110vIg;
import X.C1741480vJH;
import X.C1741500vJJ;
import X.C1741630vJW;
import X.C1741790vJm;
import X.C1742240vKV;
import X.C1742360vKh;
import X.C1742410vKm;
import X.C1742520vKx;
import X.C1742560vL1;
import X.C1742600vL5;
import X.C1743250vM8;
import X.C1743260vM9;
import X.C1743530vMa;
import X.C1743540vMb;
import X.C1746290vR2;
import X.C1746700vRh;
import X.C1746720vRj;
import X.C1746740vRl;
import X.C1746750vRm;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1838840xqJ;
import X.C1844710xzm;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C20437114rG;
import X.C20437814rN;
import X.C20553215Nv;
import X.C2177331A3c;
import X.C319440CXj;
import X.C374270Ef8;
import X.C548840LXr;
import X.C548850LXs;
import X.C559630LqQ;
import X.C568800MCl;
import X.C575280MaZ;
import X.C780340UcX;
import X.C967770bBM;
import X.ComponentCallbacksC1715610udY;
import X.InterfaceC1726320uup;
import X.InterfaceC1737520vCt;
import X.InterfaceC1746800vRr;
import X.InterfaceC1746860vRx;
import X.InterfaceC207513162a;
import X.InterfaceC557060LmH;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.WindowManager;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiConfigSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourceUpdateSetting;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ABAddEmojiUploadOpt;
import com.ss.android.ugc.aweme.im.abtest.IMAddThreadCountOnScrollSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic.RedirectTrafficTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlSwitchTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor$streamObserver$1$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog.PlogThunkFetcherBackend;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePipSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSceneSayHelloExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.MenuApi;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupNoticeIntensifyRequest;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHintExperiment;
import com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMChatRoomPreloadReportSetting;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACallableS421S0100000_34 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$33(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return ((Function0) aCallableS421S0100000_34.l0).invoke();
    }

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
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return call$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return call$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return call$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return call$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return call$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return call$47(this);
            case 48:
                return call$48(this);
            case 49:
                return call$49(this);
            case 50:
                return call$50(this);
            case 51:
                return call$51(this);
            case 52:
                return call$52(this);
            case 53:
                return call$53(this);
            case 54:
                return call$54(this);
            case 55:
                return call$55(this);
            case 56:
                return call$56(this);
            case 57:
                return call$57(this);
            case 58:
                return call$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return call$59(this);
            case 60:
                return call$60(this);
            case 61:
                return call$61(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return ((C1743260vM9) aCallableS421S0100000_34.l0).LIZJ();
    }

    public static final Object call$18(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        C1741630vJW.LIZ((XEmojiRawData) aCallableS421S0100000_34.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        C1741630vJW.LIZ((XEmojiRawData) aCallableS421S0100000_34.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return ((C1743260vM9) aCallableS421S0100000_34.l0).LIZJ();
    }

    public static final Object call$20(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return C1719980ukb.LIZ.LJII((InputPanelParams) aCallableS421S0100000_34.l0, false);
    }

    public static final Object call$3(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return ((C1743250vM8) aCallableS421S0100000_34.l0).LIZJ();
    }

    public static final Object call$30(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((C1746700vRh) aCallableS421S0100000_34.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((C1746750vRm) aCallableS421S0100000_34.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return ((C1743250vM8) aCallableS421S0100000_34.l0).LIZJ();
    }

    public static final Object call$40(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((Runnable) aCallableS421S0100000_34.l0).run();
        return null;
    }

    public static final Object call$44(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1281950jM6 c1281950jM6 = ((C1738000vDf) aCallableS421S0100000_34.l0).LIZIZ;
        c1281950jM6.start();
        return c1281950jM6;
    }

    public static final Object call$51(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1281950jM6 c1281950jM6 = ((C1737980vDd) aCallableS421S0100000_34.l0).LJ;
        c1281950jM6.start();
        return c1281950jM6;
    }

    public static final Object call$52(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        List list = (List) aCallableS421S0100000_34.l0;
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        return GsonUtil.LJIIJJI(list);
    }

    public static final Object call$55(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1281950jM6 c1281950jM6 = ((C1737970vDc) aCallableS421S0100000_34.l0).LIZIZ;
        c1281950jM6.start();
        return c1281950jM6;
    }

    public static final Object call$58(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((OnlineSmallEmojiResManager) aCallableS421S0100000_34.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static final Object call$59(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Function1 function1 = (Function1) aCallableS421S0100000_34.l0;
        C20437814rN.LIZIZ();
        function1.invoke(ClientBridgeImpl.LIZ);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((C1741110vIg) aCallableS421S0100000_34.l0).LJIIJJI(null);
        return null;
    }

    public static final Object call$23(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        String str;
        Map<String, String> logExtras = ((InputPanelUI) aCallableS421S0100000_34.l0).mSessionInfo.getLogExtras();
        if (logExtras != null) {
            str = logExtras.get("pitaya24_send_emoticon");
        } else {
            str = null;
        }
        return GsonUtil.LJII(AIEmojiRouteParam.class, str);
    }

    public static final Object call$38(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        AbstractC1730540v1d abstractC1730540v1dEl1 = ((ChatContentViewModel) aCallableS421S0100000_34.l0).el1();
        Message message = ((ChatContentViewModel) aCallableS421S0100000_34.l0).o;
        Intrinsics.checkNotNull(message);
        return abstractC1730540v1dEl1.LIZJ(message.getOrderIndex());
    }

    public static final Object call$41(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        String strLIZJ = ((EntryLightInteractionConf) aCallableS421S0100000_34.l0).LIZJ();
        imFrescoUtils.getClass();
        ImFrescoUtils.LJFF(strLIZJ, "LightInteractionService");
        return Unit.INSTANCE;
    }

    public static final Object call$45(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        List<Integer> list = C575280MaZ.LIZ;
        DownloadPicOrVideoUtil.LIZ(new DownloadPicOrVideoUtil(), C575280MaZ.LIZJ((Aweme) aCallableS421S0100000_34.l0, false), (Aweme) aCallableS421S0100000_34.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        ((C1741110vIg) aCallableS421S0100000_34.l0).LJFF = C1739920vGl.LIZ().LIZIZ();
        C1741110vIg.LJIIIZ = false;
        return null;
    }

    public static final Object call$10(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Iterator it = ((List) aCallableS421S0100000_34.l0).iterator();
        while (it.hasNext()) {
            IMInternalProxy.get().getUtilService().LJFF(((Emoji) it.next()).getStaticUrl(), Bitmap.Config.RGB_565);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return EmojiApiUtil.LIZIZ.handleResources(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((Resources) aCallableS421S0100000_34.l0).getId())).toString(), 2, CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(((Resources) aCallableS421S0100000_34.l0).getStickerType())).toString()).get();
    }

    public static final Object call$16(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        return EmojiApiUtil.LIZIZ.handleResources(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((Resources) aCallableS421S0100000_34.l0).getId())).toString(), 2, CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(((Resources) aCallableS421S0100000_34.l0).getStickerType())).toString()).get();
    }

    public static final Object call$17(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        List<C1742600vL5> value = ((C1742560vL1) aCallableS421S0100000_34.l0).Yk1().getValue();
        if (value instanceof List) {
            List<C1742600vL5> list = value;
            if (list != null) {
                for (C1742600vL5 c1742600vL5 : list) {
                    Resources resources = c1742600vL5.LIZJ;
                    if (resources != null) {
                        long id = resources.getId();
                        Resources resources2 = c1742600vL5.LIZJ;
                        if (resources2 != null) {
                            resources2.setAdd(C1740810vIC.LIZIZ(id));
                        }
                    }
                }
                return list;
            }
            return list;
        }
        return null;
    }

    public static final Object call$21(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        String uid;
        IMUser fromUser;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        SingleSessionInfo sessionInfo = ((BirthdayLogic) aCallableS421S0100000_34.l0).getSessionInfo();
        if (sessionInfo == null || (fromUser = sessionInfo.getFromUser()) == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        return c1754050vdYLJ.LJFF(uid);
    }

    public static final Object call$24(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((SessionInfo) ((SendMsgNlSwitchTipsLogic) aCallableS421S0100000_34.l0).getInjectionAware().get(SessionInfo.class, null)).getConversationId());
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        return chatRoomApi.commitSendKeyTips("ret_send_msg_tips", conversationShortId).get();
    }

    public static final Object call$25(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        int role;
        Member member;
        String conversationId = ((GroupCreateContentCellLogic) aCallableS421S0100000_34.l0).getSessionInfo().getConversationId();
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(((GroupCreateContentCellLogic) aCallableS421S0100000_34.l0).getConversation());
        Conversation conversation = ((GroupCreateContentCellLogic) aCallableS421S0100000_34.l0).getConversation();
        if (conversation != null && (member = conversation.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        C1854550yFe.LJJJJ(role, "msg_setting_card", conversationId, strLJJJLZIJ);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1854550yFe.LJJZ("im_group_invite_show", ((GroupCreateContentCellLogic) aCallableS421S0100000_34.l0).getSessionInfo().getConversationId(), ((GroupCreateContentCellLogic) aCallableS421S0100000_34.l0).getSessionInfo().getEnterMethodForMob(), "msg_setting_card", "");
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        RipsChatRoomFragment ripsChatRoomFragment = (RipsChatRoomFragment) aCallableS421S0100000_34.l0;
        C1722950upO c1722950upO = ripsChatRoomFragment.f;
        Context contextRequireContext = ripsChatRoomFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c1722950upO.getClass();
        try {
            PlatformAbility.LIZIZ.getMap().LIZJ(contextRequireContext);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre1.imc32", "trlomaplu", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("im_share_location", th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$42(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        if (ABIMLivePipSetting.LIZ() && PlatformAbility.LIZIZ.getLive().floatWindowIsShowing()) {
            String str = C1848800y6N.LIZ;
            MessagesFragment3 messagesFragment3 = (MessagesFragment3) aCallableS421S0100000_34.l0;
            long j = messagesFragment3.k;
            messagesFragment3.k = 1 + j;
            C1848800y6N.LJJLIL(j, "message");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$43(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        if (ABIMLivePipSetting.LIZ() && PlatformAbility.LIZIZ.getLive().floatWindowIsShowing()) {
            String str = C1848800y6N.LIZ;
            MessagesFragment3 messagesFragment3 = (MessagesFragment3) aCallableS421S0100000_34.l0;
            long j = messagesFragment3.k;
            messagesFragment3.k = 1 + j;
            C1848800y6N.LJJLIL(j, "message");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$46(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        try {
            return MenuApi.CC.getAPI().pushMenuList(new C319440CXj((List) aCallableS421S0100000_34.l0)).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ImApiUtil$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return null;
        }
    }

    public static final Object call$48(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        IMLog iMLog = IMLog.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C162X c162xLIZLLL = platformAbility.getMap().LIZLLL();
        C1727930uxQ c1727930uxQ = (C1727930uxQ) aCallableS421S0100000_34.l0;
        synchronized (c1727930uxQ) {
            c1727930uxQ.LJIILJJIL = c162xLIZLLL;
            c1727930uxQ.LJIILL = true;
            c1727930uxQ.LIZ();
        }
        platformAbility.getMap().LIZIZ("im_location_chat_room_enter_action", new InterfaceC207513162a() { // from class: X.0uxS
            @Override // X.InterfaceC207513162a
            public final void LIZ(C162X c162x) {
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        if (((List) aCallableS421S0100000_34.l0) != null && (!r0.isEmpty())) {
            MutableStateFlow<C374270Ef8> mutableStateFlow = AudioEmojiSource.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AudioEmojiSource.LJI);
            sb.append((Object) C1740940vIP.LIZJ());
            C2177331A3c.LJ(StringBuilderCache.release(sb), (List) aCallableS421S0100000_34.l0);
            AudioEmojiSource.LJFF.tryEmit(new C374270Ef8(true));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS421S0100000_34 aCallableS421S0100000_34) throws JSONException {
        if (IMAddThreadCountOnScrollSetting.LIZ()) {
            Iterator<Map.Entry<String, C1729390uzm>> it = ((C1729330uzg) aCallableS421S0100000_34.l0).LJII.entrySet().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                C1729390uzm value = it.next().getValue();
                i += value.LIZ;
                i2 += value.LIZIZ;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hit_count", i);
            jSONObject.put("miss_count", i2);
            jSONObject.put("create_sub_thread_count", ((C1729330uzg) aCallableS421S0100000_34.l0).LJ.size());
            jSONObject.put("call_on_main_thread_count", ((C1729330uzg) aCallableS421S0100000_34.l0).LJIIIIZZ);
            jSONObject.put("call_on_sub_thread_count", ((C1729330uzg) aCallableS421S0100000_34.l0).LJIIIZ);
            jSONObject.put("cache_type", "nita");
            C1866710yZG.LJI("new_chat_room_scroll_cache_rate", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        IMLog.i("checkResources start");
        InteractiveResourceLoader.LJIILLIIL = true;
        if (InteractiveResourceUpdateSetting.LIZ()) {
            IMLog.i("checkResources forceUpdate lastNotifySize = 0");
            ((InteractiveResourceLoader) aCallableS421S0100000_34.l0).LJI = 0;
        }
        List<InteractiveEmojiResource> listLJIILLIIL = ((InteractiveResourceLoader) aCallableS421S0100000_34.l0).LJIILLIIL();
        if (listLJIILLIIL != null) {
            InteractiveResourceLoader interactiveResourceLoader = (InteractiveResourceLoader) aCallableS421S0100000_34.l0;
            List<InteractiveEmojiResource> second = interactiveResourceLoader.LJIILJJIL(listLJIILLIIL).getSecond();
            if (second != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unExistResources size ");
                sb.append(second.size());
                IMLog.i(StringBuilderCache.release(sb));
                Iterator<T> it = second.iterator();
                while (it.hasNext()) {
                    interactiveResourceLoader.LIZLLL((InteractiveEmojiResource) it.next());
                }
            }
            interactiveResourceLoader.LJIJJ(listLJIILLIIL);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$47(ACallableS421S0100000_34 aCallableS421S0100000_34) throws IOException {
        Bitmap bitmap = (Bitmap) aCallableS421S0100000_34.l0;
        File fileLIZ = C1746290vR2.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/im/picture/tmp/");
        sb.append(System.currentTimeMillis());
        File file = new File(fileLIZ, StringBuilderCache.release(sb));
        C1900090zR6.LJI(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file.getAbsolutePath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima93", "sabittgal", "java/io/IOException", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return null;
        }
    }

    public static final Object call$5(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        if (!(!((AudioEmojiSource) aCallableS421S0100000_34.l0).LIZJ.isEmpty())) {
            MutableStateFlow<C374270Ef8> mutableStateFlow = AudioEmojiSource.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AudioEmojiSource.LJI);
            sb.append((Object) C1740940vIP.LIZJ());
            List listLIZJ = C2177331A3c.LIZJ(AudioEmoji.class, StringBuilderCache.release(sb));
            ((AudioEmojiSource) aCallableS421S0100000_34.l0).LIZJ.clear();
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                ((Emoji) it.next()).setStickerInfoSource("system_provided");
            }
            ((AudioEmojiSource) aCallableS421S0100000_34.l0).LIZJ.addAll(listLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$50(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        long j = C1754050vdY.LJ().LIZIZ.getLong("key_im_large_font_message_report_time", 0L);
        List<Integer> list = ZoomUtils.LIZ;
        Lazy lazy = ZoomUtils.LIZIZ;
        if (j != ((Number) lazy.getValue()).longValue()) {
            FragmentActivity context = (FragmentActivity) aCallableS421S0100000_34.l0;
            Intrinsics.checkNotNullParameter(context, "context");
            Map<String, Float> mapLJIIJ = PlatformAbility.LIZIZ.getFont().LJIIJ(context);
            if (mapLJIIJ != null) {
                C1866710yZG.LJI("im_message_large_font", FormatExtensionKtKt.toJSONObject(mapLJIIJ));
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZIZ.storeLong("key_im_large_font_message_report_time", ((Number) lazy.getValue()).longValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$53(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GIF_EMOJIS");
        sb.append(C1740940vIP.LIZLLL());
        List listLIZJ = C2177331A3c.LIZJ(Emoji.class, StringBuilderCache.release(sb));
        if (!((ArrayList) listLIZJ).isEmpty()) {
            ArrayList arrayList = (ArrayList) C1740480vHf.LIZ;
            arrayList.clear();
            arrayList.addAll(listLIZJ);
            ThreadUtils.LIZIZ(new C037A((Function1) aCallableS421S0100000_34.l0, listLIZJ));
        } else {
            Function1 function1 = (Function1) aCallableS421S0100000_34.l0;
            C1741500vJJ c1741500vJJ = new C1741500vJJ();
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.gifemoji.TrendingDataHelper$fetchNet$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }).second;
            c1741500vJJ.LIZJ();
            IMLog.i("EmoticonSourceManager", "请求Gif表情数据");
            EmojiApiUtil.LIZ.getTrendingEmojis(str, 0, C1741110vIg.LJIIJ, "im", "").continueWith(new AContinuationS314S0200000_34(function1, c1741500vJJ, 7), Task.BACKGROUND_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$54(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1735930vAK c1735930vAK;
        Message message;
        String str;
        String str2;
        InterfaceC1726320uup interfaceC1726320uup = (InterfaceC1726320uup) aCallableS421S0100000_34.l0;
        if ((interfaceC1726320uup instanceof C1735930vAK) && (c1735930vAK = (C1735930vAK) interfaceC1726320uup) != null && (message = c1735930vAK.LIZ) != null && C1735950vAM.LIZIZ(message) && Intrinsics.areEqual(message.getExtValue("a:activity_scene"), "2025mango")) {
            String conversationId = message.getConversationId();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                str = "private";
            } else {
                str = "group";
            }
            if (C568800MCl.LJII(Long.valueOf(message.getSender()).toString())) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            String str3 = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("is_own_firework", str2);
            C1866710yZG.LJFF("spring_festival_firework_play", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$60(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        for (Conversation conversation : (List) aCallableS421S0100000_34.l0) {
            if (!Intrinsics.areEqual(conversation.getConversationId(), ComponentCallbacksC1715610udY.g)) {
                ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
                C1715640udb c1715640udbLIZ = ComponentCallbacksC1715610udY.LIZ(conversation);
                C1715560udT c1715560udT = c1715640udbLIZ.LIZ;
                C1715530udQ c1715530udQ = c1715640udbLIZ.LIZIZ;
                C1715600udX c1715600udX = c1715640udbLIZ.LIZJ;
                c1715600udX.getClass();
                ImTask.callInBackground("PreloadTaskMonitor_start", new ACallableS0S0110100_34(c1715600udX, true, System.currentTimeMillis(), 1));
                PreloadScene scene = PreloadScene.SESSION_LIST;
                c1715530udQ.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                Task.call(new ACallableS127S0200000_34(c1715530udQ, scene, 33), ImThreadManager.LJFF());
                c1715560udT.LIZIZ(scene);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload chat ");
                sb.append(conversation.getConversationId());
                IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        Emoji emoji = (Emoji) aCallableS421S0100000_34.l0;
        List listLIZIZ = C1742360vKh.LIZIZ(Emoji[].class, c1739920vGlLIZ.LIZ.getString("recent_gif_emojis", ""));
        if (listLIZIZ.isEmpty()) {
            listLIZIZ.add(emoji);
        } else {
            listLIZIZ.remove(emoji);
            listLIZIZ.add(0, emoji);
            if (listLIZIZ.size() > 8) {
                listLIZIZ = listLIZIZ.subList(0, 8);
            }
        }
        c1739920vGlLIZ.LIZ.edit().putString("recent_gif_emojis", C1742360vKh.LIZJ(listLIZIZ)).commit();
        C1741110vIg.LJIIIZ = true;
        return null;
    }

    public static final Object call$13(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Integer numValueOf;
        SpecialResourceLoader specialResourceLoader = (SpecialResourceLoader) aCallableS421S0100000_34.l0;
        List<SpecialResources> list = specialResourceLoader.LIZJ;
        if (list == null) {
            list = specialResourceLoader.LIZIZ;
        }
        if (list != null && list.isEmpty()) {
            ((SpecialResourceLoader) aCallableS421S0100000_34.l0).LJIIIZ.LIZ("checkResources", false);
            SpecialResourceLoader specialResourceLoader2 = (SpecialResourceLoader) aCallableS421S0100000_34.l0;
            list = specialResourceLoader2.LIZJ;
            if (list == null) {
                list = specialResourceLoader2.LIZIZ;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkResources start,");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        if (list == null) {
            return null;
        }
        SpecialResourceLoader specialResourceLoader3 = (SpecialResourceLoader) aCallableS421S0100000_34.l0;
        for (SpecialResources specialResources : list) {
            if (!specialResourceLoader3.LJIIIIZZ(specialResources)) {
                IIMInternalService.Companion.getClass();
                if (!C1844710xzm.LIZ().getExperimentService().LJJIIZ() || Intrinsics.areEqual(specialResources.getAdvance(), Boolean.TRUE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkResources !isFileExist ");
                    sb2.append(specialResources.getName());
                    sb2.append(' ');
                    IMLog.i(StringBuilderCache.release(sb2));
                    specialResourceLoader3.LIZJ(specialResources, AFLambdaS392S0000000_34.get$arr$(6));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        List<C1742240vKV> value;
        LinkedList<Resources> linkedListLIZIZ = C1741020vIX.LIZ.LIZIZ();
        boolean zIsEmpty = linkedListLIZIZ.isEmpty();
        Collection<Resources> storeList = linkedListLIZIZ;
        if (zIsEmpty) {
            ResourcesListAggregationResponse resourcesListAggregationResponseLIZLLL = StoreManager.LIZLLL("STORE");
            if (resourcesListAggregationResponseLIZLLL != null) {
                storeList = resourcesListAggregationResponseLIZLLL.getStoreList();
            } else {
                storeList = null;
            }
        }
        C1742520vKx c1742520vKx = (C1742520vKx) aCallableS421S0100000_34.l0;
        List<C1742240vKV> value2 = c1742520vKx.Yk1().getValue();
        if (value2 != null) {
            value2.clear();
        }
        List<C1742240vKV> value3 = c1742520vKx.Yk1().getValue();
        if (value3 != null) {
            value3.add(new C1742240vKV(1));
        }
        List<C1742240vKV> value4 = c1742520vKx.Yk1().getValue();
        if (value4 != null) {
            value4.add(new C1742240vKV(2));
        }
        if (storeList != null) {
            for (Resources resources : storeList) {
                if (resources.getStickerType() == 23 && IMElfEmojiConfigSetting.LIZ()) {
                    List<C1742240vKV> value5 = c1742520vKx.Yk1().getValue();
                    if (value5 != null) {
                        C1742240vKV c1742240vKV = new C1742240vKV(3);
                        c1742240vKV.LIZIZ = resources;
                        value5.add(c1742240vKV);
                    }
                } else if (resources.getStickerType() != 23 && (value = c1742520vKx.Yk1().getValue()) != null) {
                    C1742240vKV c1742240vKV2 = new C1742240vKV(3);
                    c1742240vKV2.LIZIZ = resources;
                    value.add(c1742240vKV2);
                }
            }
        }
        ((C1742520vKx) aCallableS421S0100000_34.l0).getClass();
        ArrayList arrayList = new ArrayList();
        if (storeList != null) {
            for (Resources resources2 : storeList) {
                if (resources2.getStickerType() == 23 && IMElfEmojiConfigSetting.LIZ()) {
                    arrayList.add(resources2);
                } else if (resources2.getStickerType() != 23) {
                    arrayList.add(resources2);
                }
            }
        }
        return arrayList;
    }

    public static final Object call$27(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        String str;
        String str2;
        Iterator it = ((ArrayList) aCallableS421S0100000_34.l0).iterator();
        while (it.hasNext()) {
            C1703350uJm statue = (C1703350uJm) it.next();
            Intrinsics.checkNotNull(statue);
            Intrinsics.checkNotNullParameter(statue, "statue");
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(statue.LIZ.getConversationId());
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(statue.LIZIZ.getValue(), "show_status");
            boolean z = statue.LIZJ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_default", str);
            C1719990ukc c1719990ukc = C1719990ukc.LIZIZ;
            if (!c1719990ukc.LIZIZ().LIZLLL(conversationLJII)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_pet_bot_enable", str2);
            c1849320y7D.LJJIFFI("show_type", statue.LIZLLL);
            c1849320y7D.LJJIFFI("msg_id", String.valueOf(statue.LIZ.getMsgId()));
            c1849320y7D.LJJIFFI("conversation_id", statue.LIZ.getConversationId());
            if (!c1719990ukc.LIZIZ().LIZJ()) {
                str3 = "0";
            }
            c1849320y7D.LJJIFFI("im_fe_flame_ai_pet_elf_enable", str3);
            C1866710yZG.LJFF("im_pet_ai_message_show", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Integer intOrNull;
        int iIntValue;
        Integer value;
        final ImStreamProcessor imStreamProcessor = (ImStreamProcessor) aCallableS421S0100000_34.l0;
        imStreamProcessor.getClass();
        StreamRepository.LJFF.put(imStreamProcessor.LIZ.getConversationId(), C1708980uSr.LJIIIIZZ(imStreamProcessor.LIZ));
        Message message = imStreamProcessor.LIZ;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("ai_stream_request_time");
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        boolean z = false;
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 3) {
            imStreamProcessor.LIZIZ.onNext(3);
        } else {
            imStreamProcessor.LJII().LIZLLL(imStreamProcessor.LIZ);
            imStreamProcessor.LJII().LIZJ(imStreamProcessor.LIZ, new InterfaceC1746860vRx() { // from class: X.0vRq
                @Override // X.InterfaceC1746860vRx
                public final void LIZ() {
                }

                @Override // X.InterfaceC1746860vRx
                public final void LIZIZ() {
                    imStreamProcessor.LIZJ.onComplete();
                }

                @Override // X.InterfaceC1746860vRx
                public final void LIZJ() {
                    imStreamProcessor.LJIIIIZZ.onNext(1);
                }

                @Override // X.InterfaceC1746860vRx
                public final void LIZLLL(String resultText, boolean z2) {
                    Intrinsics.checkNotNullParameter(resultText, "resultText");
                    imStreamProcessor.LJIIIZ = resultText.length();
                    imStreamProcessor.LIZJ.onNext(resultText);
                }
            });
            InterfaceC1746800vRr interfaceC1746800vRrLJII = imStreamProcessor.LJII();
            Message message2 = imStreamProcessor.LIZ;
            String string = imStreamProcessor.LJFF.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC1746800vRrLJII.LIZIZ(message2, string, false, 0, null);
            imStreamProcessor.LJII().LIZ(imStreamProcessor.LIZ);
            synchronized (imStreamProcessor) {
                Integer value2 = imStreamProcessor.LIZIZ.getValue();
                if ((value2 == null || value2.intValue() != 1) && ((value = imStreamProcessor.LIZIZ.getValue()) == null || value.intValue() != 3)) {
                    imStreamProcessor.LIZIZ.onNext(1);
                    C1708980uSr.LJIJI(imStreamProcessor.LIZ);
                    StreamRepository.ThunkFetcherBackend thunkFetcherBackend = imStreamProcessor.LJIILL;
                    int length = imStreamProcessor.LJFF.length();
                    int size = imStreamProcessor.LJI.size();
                    if (iIntValue > 0) {
                        z = true;
                    }
                    thunkFetcherBackend.LIZJ(length, size, z);
                }
            }
        }
        ImStreamProcessor imStreamProcessor2 = (ImStreamProcessor) aCallableS421S0100000_34.l0;
        BehaviorSubject<String> behaviorSubject = imStreamProcessor2.LIZJ;
        BehaviorSubject<Integer> behaviorSubject2 = imStreamProcessor2.LIZIZ;
        final ImStreamProcessor$streamObserver$1$1 imStreamProcessor$streamObserver$1$1 = (ImStreamProcessor$streamObserver$1$1) new Function2<String, Integer, Pair<? extends String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor$streamObserver$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Integer> invoke(String str2, Integer num) {
                String index = str2;
                Integer state = num;
                Intrinsics.checkNotNullParameter(index, "index");
                Intrinsics.checkNotNullParameter(state, "state");
                return TuplesKt.to(index, state);
            }
        };
        return Observable.combineLatest(behaviorSubject, behaviorSubject2, new BiFunction(imStreamProcessor$streamObserver$1$1) { // from class: X.0vRv
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(imStreamProcessor$streamObserver$1$1, "function");
                this.LIZ = imStreamProcessor$streamObserver$1$1;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
    }

    public static final Object call$35(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1743530vMa c1743530vMa = (C1743530vMa) aCallableS421S0100000_34.l0;
        List<MediaModel> list = c1743530vMa.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MediaModel mediaModel : list) {
            PhotoParam photoParamConvertToPhotoParam$default = MediaModel.convertToPhotoParam$default(mediaModel, false, 1, null);
            C1743540vMb c1743540vMb = new C1743540vMb(c1743530vMa, photoParamConvertToPhotoParam$default);
            ((ArrayList) c1743530vMa.LIZJ).add(c1743540vMb);
            String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(mediaModel, 4);
            EmojiServiceProxy.get().LJIILLIIL();
            String strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(availableUploadPath);
            if (strLIZLLL != null && strLIZLLL.length() > 0) {
                linkedHashSet.add(strLIZLLL);
                linkedHashMap.put(strLIZLLL, c1743540vMb);
            }
            arrayList.add(new Pair(photoParamConvertToPhotoParam$default, c1743540vMb));
        }
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LJIIJJI("", CollectionsKt___CollectionsKt.toList(linkedHashSet), new ALambdaS257S0300000_34((List) arrayList, (List<? extends Pair<? extends PhotoParam, C1743540vMb>>) linkedHashMap, (Map<String, C1743540vMb>) aCallableS421S0100000_34.l0, (C1743530vMa) 20));
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        String uri;
        String uri2;
        String str;
        String uri3;
        String uri4;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) ((C1743530vMa) aCallableS421S0100000_34.l0).LIZJ).iterator();
        while (it.hasNext()) {
            C1743540vMb c1743540vMb = (C1743540vMb) it.next();
            if (c1743540vMb.b == 1) {
                Emoji emoji = c1743540vMb.i;
                String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(c1743540vMb.a, 4);
                String str2 = "";
                if (ABAddEmojiUploadOpt.LIZ() && emoji != null) {
                    if (availableUploadPath == null) {
                        availableUploadPath = "";
                    }
                    UrlModel animateUrl = emoji.getAnimateUrl();
                    if (animateUrl == null || (uri3 = animateUrl.getUri()) == null) {
                        uri3 = "";
                    }
                    UrlModel animateUrl2 = emoji.getAnimateUrl();
                    if (animateUrl2 == null || (uri4 = animateUrl2.getUri()) == null) {
                        uri4 = "";
                    }
                    String md5 = emoji.getMd5();
                    if (md5 != null) {
                        str2 = md5;
                    }
                    int height = emoji.getHeight();
                    int width = emoji.getWidth();
                    String animateType = emoji.getAnimateType();
                    if (animateType == null) {
                        animateType = "jpeg";
                    }
                    arrayList.add(new C1741790vJm(availableUploadPath, uri3, uri4, str2, height, width, animateType, 128));
                } else {
                    if (!ABAddEmojiUploadOpt.LIZ() && (str = c1743540vMb.d) != null) {
                        availableUploadPath = str;
                    }
                    EmojiServiceProxy.get().LJIILLIIL();
                    String strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(availableUploadPath);
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    if (availableUploadPath == null) {
                        availableUploadPath = "";
                    }
                    UrlModel urlModel = c1743540vMb.c;
                    if (urlModel == null || (uri = urlModel.getUri()) == null) {
                        uri = "";
                    }
                    UrlModel urlModel2 = c1743540vMb.c;
                    if (urlModel2 != null && (uri2 = urlModel2.getUri()) != null) {
                        str2 = uri2;
                    }
                    arrayList.add(new C1741790vJm(availableUploadPath, uri, str2, strLIZLLL, 0, 0, null, ReportExperiment.MASK_REPORT));
                }
            }
        }
        return arrayList;
    }

    public static final Object call$37(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Message message;
        List list = (List) aCallableS421S0100000_34.l0;
        if (C1748690vUu.LIZIZ(list)) {
            if (list != null) {
                message = (Message) list.get(0);
            } else {
                message = null;
            }
            C1726890uvk.LJ(message);
        }
        if (!ABContentParseOptExperiment.LIZ() && !ImContentParseExp.LIZ()) {
            C1726800uvb.LIZIZ((List) aCallableS421S0100000_34.l0);
        }
        C1726810uvc c1726810uvc = RedirectTrafficTipsLogic.Companion;
        List list2 = (List) aCallableS421S0100000_34.l0;
        c1726810uvc.getClass();
        C1726810uvc.LIZ(list2);
        ReportMsgUtil.LIZIZ((List) aCallableS421S0100000_34.l0);
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        IMWidgetManager.LJI((List) aCallableS421S0100000_34.l0);
        C20553215Nv.LIZIZ.LJJIII().LJIIL((List) aCallableS421S0100000_34.l0);
        IMModuleTag iMModuleTag = IMModuleTag.SYNCHRONIZER;
        StringBuilder sb = new StringBuilder("onGetMessage: ");
        List<Message> list3 = (List) aCallableS421S0100000_34.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (Message message2 : list3) {
            arrayList.add(new Pair(Long.valueOf(message2.getMsgId()), Long.valueOf(message2.getCreatedAt())));
        }
        sb.append(arrayList);
        IMLog2.LIZ(iMModuleTag, sb.toString(), null);
        C20553215Nv.LIZIZ.LJJIL("onGetMessage", (List) aCallableS421S0100000_34.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        List list = (List) aCallableS421S0100000_34.l0;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<SpecialInfo> listLIZJ = ((SpecialKeywordConf) it.next()).LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZJ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C1736060vAX.LIZIZ((SpecialInfo) it2.next()));
            }
            try {
                IMLog.LIZ("MagicTextResourceDownloadManager reverse files--->  " + arrayList2);
                ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                String strLIZJ = C1737230vCQ.LIZJ("special_magic_text");
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
                File[] fileArrListFiles = new File(strLIZJ).listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (File file : fileArrListFiles) {
                        if (!arrayList2.contains(file.getName())) {
                            arrayList3.add(file);
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        File file2 = (File) it3.next();
                        IMLog.LIZ("MagicTextResourceDownloadManager delete file--->   " + file2.getName());
                        C0HQ8.LJI(file2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.MagicTextResourceDownloadManager$tryDeleteLegacySpecialInfoFile$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                IMLog.LIZJ("MagicTextResourceDownloadManager delete file error! ".concat(message));
            }
            C1754050vdY.LJ().LIZ.storeLong("key_im_last_special_info_file_clean_time", System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$12(Y.ACallableS421S0100000_34 r8) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LJIILLIIL
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L100
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r1 = (com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader) r1
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r1.LJIIIZ
            if (r0 == 0) goto L100
            java.util.concurrent.CopyOnWriteArraySet<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r1.LIZ
            int r0 = r0.size()
            if (r0 <= 0) goto L100
            r1 = 1
        L17:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " observeDataChanged size "
            r2.append(r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r0 = (com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader) r0
            java.util.concurrent.CopyOnWriteArraySet<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r0.LIZ
            int r0 = r0.size()
            r2.append(r0)
            java.lang.String r0 = ", lastNotifySize "
            r2.append(r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r0 = (com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader) r0
            int r0 = r0.LJI
            r2.append(r0)
            java.lang.String r0 = ", canNotifyInteractiveEmojiPanel "
            r2.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LJIILLIIL
            r2.append(r0)
            java.lang.String r0 = ", needUpdate "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", forceUpdate "
            r2.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourceUpdateSetting.LIZ()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r1 != 0) goto L70
            boolean r0 = com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourceUpdateSetting.LIZ()
            if (r0 != 0) goto L70
            java.lang.String r0 = "observeDataChanged,notify fail"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
        L6d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L70:
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r1 = (com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader) r1
            java.util.concurrent.CopyOnWriteArraySet<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r1.LIZ
            int r0 = r0.size()
            r1.LJI = r0
            java.lang.Object r7 = r8.l0
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r7 = (com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader) r7
            java.util.concurrent.CopyOnWriteArrayList<X.0vH7> r0 = r7.LIZJ
            java.util.Iterator r8 = r0.iterator()
        L86:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r4 = r8.next()
            X.0vH7 r4 = (X.InterfaceC1740140vH7) r4
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.emoji.experiment.AbInteractiveEmojiLoadOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r6) goto Lfd
            java.util.List r1 = r7.LJIILL()
        La4:
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        Lb3:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r0 = (com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource) r0
            com.ss.android.ugc.aweme.emoji.model.Emoji r0 = com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LIZIZ(r0, r5)
            r2.add(r0)
            goto Lb3
        Lc7:
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r7.LJIIIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.put(r0, r3)
            java.lang.String r0 = "INTERACTIVE"
            r2.put(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "observeDataChanged emoji size "
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r4.LJFF(r2)
            goto L86
        Lfd:
            java.util.concurrent.CopyOnWriteArraySet<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r1 = r7.LIZ
            goto La4
        L100:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS421S0100000_34.call$12(Y.ACallableS421S0100000_34):java.lang.Object");
    }

    public static final Object call$29(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Integer intOrNull;
        int iIntValue;
        Integer value;
        int length;
        Object next;
        PlogItemBaseContent realContent;
        PlogStreamContent plogStreamContent;
        C1746720vRj c1746720vRj = (C1746720vRj) aCallableS421S0100000_34.l0;
        c1746720vRj.getClass();
        StreamRepository.LJFF.put(c1746720vRj.LIZ.getConversationId(), C1708980uSr.LJIIIIZZ(c1746720vRj.LIZ));
        Message message = c1746720vRj.LIZ;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("ai_stream_request_time");
        PlogItemBaseContent realContent2 = null;
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        boolean z = false;
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 3) {
            c1746720vRj.LIZIZ.onNext(3);
        } else {
            c1746720vRj.LJIIJ = (PlogElement) CollectionsKt___CollectionsKt.lastOrNull((List) c1746720vRj.LJFF);
            C1746740vRl c1746740vRl = c1746720vRj.LJIILL;
            boolean z2 = true;
            if (c1746740vRl.LIZIZ == 0) {
                c1746740vRl.LIZIZ = 2;
                Iterator it = ((ArrayList) c1746740vRl.LJI.LJFF).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((PlogElement) next).isStreamElement()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PlogElement plogElement = (PlogElement) next;
                if (plogElement != null) {
                    realContent = plogElement.getRealContent();
                } else {
                    realContent = null;
                }
                if ((realContent instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent) != null) {
                    c1746740vRl.LIZJ = ((ArrayList) c1746740vRl.LJI.LJFF).indexOf(plogElement);
                    c1746740vRl.LIZIZ(plogStreamContent);
                } else {
                    c1746740vRl.LIZJ = -1;
                    c1746740vRl.LIZIZ = 1;
                    c1746740vRl.LJI.LIZJ.onNext(new C780340UcX("", -1, true, true));
                }
            }
            synchronized (c1746720vRj) {
                Integer value2 = c1746720vRj.LIZIZ.getValue();
                if ((value2 == null || value2.intValue() != 1) && ((value = c1746720vRj.LIZIZ.getValue()) == null || value.intValue() != 3)) {
                    c1746720vRj.LIZIZ.onNext(1);
                    C1708980uSr.LJIJI(c1746720vRj.LIZ);
                    PlogElement plogElement2 = (PlogElement) CollectionsKt___CollectionsKt.lastOrNull((List) c1746720vRj.LJFF);
                    if (plogElement2 != null) {
                        realContent2 = plogElement2.getRealContent();
                    }
                    if (realContent2 instanceof PlogStreamContent) {
                        PlogThunkFetcherBackend plogThunkFetcherBackend = c1746720vRj.LJIIZILJ;
                        String streamString = ((PlogStreamContent) realContent2).getStreamString();
                        if (streamString != null) {
                            length = streamString.length();
                        } else {
                            length = 0;
                        }
                        int size = c1746720vRj.LJII.size();
                        int iMax = Math.max(((ArrayList) c1746720vRj.LJFF).size() - 1, 0);
                        if (iIntValue > 0) {
                            z = true;
                        }
                        plogThunkFetcherBackend.LIZJ(length, size, iMax, z);
                    } else {
                        PlogThunkFetcherBackend plogThunkFetcherBackend2 = c1746720vRj.LJIIZILJ;
                        int size2 = c1746720vRj.LJII.size();
                        int iMax2 = Math.max(((ArrayList) c1746720vRj.LJFF).size(), 0);
                        if (iIntValue <= 0) {
                            z2 = false;
                        }
                        plogThunkFetcherBackend2.LIZJ(0, size2, iMax2, z2);
                    }
                }
            }
        }
        C1746720vRj c1746720vRj2 = (C1746720vRj) aCallableS421S0100000_34.l0;
        BehaviorSubject<C780340UcX> behaviorSubject = c1746720vRj2.LIZJ;
        BehaviorSubject<Integer> behaviorSubject2 = c1746720vRj2.LIZIZ;
        final AFLambdaS432S0000000_19 aFLambdaS432S0000000_19 = AFLambdaS432S0000000_19.get$arr$(15);
        return Observable.combineLatest(behaviorSubject, behaviorSubject2, new BiFunction(aFLambdaS432S0000000_19) { // from class: X.0vRw
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS432S0000000_19, "function");
                this.LIZ = aFLambdaS432S0000000_19;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v32, types: [X.0ujr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0ujq, java.lang.Object] */
    public static final Object call$34(ACallableS421S0100000_34 aCallableS421S0100000_34) throws JSONException, NumberFormatException {
        String strLJIIJJI;
        String strLJIIJJI2;
        String strLJIIJJI3;
        String str;
        String str2;
        Integer num;
        String string;
        C1719500ujp c1719500ujp;
        if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(((C1719490ujo) aCallableS421S0100000_34.l0).LIZ)) {
            return new InfoOtherResponse();
        }
        C1719490ujo c1719490ujo = (C1719490ujo) aCallableS421S0100000_34.l0;
        String str3 = "";
        if (!c1719490ujo.LJI) {
            strLJIIJJI = "";
        } else {
            long j = Long.parseLong(c1719490ujo.LIZ);
            long j2 = ((C1719490ujo) aCallableS421S0100000_34.l0).LJFF;
            ?? r4 = new Object() { // from class: X.0ujq
                public static final /* synthetic */ int LIZJ = 0;

                @SerializedName("group_id")
                public Long LIZ = 0L;

                @SerializedName("read_index")
                public Long LIZIZ = 0L;

                public final Long LIZ() {
                    return this.LIZ;
                }

                public final Long LIZIZ() {
                    return this.LIZIZ;
                }

                public final String toString() {
                    return GsonUtil.LJIIJJI(this);
                }

                public final void LIZJ(Long l) {
                    this.LIZ = l;
                }

                public final void LIZLLL(Long l) {
                    this.LIZIZ = l;
                }
            };
            r4.LIZJ(Long.valueOf(j));
            r4.LIZLLL(Long.valueOf(j2 / 1000));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("build request groupId ");
            sb.append(r4.LIZ());
            sb.append(" readIndex ");
            sb.append(r4.LIZIZ());
            sb.append(' ');
            IMLog.i("UnReadCouponRequest", StringBuilderCache.release(sb));
            strLJIIJJI = GsonUtil.LJIIJJI(r4);
        }
        C1719490ujo c1719490ujo2 = (C1719490ujo) aCallableS421S0100000_34.l0;
        if (!c1719490ujo2.LJII) {
            strLJIIJJI2 = "";
        } else {
            long j3 = Long.parseLong(c1719490ujo2.LIZ);
            ?? r1 = new Object() { // from class: X.0ujr
                public static final /* synthetic */ int LIZIZ = 0;

                @SerializedName("group_id")
                public Long LIZ = 0L;

                public final String toString() {
                    return GsonUtil.LJIIJJI(this);
                }

                public final void LIZ(Long l) {
                    this.LIZ = l;
                }
            };
            r1.LIZ(Long.valueOf(j3));
            strLJIIJJI2 = GsonUtil.LJIIJJI(r1);
        }
        C1719490ujo c1719490ujo3 = (C1719490ujo) aCallableS421S0100000_34.l0;
        if (!c1719490ujo3.LJIIIIZZ || (c1719500ujp = c1719490ujo3.LJIIJ) == null || (strLJIIJJI3 = GsonUtil.LJIIJJI(c1719500ujp)) == null) {
            strLJIIJJI3 = "";
        }
        C1719490ujo c1719490ujo4 = (C1719490ujo) aCallableS421S0100000_34.l0;
        if (c1719490ujo4.LJIIIZ) {
            GroupNoticeIntensifyRequest groupNoticeIntensifyRequest = c1719490ujo4.LJIIJJI;
            if (groupNoticeIntensifyRequest != null && (string = groupNoticeIntensifyRequest.toString()) != null) {
                str3 = string;
            }
        } else {
            str3 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("im_fans_group_set_bottom_and_mute", "0");
        jSONObject.put("im_group_auto_message_reverse_owner", ProfileManager.VERSION);
        jSONObject.put("im_group_auto_message_reverse_member", ProfileManager.VERSION);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("conversation/info/other: req###\n couponParams:");
        sb2.append(strLJIIJJI);
        sb2.append(",urgeParams:");
        sb2.append(strLJIIJJI2);
        sb2.append(",mileStoneParams:");
        sb2.append(strLJIIJJI3);
        sb2.append(",groupId: ");
        sb2.append(((C1719490ujo) aCallableS421S0100000_34.l0).LIZ);
        sb2.append(", promptBody:null,announcementParams:");
        sb2.append(str3);
        sb2.append(",groupRequeFollowParams: ");
        ((C1719490ujo) aCallableS421S0100000_34.l0).getClass();
        sb2.append((String) null);
        IMLog.i(StringBuilderCache.release(sb2));
        C548850LXs c548850LXsLIZ = C548840LXr.LIZ(C1723450uqC.LIZ().LJII(((C1719490ujo) aCallableS421S0100000_34.l0).LIZ));
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("info/other group req ");
        sb3.append(c548850LXsLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        long j4 = Long.parseLong(((C1719490ujo) aCallableS421S0100000_34.l0).LIZ);
        C1719490ujo c1719490ujo5 = (C1719490ujo) aCallableS421S0100000_34.l0;
        boolean z = c1719490ujo5.LJ;
        String str4 = c1719490ujo5.LIZ;
        String strLJI = C1855070yGU.LIZIZ.LJI().LJI(((C1719490ujo) aCallableS421S0100000_34.l0).LIZ, true);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        String str5 = ((C1719490ujo) aCallableS421S0100000_34.l0).LIZ;
        IMKevaConfig.Companion.getClass();
        long groupPFPConversationGlobalVersion = C1750190vXK.LIZ().getGroupPFPConversationGlobalVersion(str5);
        if (c548850LXsLIZ != null) {
            str = c548850LXsLIZ.LIZ;
            str2 = c548850LXsLIZ.LIZIZ;
            num = c548850LXsLIZ.LIZJ;
        } else {
            str = null;
            str2 = null;
            num = null;
        }
        return chatRoomApi.queryGroupChatInfoOther(strLJIIJJI, strLJIIJJI2, strLJIIJJI3, j4, z, 2, str4, null, str3, null, 0, null, null, null, null, strLJI, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 0, groupPFPConversationGlobalVersion, str, str2, num, Integer.valueOf(IMSendMsgWithNlExp.LIZ() ? 1 : 0), null).get();
    }

    public static final Object call$56(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        IMUser iMUserLJIJJLI;
        String strLIZIZ;
        String strLIZIZ2;
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        Conversation conversation = (Conversation) aCallableS421S0100000_34.l0;
        if (conversation != null && ImSceneSayHelloExperiment.LIZ() && ((conversation.isGroupChat() || conversation.isSingleChat()) && ImSceneSayHelloHelper.LJIIIIZZ(conversation))) {
            if (conversation.isGroupChat()) {
                if (ImSceneSayHelloExperiment.LIZ()) {
                    SceneSayHelloInfo.LIZLLL.getClass();
                    SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
                    if (sceneSayHelloInfoLIZ != null) {
                        int i = sceneSayHelloInfoLIZ.LIZIZ;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    strLIZIZ2 = C0FEA.LIZ(R.string.__res_0x7f1148c8);
                                } else {
                                    strLIZIZ2 = C0FEA.LIZIZ(R.string.__res_0x7f1148c9, "他们");
                                }
                            } else {
                                strLIZIZ2 = C0FEA.LIZIZ(R.string.__res_0x7f1148c5, "他们");
                            }
                        } else {
                            strLIZIZ2 = C0FEA.LIZIZ(R.string.__res_0x7f1148cb, "他们");
                        }
                        SystemContent systemContent = new SystemContent();
                        systemContent.setType(NitaOptAB.OPEN_ALL);
                        systemContent.setTips(strLIZIZ2);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("insert_notice_overtime_key", String.valueOf(sceneSayHelloInfoLIZ.LIZJ));
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                        builderLIZ.conversation(conversation);
                        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                        builderLIZ.msgType(1);
                        builderLIZ.LIZ.localExt = linkedHashMap;
                        Message messageBuild = builderLIZ.build();
                        messageBuild.setMsgStatus(2);
                        CommonExtKt.addMessage(messageBuild, null);
                    }
                }
                ImSceneSayHelloHelper.LJIILIIL(conversation);
            } else if (conversation.isSingleChat()) {
                if (ImSceneSayHelloExperiment.LIZ() && conversation.isSingleChat()) {
                    SceneSayHelloInfo.LIZLLL.getClass();
                    SceneSayHelloInfo sceneSayHelloInfoLIZ2 = C1737680vD9.LIZ(conversation);
                    if (sceneSayHelloInfoLIZ2 != null && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "addNoticeMessage")) != null) {
                        String gender = PlatformAbility.LIZIZ.getRelation().LJJI(iMUserLJIJJLI, true, true, false);
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        Map<String, String> map2 = ImSceneSayHelloHintExperiment.LIZ;
                        String type = String.valueOf(sceneSayHelloInfoLIZ2.LIZIZ);
                        Intrinsics.checkNotNullParameter(type, "type");
                        Map map3 = (Map) ImSceneSayHelloHintExperiment.LIZIZ.getValue();
                        if (map3 != null) {
                            strLIZIZ = (String) map3.get(type);
                        } else {
                            strLIZIZ = null;
                        }
                        if (!TextUtils.isEmpty(strLIZIZ)) {
                            Intrinsics.checkNotNull(strLIZIZ);
                        } else {
                            int i2 = sceneSayHelloInfoLIZ2.LIZIZ;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1148c6, gender);
                                    } else {
                                        strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1148c9, gender);
                                    }
                                } else {
                                    strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1148c5, gender);
                                }
                            } else {
                                strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1148cb, gender);
                            }
                        }
                        SystemContent systemContent2 = new SystemContent();
                        systemContent2.setType(NitaOptAB.OPEN_ALL);
                        systemContent2.setTips(strLIZIZ);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("insert_notice_overtime_key", String.valueOf(sceneSayHelloInfoLIZ2.LIZJ));
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ2 = C20437114rG.LIZIZ.LIZ();
                        builderLIZ2.conversation(conversation);
                        builderLIZ2.content(GsonUtil.LJIIJJI(systemContent2));
                        builderLIZ2.msgType(1);
                        builderLIZ2.LIZ.localExt = linkedHashMap2;
                        Message messageBuild2 = builderLIZ2.build();
                        messageBuild2.setMsgStatus(2);
                        CommonExtKt.addMessage(messageBuild2, null);
                    }
                }
                ImSceneSayHelloHelper.LJIILIIL(conversation);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$57(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        File[] fileArrListFiles;
        Integer numValueOf;
        C967770bBM c967770bBM = (C967770bBM) aCallableS421S0100000_34.l0;
        if (!C1742410vKm.LIZIZ && C1742410vKm.LIZJ <= 3) {
            int iLIZLLL = c967770bBM.LIZLLL();
            String strLIZJ = c967770bBM.LIZJ();
            long jLIZIZ = c967770bBM.LIZIZ();
            if (iLIZLLL >= 0 && strLIZJ != null && strLIZJ.length() != 0 && jLIZIZ >= 0) {
                C1742410vKm.LIZIZ = true;
                if (System.currentTimeMillis() - C1739920vGl.LIZ().LIZIZ.getLong("key_last_clear_animate_system_emoji_time", 0L) >= 86400000) {
                    File[] fileArrListFiles2 = new File(C1742410vKm.LIZ()).listFiles();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start clearOldResources: list = ");
                    if (fileArrListFiles2 != null) {
                        numValueOf = Integer.valueOf(fileArrListFiles2.length);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    IMLog.i("AnimationSmallEmojiManager", StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    if (fileArrListFiles2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (File file : fileArrListFiles2) {
                            if (file.isDirectory()) {
                                arrayList2.add(file);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            File file2 = (File) it.next();
                            int iLIZ = C0G0H.LIZ(file2.getName());
                            if (iLIZ > 0 && iLIZ < iLIZLLL) {
                                String absolutePath = file2.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                arrayList.add(absolutePath);
                            }
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        if (C0HQ8.LJIILL(str)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("clearOldResources clearSpecial,path ");
                            sb2.append(str);
                            IMLog.i("AnimationSmallEmojiManager", StringBuilderCache.release(sb2));
                            C0HQ8.LJII(str);
                        }
                    }
                    C1739920vGl.LIZ().LIZIZ.edit().putLong("key_last_clear_animate_system_emoji_time", System.currentTimeMillis()).commit();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C1742410vKm.LIZ());
                sb3.append(iLIZLLL);
                sb3.append('/');
                String strRelease = StringBuilderCache.release(sb3);
                File file3 = new File(strRelease);
                if (file3.exists() && file3.isDirectory() && (fileArrListFiles = file3.listFiles()) != null && fileArrListFiles.length > 0) {
                    IMLog.i("AnimationSmallEmojiManager", "animate resource has download");
                    C1742410vKm.LIZIZ = false;
                } else {
                    C1742410vKm.LIZJ++;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("animate_resource_");
                    sb4.append(iLIZLLL);
                    final String strRelease2 = StringBuilderCache.release(sb4);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    C1737480vCp c1737480vCp = new C1737480vCp();
                    c1737480vCp.LIZIZ = strLIZJ;
                    c1737480vCp.LIZJ = C1742410vKm.LIZ();
                    c1737480vCp.LIZLLL = strRelease2;
                    c1737480vCp.LJFF = true;
                    c1737480vCp.LJI = strRelease;
                    c1737480vCp.LJIIIIZZ = new InterfaceC1737520vCt() { // from class: X.0vKi
                        @Override // X.InterfaceC1737520vCt
                        public final void unZipFailed() {
                            booleanRef.element = false;
                            C1742410vKm.LIZIZ = false;
                            IMLog.i("AnimationSmallEmojiManager", "unzip failed");
                        }

                        @Override // X.InterfaceC1737520vCt
                        public final void unZipSucceed(String str2) {
                            booleanRef.element = true;
                            IMLog.i("AnimationSmallEmojiManager", "unzip success");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(C1742410vKm.LIZ());
                            sb5.append(strRelease2);
                            C0HQ8.LJII(StringBuilderCache.release(sb5));
                            C1742410vKm.LIZIZ = false;
                        }
                    };
                    c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.0vKk
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            IMLog.i("AnimationSmallEmojiManager", "downloadSpecialResources download onCanceled");
                            C1742410vKm.LIZIZ = false;
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                            IMLog.i("AnimationSmallEmojiManager", "downloadSpecialResources download success");
                            booleanRef2.element = true;
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            IMLog.i("AnimationSmallEmojiManager", "downloadSpecialResources download onFailed");
                            C1742410vKm.LIZIZ = false;
                        }
                    };
                    boolean zLIZ = C1737470vCo.LIZ(c1737480vCp, "animation_small_emoji_manager");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("downloadSpecialResources start, startDownload ");
                    sb5.append(zLIZ);
                    IMLog.i("AnimationSmallEmojiManager", StringBuilderCache.release(sb5));
                }
            } else {
                IMLog.i("AnimationSmallEmojiManager", "animate resource is Invalid");
            }
        } else {
            IMLog.i("AnimationSmallEmojiManager", "animate resource isLoading");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$61(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        Map mapMapOf;
        Object objValueOf;
        Object objValueOf2;
        if (Random.Default.nextInt(100) / 100 <= ((Number) AbIMChatRoomPreloadReportSetting.LIZ.getValue()).floatValue()) {
            Collection<C1715670ude> collectionValues = ((C1715600udX) aCallableS421S0100000_34.l0).LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            C1715600udX c1715600udX = (C1715600udX) aCallableS421S0100000_34.l0;
            for (C1715670ude c1715670ude : collectionValues) {
                String str = "0";
                if (c1715670ude.LIZLLL > 0) {
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("task_name", c1715670ude.LIZ);
                    pairArr[1] = TuplesKt.to("cost_time", String.valueOf(c1715670ude.LIZLLL - c1715670ude.LIZIZ));
                    pairArr[2] = TuplesKt.to("diff_time", String.valueOf(c1715670ude.LJ - c1715670ude.LIZLLL));
                    if (c1715670ude.LJ > c1715670ude.LIZLLL) {
                        str = ProfileManager.VERSION;
                    }
                    pairArr[3] = TuplesKt.to("success", str);
                    mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                } else {
                    mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("task_name", c1715670ude.LIZ), TuplesKt.to("cost_time", "0"), TuplesKt.to("success", "0"));
                }
                C1866710yZG.LJFF("im_preload_task_execute", mapMapOf);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload task report cid:");
                sb.append(c1715600udX.LIZ);
                sb.append(" name:");
                sb.append(c1715670ude.LIZ);
                sb.append(" coast:");
                sb.append(c1715670ude.LIZLLL - c1715670ude.LIZJ);
                sb.append(" schedule time: ");
                long j = c1715670ude.LIZJ;
                if (j > 0) {
                    objValueOf = Long.valueOf(j - c1715670ude.LIZIZ);
                } else {
                    objValueOf = "not schedule";
                }
                sb.append(objValueOf);
                sb.append(" start:");
                sb.append(c1715670ude.LIZIZ);
                sb.append(" diffTime:");
                sb.append(c1715670ude.LJ - c1715670ude.LIZIZ);
                sb.append(" consume:");
                sb.append(c1715670ude.LJ);
                sb.append(" preload hit:");
                long j2 = c1715670ude.LIZLLL;
                if (j2 > 0) {
                    objValueOf2 = Long.valueOf(c1715670ude.LJ - j2);
                } else {
                    objValueOf2 = "not run";
                }
                sb.append(objValueOf2);
                IMLog.i("IMPreloadManager", StringBuilderCache.release(sb));
                c1715670ude.LIZIZ = 0L;
                c1715670ude.LIZJ = 0L;
                c1715670ude.LIZLLL = 0L;
                c1715670ude.LJ = 0L;
                c1715670ude.LJFF = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS421S0100000_34 aCallableS421S0100000_34) {
        long j;
        C1738380vEH c1738380vEH = InputMobMonitor.LIZ;
        Object systemService = C1740710vI2.LIZJ().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((WindowManager) systemService).getDefaultDisplay().getRefreshRate());
        if (iRoundToInt <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh rate is lower than 0, ");
            sb.append(iRoundToInt);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        } else {
            List listSorted = CollectionsKt___CollectionsKt.sorted(((C1738380vEH) aCallableS421S0100000_34.l0).LJ);
            long j2 = 1000000;
            long jLongValue = (((Number) CollectionsKt___CollectionsKt.last(listSorted)).longValue() - ((Number) CollectionsKt___CollectionsKt.first(listSorted)).longValue()) / j2;
            long j3 = iRoundToInt;
            long j4 = 1000 / j3;
            long j5 = 0;
            long j6 = 0;
            long j7 = 0;
            int i = 0;
            for (Object obj : listSorted) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                long jLongValue2 = ((Number) obj).longValue();
                if (i != 0) {
                    long jLongValue3 = (jLongValue2 - ((Number) listSorted.get(i - 1)).longValue()) / j2;
                    if (jLongValue3 >= j4 && jLongValue3 > 3 * j4) {
                        j7++;
                        long j8 = jLongValue3 - j4;
                        j5 += j8;
                        j6 += j8 / j4;
                    }
                }
                i = i2;
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("hitch_time", String.valueOf(j7)), TuplesKt.to("fps", String.valueOf((listSorted.size() * 1000) / jLongValue)), TuplesKt.to("hitch_duration", String.valueOf(j5)), TuplesKt.to("hitch_radio", String.valueOf((int) ((j5 * 1000.0d) / jLongValue))), TuplesKt.to("drop_frame_cnt", String.valueOf(j6)), TuplesKt.to("drop_frame_radio", String.valueOf((int) (((j3 * j6) * 1000) / jLongValue))), TuplesKt.to("duration", String.valueOf(jLongValue)), TuplesKt.to("frame_cnt", String.valueOf(((C1738380vEH) aCallableS421S0100000_34.l0).LJ.size())), TuplesKt.to("text_size", String.valueOf(((C1738380vEH) aCallableS421S0100000_34.l0).LJFF)), TuplesKt.to("set_text_from", ((C1738380vEH) aCallableS421S0100000_34.l0).LJI), TuplesKt.to("chat_type", String.valueOf(((C1738380vEH) aCallableS421S0100000_34.l0).LJIIIIZZ)), TuplesKt.to("refresh_rate", String.valueOf(iRoundToInt)), TuplesKt.to("input_time", String.valueOf(((C1738380vEH) aCallableS421S0100000_34.l0).LIZLLL)));
            C1738380vEH c1738380vEH2 = (C1738380vEH) aCallableS421S0100000_34.l0;
            C1738380vEH c1738380vEH3 = InputMobMonitor.LIZ;
            long j9 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
            long j10 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            double dLJIIL = InputMobMonitor.LIZIZ().LJIIL();
            double dLJIIIZ = InputMobMonitor.LIZIZ().LJIIIZ();
            int batteryLevel = InputMobMonitor.LIZIZ().getBatteryLevel();
            float fLIZIZ = InputMobMonitor.LIZIZ().LIZIZ();
            boolean zLIZ = InputMobMonitor.LIZIZ().LIZ();
            int iLIZJ = InputMobMonitor.LIZIZ().LIZJ();
            linkedHashMap.put("cpu_rate", String.valueOf(dLJIIL));
            linkedHashMap.put("cpu_speed", String.valueOf(dLJIIIZ));
            linkedHashMap.put("memory_usage", String.valueOf((j10 - j9) / j10));
            linkedHashMap.put("max_memory", String.valueOf(j10));
            linkedHashMap.put("gc_count", String.valueOf(C1262180iqD.LJ() - c1738380vEH2.LJII));
            linkedHashMap.put("batteryLevel", String.valueOf(batteryLevel));
            linkedHashMap.put("battery_temperature", String.valueOf(fLIZIZ));
            linkedHashMap.put("is_charging", String.valueOf(zLIZ));
            linkedHashMap.put("is_power_save_mode", String.valueOf(iLIZJ));
            mapMutableMapOf.putAll(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, C1738420vEL> entry : c1738380vEH2.LIZJ.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry.getKey());
                sb2.append("_cnt");
                linkedHashMap2.put(StringBuilderCache.release(sb2), String.valueOf(entry.getValue().LIZLLL));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(entry.getKey());
                sb3.append("_duration");
                linkedHashMap2.put(StringBuilderCache.release(sb3), String.valueOf(entry.getValue().LIZJ / j2));
            }
            mapMutableMapOf.put("actions", FormatExtensionKtKt.toJSONString(linkedHashMap2));
            long j11 = 0;
            for (C1738420vEL c1738420vEL : c1738380vEH2.LIZJ.values()) {
                List<String> listLJI = C1734750v8Q.LIZ.LJI();
                if (listLJI != null && listLJI.contains(c1738420vEL.LIZ)) {
                    j = c1738420vEL.LIZJ / j2;
                } else {
                    j = 0;
                }
                j11 += j;
            }
            mapMutableMapOf.put("total_actions_duration", String.valueOf(j11));
            C1866710yZG.LJFF("im_keyboard_cost", mapMutableMapOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0345  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$49(Y.ACallableS421S0100000_34 r15) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS421S0100000_34.call$49(Y.ACallableS421S0100000_34):java.lang.Object");
    }

    public ACallableS421S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS421S0100000_34(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS421S0100000_34(List list, List<AudioEmoji> list2) {
        this.$t = list2;
        switch (list2) {
            case 6:
            case 10:
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
            case 49:
            case 60:
                this.l0 = list;
                break;
            default:
                this.l0 = list;
                break;
        }
    }
}
