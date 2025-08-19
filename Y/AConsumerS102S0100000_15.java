package Y;

import X.AbstractC1443570nYm;
import X.AbstractC650230PVq;
import X.AbstractC659440Pn1;
import X.AbstractSurfaceHolderCallbackC657340Pjd;
import X.C0C07;
import X.C0C58;
import X.C0PCZ;
import X.C0PDC;
import X.C0PQ7;
import X.C0PQ8;
import X.C0PQ9;
import X.C0PQD;
import X.C0PRG;
import X.C0PS0;
import X.C0PS9;
import X.C0PSE;
import X.C0PSZ;
import X.C0PV9;
import X.C0PVZ;
import X.C0PW4;
import X.C0PWP;
import X.C0PWW;
import X.C0PX2;
import X.C0PX7;
import X.C0PXB;
import X.C0PY2;
import X.C0PYJ;
import X.C0Q3K;
import X.C0Q7A;
import X.C0Q7F;
import X.C0Q7G;
import X.C0Q96;
import X.C0Q97;
import X.C0QC0;
import X.C0QCN;
import X.C1430760nE7;
import X.C1431860nFt;
import X.C1433350nII;
import X.C1433580nIf;
import X.C1434340nJt;
import X.C1435400nLb;
import X.C1439550nSI;
import X.C1439560nSJ;
import X.C1444840nap;
import X.C1483580obJ;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C269950AbG;
import X.C270180Abd;
import X.C271180AdF;
import X.C297100Bdx;
import X.C307620Buv;
import X.C307660Buz;
import X.C312290C5w;
import X.C317200COt;
import X.C637810OtE;
import X.C639520Ovz;
import X.C645140PCb;
import X.C648300POf;
import X.C648350POk;
import X.C648360POl;
import X.C649240PRv;
import X.C650040PUx;
import X.C651130PZc;
import X.C651320PZv;
import X.C651330PZw;
import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import X.C655200PgB;
import X.C659490Pn6;
import X.C659500Pn7;
import X.C661500PqL;
import X.C666800Pyt;
import X.C667960Q1v;
import X.C669130Q6i;
import X.C670480QBn;
import X.C670510QBq;
import X.C670520QBr;
import X.C672100QHt;
import X.C672140QHx;
import X.C672690QKa;
import X.C672720QKd;
import X.C672730QKe;
import X.C672760QKh;
import X.C672800QKl;
import X.HandlerThreadC672160QHz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC2399651Iq0;
import X.InterfaceC281100AtF;
import X.InterfaceC317250COy;
import X.InterfaceC637860OtJ;
import X.InterfaceC649360PSh;
import X.InterfaceC655010Pfs;
import X.InterfaceC670560QBv;
import X.InterfaceC670570QBw;
import X.InterfaceC672630QJu;
import X.InterfaceC672830QKo;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.VideoBroadcastStreamFragment;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.view.CommonOrderSongDialog;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonLinkSeatWindowView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.AudienceSingFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvEchoChecker;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol.KtvComponentControlTopBarWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol.TopChallengeFunctionItem;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience.AudienceKtvComponentStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.DragLinearLayout;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMidiSurfaceView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusOrderSongButton;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvControlAreaWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvMidiWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AConsumerS102S0100000_15 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$101(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$103(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$104(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$108(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$109(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$111(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$116(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$117(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$118(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$119(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$120(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$121(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$122(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$123(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$124(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$125(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$126(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$127(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$128(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$130(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$132(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$133(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$134(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$135(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$136(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$137(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$138(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$139(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$140(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$141(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$142(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$143(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$144(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$145(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$147(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$148(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$149(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$150(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$151(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$152(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$153(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$154(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$155(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$156(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$157(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$158(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$159(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$160(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$161(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$162(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$163(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$164(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$165(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$166(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$167(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$168(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$169(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$170(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$171(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$172(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$173(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$174(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$175(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$176(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$178(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$179(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$180(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$181(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$182(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$184(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$186(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$188(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$189(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$190(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$192(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$195(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$196(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$197(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$199(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$200(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$201(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$202(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$203(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$205(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$206(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$207(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$208(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$21(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$210(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$211(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$212(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$214(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$217(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$218(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$219(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$220(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$221(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$222(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$223(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$224(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$226(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$227(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$228(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$229(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$235(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$237(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$239(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$241(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$242(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$243(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$244(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$246(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$248(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$25(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$252(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$253(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$256(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$257(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$259(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$26(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$260(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$263(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$265(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$266(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$267(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$268(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$270(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$272(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$273(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$277(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$278(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$279(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$280(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$281(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$282(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$285(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$286(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$287(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$294(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$295(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$296(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$297(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$298(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$299(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$300(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$301(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$303(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$304(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$305(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$306(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$307(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$309(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$31(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$311(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$312(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$313(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$314(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$315(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$316(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$317(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$318(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$319(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$320(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$60(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$61(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$64(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$65(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$66(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$67(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$68(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$69(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$70(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$71(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$72(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$73(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$74(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$75(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$78(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$79(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$88(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$90(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$91(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
            case 123:
                accept$123(this, obj);
                break;
            case 124:
                accept$124(this, obj);
                break;
            case 125:
                accept$125(this, obj);
                break;
            case 126:
                accept$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                accept$127(this, obj);
                break;
            case 128:
                accept$128(this, obj);
                break;
            case 129:
                accept$129(this, obj);
                break;
            case 130:
                accept$130(this, obj);
                break;
            case 131:
                accept$131(this, obj);
                break;
            case 132:
                accept$132(this, obj);
                break;
            case 133:
                accept$133(this, obj);
                break;
            case 134:
                accept$134(this, obj);
                break;
            case 135:
                accept$135(this, obj);
                break;
            case 136:
                accept$136(this, obj);
                break;
            case 137:
                accept$137(this, obj);
                break;
            case 138:
                accept$138(this, obj);
                break;
            case 139:
                accept$139(this, obj);
                break;
            case 140:
                accept$140(this, obj);
                break;
            case 141:
                accept$141(this, obj);
                break;
            case 142:
                accept$142(this, obj);
                break;
            case 143:
                accept$143(this, obj);
                break;
            case 144:
                accept$144(this, obj);
                break;
            case 145:
                accept$145(this, obj);
                break;
            case 146:
                accept$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                accept$147(this, obj);
                break;
            case 148:
                accept$148(this, obj);
                break;
            case 149:
                accept$149(this, obj);
                break;
            case 150:
                accept$150(this, obj);
                break;
            case 151:
                accept$151(this, obj);
                break;
            case 152:
                accept$152(this, obj);
                break;
            case 153:
                accept$153(this, obj);
                break;
            case 154:
                accept$154(this, obj);
                break;
            case 155:
                accept$155(this, obj);
                break;
            case 156:
                accept$156(this, obj);
                break;
            case 157:
                accept$157(this, obj);
                break;
            case 158:
                accept$158(this, obj);
                break;
            case 159:
                accept$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                accept$160(this, obj);
                break;
            case 161:
                accept$161(this, obj);
                break;
            case 162:
                accept$162(this, obj);
                break;
            case 163:
                accept$163(this, obj);
                break;
            case 164:
                accept$164(this, obj);
                break;
            case 165:
                accept$165(this, obj);
                break;
            case 166:
                accept$166(this, obj);
                break;
            case 167:
                accept$167(this, obj);
                break;
            case 168:
                accept$168(this, obj);
                break;
            case 169:
                accept$169(this, obj);
                break;
            case 170:
                accept$170(this, obj);
                break;
            case 171:
                accept$171(this, obj);
                break;
            case 172:
                accept$172(this, obj);
                break;
            case 173:
                accept$173(this, obj);
                break;
            case 174:
                accept$174(this, obj);
                break;
            case 175:
                accept$175(this, obj);
                break;
            case 176:
                accept$176(this, obj);
                break;
            case 177:
                accept$177(this, obj);
                break;
            case 178:
                accept$178(this, obj);
                break;
            case 179:
                accept$179(this, obj);
                break;
            case 180:
                accept$180(this, obj);
                break;
            case 181:
                accept$181(this, obj);
                break;
            case 182:
                accept$182(this, obj);
                break;
            case 183:
                accept$183(this, obj);
                break;
            case 184:
                accept$184(this, obj);
                break;
            case 185:
                accept$185(this, obj);
                break;
            case 186:
                accept$186(this, obj);
                break;
            case 187:
                accept$187(this, obj);
                break;
            case 188:
                accept$188(this, obj);
                break;
            case 189:
                accept$189(this, obj);
                break;
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                accept$190(this, obj);
                break;
            case 191:
                accept$191(this, obj);
                break;
            case 192:
                accept$192(this, obj);
                break;
            case 193:
                accept$193(this, obj);
                break;
            case 194:
                accept$194(this, obj);
                break;
            case 195:
                accept$195(this, obj);
                break;
            case 196:
                accept$196(this, obj);
                break;
            case 197:
                accept$197(this, obj);
                break;
            case 198:
                accept$198(this, obj);
                break;
            case 199:
                accept$199(this, obj);
                break;
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                accept$200(this, obj);
                break;
            case 201:
                accept$201(this, obj);
                break;
            case 202:
                accept$202(this, obj);
                break;
            case 203:
                accept$203(this, obj);
                break;
            case 204:
                accept$204(this, obj);
                break;
            case 205:
                accept$205(this, obj);
                break;
            case 206:
                accept$206(this, obj);
                break;
            case 207:
                accept$207(this, obj);
                break;
            case 208:
                accept$208(this, obj);
                break;
            case 209:
                accept$209(this, obj);
                break;
            case 210:
                accept$210(this, obj);
                break;
            case 211:
                accept$211(this, obj);
                break;
            case 212:
                accept$212(this, obj);
                break;
            case 213:
                accept$213(this, obj);
                break;
            case 214:
                accept$214(this, obj);
                break;
            case 215:
                accept$215(this, obj);
                break;
            case 216:
                accept$216(this, obj);
                break;
            case 217:
                accept$217(this, obj);
                break;
            case 218:
                accept$218(this, obj);
                break;
            case 219:
                accept$219(this, obj);
                break;
            case 220:
                accept$220(this, obj);
                break;
            case 221:
                accept$221(this, obj);
                break;
            case 222:
                accept$222(this, obj);
                break;
            case 223:
                accept$223(this, obj);
                break;
            case 224:
                accept$224(this, obj);
                break;
            case 225:
                accept$225(this, obj);
                break;
            case 226:
                accept$226(this, obj);
                break;
            case 227:
                accept$227(this, obj);
                break;
            case 228:
                accept$228(this, obj);
                break;
            case 229:
                accept$229(this, obj);
                break;
            case 230:
                accept$230(this, obj);
                break;
            case 231:
                accept$231(this, obj);
                break;
            case 232:
                accept$232(this, obj);
                break;
            case 233:
                accept$233(this, obj);
                break;
            case 234:
                accept$234(this, obj);
                break;
            case 235:
                accept$235(this, obj);
                break;
            case 236:
                accept$236(this, obj);
                break;
            case 237:
                accept$237(this, obj);
                break;
            case 238:
                accept$238(this, obj);
                break;
            case 239:
                accept$239(this, obj);
                break;
            case ReportExperiment.MASK_REPORT /* 240 */:
                accept$240(this, obj);
                break;
            case 241:
                accept$241(this, obj);
                break;
            case 242:
                accept$242(this, obj);
                break;
            case 243:
                accept$243(this, obj);
                break;
            case 244:
                accept$244(this, obj);
                break;
            case 245:
                accept$245(this, obj);
                break;
            case 246:
                accept$246(this, obj);
                break;
            case 247:
                accept$247(this, obj);
                break;
            case 248:
                accept$248(this, obj);
                break;
            case 249:
                accept$249(this, obj);
                break;
            case 250:
                accept$250(this, obj);
                break;
            case 251:
                accept$251(this, obj);
                break;
            case 252:
                accept$252(this, obj);
                break;
            case 253:
                accept$253(this, obj);
                break;
            case 254:
                accept$254(this, obj);
                break;
            case 255:
                accept$255(this, obj);
                break;
            case 256:
                accept$256(this, obj);
                break;
            case 257:
                accept$257(this, obj);
                break;
            case 258:
                accept$258(this, obj);
                break;
            case 259:
                accept$259(this, obj);
                break;
            case 260:
                accept$260(this, obj);
                break;
            case 261:
                accept$261(this, obj);
                break;
            case 262:
                accept$262(this, obj);
                break;
            case 263:
                accept$263(this, obj);
                break;
            case 264:
                accept$264(this, obj);
                break;
            case 265:
                accept$265(this, obj);
                break;
            case 266:
                accept$266(this, obj);
                break;
            case 267:
                accept$267(this, obj);
                break;
            case 268:
                accept$268(this, obj);
                break;
            case 269:
                accept$269(this, obj);
                break;
            case 270:
                accept$270(this, obj);
                break;
            case 271:
                accept$271(this, obj);
                break;
            case 272:
                accept$272(this, obj);
                break;
            case 273:
                accept$273(this, obj);
                break;
            case 274:
                accept$274(this, obj);
                break;
            case 275:
                accept$275(this, obj);
                break;
            case 276:
                accept$276(this, obj);
                break;
            case 277:
                accept$277(this, obj);
                break;
            case 278:
                accept$278(this, obj);
                break;
            case 279:
                accept$279(this, obj);
                break;
            case 280:
                accept$280(this, obj);
                break;
            case 281:
                accept$281(this, obj);
                break;
            case 282:
                accept$282(this, obj);
                break;
            case 283:
                accept$283(this, obj);
                break;
            case 284:
                accept$284(this, obj);
                break;
            case 285:
                accept$285(this, obj);
                break;
            case 286:
                accept$286(this, obj);
                break;
            case 287:
                accept$287(this, obj);
                break;
            case 288:
                accept$288(this, obj);
                break;
            case 289:
                accept$289(this, obj);
                break;
            case 290:
                accept$290(this, obj);
                break;
            case 291:
                accept$291(this, obj);
                break;
            case 292:
                accept$292(this, obj);
                break;
            case 293:
                accept$293(this, obj);
                break;
            case 294:
                accept$294(this, obj);
                break;
            case 295:
                accept$295(this, obj);
                break;
            case 296:
                accept$296(this, obj);
                break;
            case 297:
                accept$297(this, obj);
                break;
            case 298:
                accept$298(this, obj);
                break;
            case 299:
                accept$299(this, obj);
                break;
            case 300:
                accept$300(this, obj);
                break;
            case 301:
                accept$301(this, obj);
                break;
            case 302:
                accept$302(this, obj);
                break;
            case 303:
                accept$303(this, obj);
                break;
            case 304:
                accept$304(this, obj);
                break;
            case 305:
                accept$305(this, obj);
                break;
            case 306:
                accept$306(this, obj);
                break;
            case 307:
                accept$307(this, obj);
                break;
            case 308:
                accept$308(this, obj);
                break;
            case 309:
                accept$309(this, obj);
                break;
            case 310:
                accept$310(this, obj);
                break;
            case 311:
                accept$311(this, obj);
                break;
            case 312:
                accept$312(this, obj);
                break;
            case 313:
                accept$313(this, obj);
                break;
            case 314:
                accept$314(this, obj);
                break;
            case 315:
                accept$315(this, obj);
                break;
            case 316:
                accept$316(this, obj);
                break;
            case 317:
                accept$317(this, obj);
                break;
            case 318:
                accept$318(this, obj);
                break;
            case 319:
                accept$319(this, obj);
                break;
            case 320:
                accept$320(this, obj);
                break;
            case 321:
                accept$321(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public static final void accept$131(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((LinkmicSubtitleBusinessWidget) aConsumerS102S0100000_15.l0).Rh();
    }

    public static final void accept$225(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KSongSettingDialog) aConsumerS102S0100000_15.l0).updateMultiChorusSwitchState();
    }

    public static final void accept$230(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((C0PS9) aConsumerS102S0100000_15.l0).LJIIJ();
    }

    public static final void accept$240(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((C649240PRv) aConsumerS102S0100000_15.l0).LIZ();
    }

    public static final void accept$245(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KtvComponentUIWidget) aConsumerS102S0100000_15.l0).ci();
    }

    public static final void accept$255(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KtvPreviewSongsViewModel) aConsumerS102S0100000_15.l0).gl1();
    }

    public static final void accept$269(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KtvPreviewSongsWidget) aConsumerS102S0100000_15.l0).Ig();
    }

    public static final void accept$274(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KtvRoomViewModel) aConsumerS102S0100000_15.l0).wl1();
    }

    public static final void accept$302(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((RealTimeChorusMainViewWidget) aConsumerS102S0100000_15.l0).wh();
    }

    public static final void accept$308(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((RealTimeChorusViewModel) aConsumerS102S0100000_15.l0).il1();
    }

    public static final void accept$321(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((Function1) aConsumerS102S0100000_15.l0).invoke(obj);
    }

    public AConsumerS102S0100000_15(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$102(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((MultiLinkDynamicWidget) aConsumerS102S0100000_15.l0).onEvent(event);
    }

    public static final void accept$110(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1483580obJ event = (C1483580obJ) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((C667960Q1v) aConsumerS102S0100000_15.l0).onEvent(event);
    }

    public static final void accept$112(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((C0Q7F) aConsumerS102S0100000_15.l0).b.e = false;
    }

    public static final void accept$177(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if (KtvEchoChecker.LIZIZ) {
            KtvEchoChecker.LIZ(((KtvControlWidget) aConsumerS102S0100000_15.l0).context);
        }
    }

    public static final void accept$187(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((AudienceSingFirstLevelTabFragment) aConsumerS102S0100000_15.l0).updateApplyUserListStyle((Boolean) obj);
    }

    public static final void accept$238(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        View view = ((TopChallengeFunctionItem) aConsumerS102S0100000_15.l0).c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void accept$250(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        List<MusicPanel> list = (List) obj;
        C0PY2 c0py2 = ((KtvComponentUIWidget) aConsumerS102S0100000_15.l0).B;
        if (c0py2 != null) {
            c0py2.LJFF(list);
        }
    }

    public static final void accept$276(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        List<MusicPanel> list = (List) obj;
        KtvRoomAnchorController ktvRoomAnchorController = (KtvRoomAnchorController) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(list);
        ktvRoomAnchorController.LJIIJJI(list);
    }

    public static final void accept$293(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        KtvMvControlAreaWidget ktvMvControlAreaWidget = (KtvMvControlAreaWidget) aConsumerS102S0100000_15.l0;
        ktvMvControlAreaWidget.xh(C269950AbG.LJ(ktvMvControlAreaWidget.b));
    }

    public static final void accept$39(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((C672100QHt) aConsumerS102S0100000_15.l0).getClass();
        ALogger.d("AudioWidget", "updatePkConfig: /room/info/ onError");
    }

    public static final void accept$42(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((C670520QBr) aConsumerS102S0100000_15.l0).LIZ.LJ();
    }

    public AConsumerS102S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$115(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C0Q7A c0q7a = (C0Q7A) aConsumerS102S0100000_15.l0;
        if (c0q7a.F != null && c0q7a.E != null) {
            obj.getClass();
            c0q7a.E.load(c0q7a.F);
        }
    }

    public static final void accept$185(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Function1<FrameLayout, Unit> function1;
        CommonOrderSongDialog commonOrderSongDialog = ((KSongOrderSongDialog) aConsumerS102S0100000_15.l0).commonOrderSongDialog;
        if (commonOrderSongDialog != null) {
            C655200PgB c655200PgB = commonOrderSongDialog.c.LIZIZ;
            if (c655200PgB.LJIIIZ && (function1 = c655200PgB.LJIIJ) != null) {
                function1.invoke(commonOrderSongDialog.k);
            }
        }
    }

    public static final void accept$193(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        PlayListContainerView playListContainerView = (PlayListContainerView) aConsumerS102S0100000_15.l0;
        playListContainerView.getClass();
        playListContainerView.LJIIIZ(1, PlayListContainerView.LJII((List) obj));
    }

    public static final void accept$194(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        List<MusicPanel> listAl1;
        C0PS0 c0ps0Ij1;
        PlayListContainerView playListContainerView = (PlayListContainerView) aConsumerS102S0100000_15.l0;
        InterfaceC655010Pfs interfaceC655010Pfs = playListContainerView.b;
        if (interfaceC655010Pfs != null && (c0ps0Ij1 = interfaceC655010Pfs.ij1()) != null) {
            listAl1 = c0ps0Ij1.al1();
        } else {
            listAl1 = null;
        }
        playListContainerView.LJIIIZ(1, PlayListContainerView.LJII(listAl1));
    }

    public static final void accept$20(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1444840nap c1444840nap = (C1444840nap) aConsumerS102S0100000_15.l0;
        c1444840nap.Ah(c1444840nap.Jg().gl1().getValue());
    }

    public static final void accept$204(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((KSongTuningCore) aConsumerS102S0100000_15.l0).LJJLIIIJLJLI();
            ALogger.i("KSongTuningCore", "syncTuningEffects ;; observe currentUserIsSinger");
        }
    }

    public static final void accept$209(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if ((obj instanceof C0PQ7) || (obj instanceof C0PQ8) || (obj instanceof C0PQ9)) {
            ((C651320PZv) aConsumerS102S0100000_15.l0).LIZJ();
        }
    }

    public static final void accept$213(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Boolean bool = (Boolean) obj;
        BaseCoreViewModel baseCoreViewModel = (BaseCoreViewModel) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(bool);
        baseCoreViewModel.cl1(bool.booleanValue());
    }

    public static final void accept$216(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Boolean bool = (Boolean) obj;
        KtvSingerViewModel ktvSingerViewModel = (KtvSingerViewModel) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(bool);
        ktvSingerViewModel.Zk1(bool.booleanValue());
    }

    public static final void accept$231(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ((KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0).LJIIIZ();
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0;
        KtvContext.L1.getClass();
        ktvComponentTopBarControlContainer.LJIIIIZZ(C0PWP.LJI().Fl1());
    }

    public static final void accept$233(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Boolean bool = (Boolean) obj;
        ((KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0).LJIIJ();
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(bool);
        ktvComponentTopBarControlContainer.LJIIIIZZ(bool.booleanValue());
    }

    public static final void accept$234(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C645140PCb c645140PCbLJIIJJI;
        C0PSZ c0psz = (C0PSZ) aConsumerS102S0100000_15.l0;
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI();
        } else {
            c645140PCbLJIIJJI = null;
        }
        c0psz.LJII(c645140PCbLJIIJJI);
    }

    public static final void accept$236(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Boolean bool = (Boolean) obj;
        KtvComponentControlTopBarWidget ktvComponentControlTopBarWidget = (KtvComponentControlTopBarWidget) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(bool);
        ktvComponentControlTopBarWidget.Jg(bool.booleanValue());
    }

    public static final void accept$249(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        final KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aConsumerS102S0100000_15.l0;
        ktvComponentUIWidget.getClass();
        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
        if (handlerLIZIZ != null) {
            handlerLIZIZ.post(new Runnable() { // from class: X.0PWY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0PVZ curState;
                    MusicPanel musicPanelLIZ;
                    C650370PWe c650370PWe;
                    InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
                    List<MusicPanel> value;
                    C0PVZ curState2;
                    ktvComponentUIWidget.ci();
                    InterfaceC649360PSh interfaceC649360PSh = ktvComponentUIWidget.n;
                    C652110PbC c652110PbCLJFF = null;
                    if (interfaceC649360PSh != null) {
                        curState = interfaceC649360PSh.getCurState();
                    } else {
                        curState = null;
                    }
                    if (!(curState instanceof C0PWA)) {
                        InterfaceC649360PSh interfaceC649360PSh2 = ktvComponentUIWidget.n;
                        if (interfaceC649360PSh2 != null) {
                            curState2 = interfaceC649360PSh2.getCurState();
                        } else {
                            curState2 = null;
                        }
                        if (!(curState2 instanceof C0PWB)) {
                            return;
                        }
                    }
                    C307620Buv.f.getClass();
                    if (C269530Aaa.LIZLLL()) {
                        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                            musicPanelLIZ = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) value);
                        } else {
                            return;
                        }
                    } else {
                        musicPanelLIZ = C269950AbG.LIZ(ktvComponentUIWidget.S);
                    }
                    if (musicPanelLIZ != null) {
                        KtvComponentUIWidget ktvComponentUIWidget2 = ktvComponentUIWidget;
                        long musicId = musicPanelLIZ.getMusicId();
                        C0PYR c0pyr = ktvComponentUIWidget2.T;
                        if (c0pyr != null) {
                            c652110PbCLJFF = c0pyr.LJFF();
                        }
                        if (!(c652110PbCLJFF instanceof C650370PWe) || (c650370PWe = (C650370PWe) c652110PbCLJFF) == null || c650370PWe.LJIILIIL != musicId) {
                            ktvComponentUIWidget2.Lg(musicPanelLIZ);
                        }
                    }
                }
            });
        }
    }

    public static final void accept$258(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        KtvRoomViewManager ktvRoomViewManager = (KtvRoomViewManager) aConsumerS102S0100000_15.l0;
        ktvRoomViewManager.getClass();
        ALogger.d("ktv_label", "refreshKtvStatusLabel");
        ktvRoomViewManager.LJIILL();
    }

    public static final void accept$261(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        String strFl1;
        KtvMvSingerInfoView ktvMvSingerInfoView = (KtvMvSingerInfoView) aConsumerS102S0100000_15.l0;
        KtvRoomViewModel ktvRoomViewModel = ktvMvSingerInfoView.j;
        if (ktvRoomViewModel != null) {
            strFl1 = ktvRoomViewModel.fl1();
        } else {
            strFl1 = "";
        }
        ktvMvSingerInfoView.L1(strFl1);
        ALogger.i("KtvMvSingerInfoView", "ktvRoomLabelChangeEvent, updateListUserRole");
    }

    public static final void accept$262(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        int iLJ;
        KtvOpusOrderSongButton ktvOpusOrderSongButton = (KtvOpusOrderSongButton) aConsumerS102S0100000_15.l0;
        KtvContext ktvContext = ktvOpusOrderSongButton.d;
        if (ktvContext != null) {
            iLJ = C269950AbG.LJ(ktvContext);
        } else {
            iLJ = 0;
        }
        ktvOpusOrderSongButton.L1(iLJ);
    }

    public static final void accept$264(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        String strFl1;
        KtvOpusSingerInfoView ktvOpusSingerInfoView = (KtvOpusSingerInfoView) aConsumerS102S0100000_15.l0;
        KtvRoomViewModel ktvRoomViewModel = ktvOpusSingerInfoView.h;
        if (ktvRoomViewModel != null) {
            strFl1 = ktvRoomViewModel.fl1();
        } else {
            strFl1 = null;
        }
        ktvOpusSingerInfoView.I1(String.valueOf(strFl1));
        ALogger.i("KtvMvSingerInfoView", "ktvRoomLabelChangeEvent, updateListUserRole");
    }

    public static final void accept$283(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((KtvStageWidget) aConsumerS102S0100000_15.l0).vh("onValueChanged");
        }
    }

    public static final void accept$291(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        Boolean bool = (Boolean) obj;
        DragLinearLayout dragLinearLayout = ((KtvInteractElementWidget) aConsumerS102S0100000_15.l0).h;
        if (dragLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
            dragLinearLayout = null;
        }
        Intrinsics.checkNotNull(bool);
        dragLinearLayout.setDraggable(bool.booleanValue());
    }

    public static final void accept$292(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((KtvInteractElementWidget) aConsumerS102S0100000_15.l0).Kg("onValueChanged");
        }
    }

    public static final void accept$310(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        VideoChorusWidget videoChorusWidget = (VideoChorusWidget) aConsumerS102S0100000_15.l0;
        videoChorusWidget.Kg();
        UtilityKotlinExtentionsKt.LIZJ(videoChorusWidget, new ALambdaS899S0100000_15((List) obj, (List<TuningEffectItem>) 718));
    }

    public static final void accept$4(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        ALogger.i("LiveBroadcastFunctionBridge", "liveStreamController recycleBroadCastActivity");
        C672690QKa.LIZIZ();
        FragmentActivity activity = ((VideoBroadcastStreamFragment) aConsumerS102S0100000_15.l0).getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    public static final void accept$43(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1439550nSI c1439550nSI = (C1439550nSI) aConsumerS102S0100000_15.l0;
        InterfaceC672630QJu interfaceC672630QJu = (InterfaceC672630QJu) obj;
        c1439550nSI.getClass();
        c1439550nSI.e = interfaceC672630QJu.getSurfaceView();
        ViewGroup viewGroupLJJIJIIJIL = interfaceC672630QJu.LJJIJIIJIL();
        if (viewGroupLJJIJIIJIL instanceof FrameLayout) {
            c1439550nSI.f = (FrameLayout) viewGroupLJJIJIIJIL;
        }
    }

    public static final void accept$44(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1439560nSJ c1439560nSJ = (C1439560nSJ) aConsumerS102S0100000_15.l0;
        c1439560nSJ.getClass();
        if (((Integer) obj).intValue() == 5) {
            c1439560nSJ.Lg();
        }
    }

    public static final void accept$63(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if ((obj instanceof C0PQ7) || (obj instanceof C0PQ8) || (obj instanceof C0PQ9)) {
            ((C651330PZw) aConsumerS102S0100000_15.l0).D1();
        }
    }

    public static final void accept$97(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        CommonLinkSeatWindowView commonLinkSeatWindowView = (CommonLinkSeatWindowView) ((CommonMultiLinkWindowManager) aConsumerS102S0100000_15.l0).f5922m;
        if (commonLinkSeatWindowView != null) {
            String str = C0C58.LJIIL().LJ;
            if (str == null) {
                str = "";
            }
            commonLinkSeatWindowView.D2(str, true, ((CommonMultiLinkWindowManager) aConsumerS102S0100000_15.l0).w, true);
        }
    }

    public static final void accept$183(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        int size;
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            BaseFirstLevelTabManager baseFirstLevelTabManager = (BaseFirstLevelTabManager) aConsumerS102S0100000_15.l0;
            FirstLevelTab firstLevelTab = FirstLevelTab.OrderedSongTab;
            C0PS0 c0ps0Ij1 = baseFirstLevelTabManager.f.ij1();
            if (c0ps0Ij1 != null) {
                size = ((ArrayList) c0ps0Ij1.dl1()).size();
            } else {
                size = 0;
            }
            baseFirstLevelTabManager.LJIJ(firstLevelTab, size);
        }
    }

    public static final void accept$191(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        int size;
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            OrderedFirstLevelTabFragment orderedFirstLevelTabFragment = (OrderedFirstLevelTabFragment) aConsumerS102S0100000_15.l0;
            C0PS0 c0ps0Ij1 = orderedFirstLevelTabFragment.baseOrderSongViewModel.ij1();
            if (c0ps0Ij1 != null) {
                size = ((ArrayList) c0ps0Ij1.dl1()).size();
            } else {
                size = 0;
            }
            orderedFirstLevelTabFragment.processOrderedCount(size);
        }
    }

    public static final void accept$22(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C672720QKd c672720QKd = ((C672730QKe) aConsumerS102S0100000_15.l0).LIZ;
        if (!c672720QKd.l) {
            c672720QKd.l = true;
            C0QCN c0qcn = c672720QKd.o;
            if (c0qcn != null) {
                c0qcn.LLILII(c672720QKd.d);
            }
            C0QCN c0qcn2 = c672720QKd.o;
            if (c0qcn2 != null) {
                StickerEffectHandler stickerEffectHandlerLLIIZ = c0qcn2.LLIIZ();
                c672720QKd.g = stickerEffectHandlerLLIIZ;
                AbstractC659440Pn1 abstractC659440Pn1 = c672720QKd.d;
                if (abstractC659440Pn1 != null) {
                    ((C637810OtE) abstractC659440Pn1).LIZLLL(stickerEffectHandlerLLIIZ);
                }
            }
        }
    }

    public static final void accept$232(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            int i = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ == null || ((ArrayList) c648360POlLIZ.dl1()).size() <= 0) {
                KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0;
                ktvComponentTopBarControlContainer.q = false;
                ktvComponentTopBarControlContainer.LJIIIZ();
            }
        }
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer2 = (KtvComponentTopBarControlContainer) aConsumerS102S0100000_15.l0;
        KtvContext.L1.getClass();
        ktvComponentTopBarControlContainer2.LJIIIIZZ(C0PWP.LJI().Fl1());
    }

    public static final void accept$247(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        if (obj != null) {
            AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) aConsumerS102S0100000_15.l0;
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL()) {
                C271180AdF.LIZ = 1;
                KtvContext.L1.getClass();
                C269950AbG.LIZIZ(C0PWP.LJI());
                audienceKtvComponentStrategy.LJIILL();
            }
        }
    }

    public static final void accept$254(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C0PV9 c0pv9 = C0PV9.LIZ;
        KtvContext ktvContext = ((KtvPreviewSongsViewModel) aConsumerS102S0100000_15.l0).b;
        c0pv9.getClass();
        if (C0PV9.LJIIIZ(ktvContext)) {
            ((KtvPreviewSongsViewModel) aConsumerS102S0100000_15.l0).fl1("not self seeing count is 0", true);
        } else {
            KtvPreviewSongsViewModel ktvPreviewSongsViewModel = (KtvPreviewSongsViewModel) aConsumerS102S0100000_15.l0;
            ((InterfaceC1616790s4A) ktvPreviewSongsViewModel.p.LIZ(ktvPreviewSongsViewModel, KtvPreviewSongsViewModel.v[0])).LIZ(C651130PZc.LIZ);
        }
    }

    public static final void accept$275(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        List<MusicPanel> list = (List) obj;
        ((KtvRoomViewModel) aConsumerS102S0100000_15.l0).r.LJFF(list);
        C0PX7 c0px7 = ((KtvRoomViewModel) aConsumerS102S0100000_15.l0).v;
        if (c0px7 != null) {
            c0px7.Ir(list);
        }
        C0PX7 c0px72 = ((KtvRoomViewModel) aConsumerS102S0100000_15.l0).u;
        if (c0px72 != null) {
            c0px72.Ir(list);
        }
        ((KtvRoomViewModel) aConsumerS102S0100000_15.l0).Ir(list);
    }

    public static final void accept$34(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C1439560nSJ c1439560nSJ = (C1439560nSJ) aConsumerS102S0100000_15.l0;
        Boolean bool = (Boolean) obj;
        c1439560nSJ.getClass();
        if (bool.booleanValue()) {
            c1439560nSJ.G.LJI(c1439560nSJ.b, c1439560nSJ.Jg());
        } else {
            c1439560nSJ.G.LJII();
        }
        c1439560nSJ.H = bool.booleanValue();
    }

    public static final void accept$198(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentUserIsSinger:");
        sb.append(obj);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(C0PYJ.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        ((C0PYJ) aConsumerS102S0100000_15.l0).g = Intrinsics.areEqual(obj, Boolean.TRUE);
        C0PYJ c0pyj = (C0PYJ) aConsumerS102S0100000_15.l0;
        if (!c0pyj.h) {
            c0pyj.LIZ();
        }
    }

    public static final void accept$215(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        MusicPanel musicPanel;
        String strLJJIFFI;
        List list = (List) obj;
        KtvSingerViewModel ktvSingerViewModel = (KtvSingerViewModel) aConsumerS102S0100000_15.l0;
        ktvSingerViewModel.getClass();
        if (list != null && (musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            KtvMusic music = musicPanel.getMusic();
            Long lValueOf = null;
            if (music != null) {
                strLJJIFFI = music.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            if (Intrinsics.areEqual(strLJJIFFI, ktvSingerViewModel.i)) {
                KtvMusic music2 = musicPanel.getMusic();
                if (music2 != null) {
                    lValueOf = Long.valueOf(music2.LJIILIIL());
                }
                if (!Intrinsics.areEqual(lValueOf, ktvSingerViewModel.f)) {
                    ktvSingerViewModel.f = lValueOf;
                    if (((Boolean) KtvSettingHelper.LLIIL.getValue()).booleanValue() && ktvSingerViewModel.d != null) {
                        KtvContext.L1.getClass();
                        C0PWP.LJI().Ml1(true);
                    }
                    C0PRG.LJJJJJ(C0PRG.LIZIZ, musicPanel, "song_arrive");
                }
            }
        }
    }

    public static final void accept$284(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        AbstractC650230PVq abstractC650230PVq;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        final KtvStageWidget ktvStageWidget = (KtvStageWidget) aConsumerS102S0100000_15.l0;
        View view = null;
        if (abstractC1443570nYm != null) {
            abstractC650230PVq = (AbstractC650230PVq) C1579790r6U.LIZIZ(abstractC1443570nYm);
        } else {
            abstractC650230PVq = null;
        }
        if (!ktvStageWidget.q) {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJIIZI(LinkMonitorData.BusinessShowContribute, new JSONObject());
            if (abstractC650230PVq instanceof C297100Bdx) {
                ALogger.i("onSongFeedbackShow", "onSongFeedbackShow1");
                Object obj2 = ktvStageWidget.f6771m;
                if (obj2 instanceof View) {
                    view = (View) obj2;
                }
                if (view != null) {
                    view.setVisibility(0);
                }
                InterfaceC281100AtF interfaceC281100AtF = ktvStageWidget.f6771m;
                if (interfaceC281100AtF != null) {
                    interfaceC281100AtF.LLZLLIL(abstractC650230PVq);
                }
                View view2 = ktvStageWidget.o;
                if (view2 != null) {
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#81000000"));
                }
                View view3 = ktvStageWidget.o;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSongFeedbackShow2:");
                sb.append(PageSessionHandleDelay.DEFAULT);
                ALogger.i("onSongFeedbackShow", StringBuilderCache.release(sb));
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0PX5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view4;
                        KtvStageWidget ktvStageWidget2 = ktvStageWidget;
                        ktvStageWidget2.getClass();
                        ALogger.i("onSongFeedbackShow", "onSongFeedbackHide");
                        ktvStageWidget2.v.LIZIZ(AFLambdaS312S0000000_15.get$arr$(187));
                        Object obj3 = ktvStageWidget2.f6771m;
                        if (obj3 instanceof View) {
                            view4 = (View) obj3;
                        } else {
                            view4 = null;
                        }
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                        View view5 = ktvStageWidget2.o;
                        if (view5 != null) {
                            view5.setBackgroundColor(0);
                        }
                        View view6 = ktvStageWidget2.o;
                        if (view6 != null) {
                            view6.setVisibility(8);
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    public static final void accept$289(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        AbstractC650230PVq abstractC650230PVq;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        final KtvInteractElementWidget ktvInteractElementWidget = (KtvInteractElementWidget) aConsumerS102S0100000_15.l0;
        View view = null;
        if (abstractC1443570nYm != null) {
            abstractC650230PVq = (AbstractC650230PVq) C1579790r6U.LIZIZ(abstractC1443570nYm);
        } else {
            abstractC650230PVq = null;
        }
        if (ktvInteractElementWidget.l == null) {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJIIZI(LinkMonitorData.BusinessShowContribute, new JSONObject());
            if (abstractC650230PVq instanceof C297100Bdx) {
                Object obj2 = ktvInteractElementWidget.f6764t;
                if (obj2 instanceof View) {
                    view = (View) obj2;
                }
                if (view != null) {
                    view.setVisibility(0);
                }
                InterfaceC281100AtF interfaceC281100AtF = ktvInteractElementWidget.f6764t;
                if (interfaceC281100AtF != null) {
                    interfaceC281100AtF.LLZLLIL(abstractC650230PVq);
                }
                View view2 = ktvInteractElementWidget.v;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSongFeedbackShow2:");
                sb.append(PageSessionHandleDelay.DEFAULT);
                ALogger.i("onSongFeedbackShow", StringBuilderCache.release(sb));
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0PXF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3;
                        KtvInteractElementWidget ktvInteractElementWidget2 = ktvInteractElementWidget;
                        ktvInteractElementWidget2.getClass();
                        ALogger.i("KtvInteractElementWidget", "onSongFeedbackHide");
                        ktvInteractElementWidget2.u.LIZIZ(AFLambdaS312S0000000_15.get$arr$(185));
                        Object obj3 = ktvInteractElementWidget2.f6764t;
                        if (obj3 instanceof View) {
                            view3 = (View) obj3;
                        } else {
                            view3 = null;
                        }
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        View view4 = ktvInteractElementWidget2.v;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$37(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C672100QHt c672100QHt = (C672100QHt) aConsumerS102S0100000_15.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c672100QHt.getClass();
        T t2 = c1430760nE7.data;
        if (t2 != 0 && !((Room) t2).getCoverUrl().isEmpty()) {
            c672100QHt.j.LIZ = ((Room) c1430760nE7.data).getCoverUrl();
            int iIntValue = ((Integer) c672100QHt.dataCenter.get("data_link_state", (String) 0)).intValue();
            if (C270180Abd.LIZ(iIntValue, 4) || C270180Abd.LIZ(iIntValue, 64)) {
                HandlerThreadC672160QHz handlerThreadC672160QHz = c672100QHt.i;
                if (handlerThreadC672160QHz != null) {
                    handlerThreadC672160QHz.quit();
                    c672100QHt.i = null;
                }
                HandlerThreadC672160QHz handlerThreadC672160QHz2 = new HandlerThreadC672160QHz(c672100QHt, c672100QHt.b.getLiveCore(), c672100QHt.j, c672100QHt.g);
                c672100QHt.i = handlerThreadC672160QHz2;
                ThreadMethodProxy.start(handlerThreadC672160QHz2);
            }
            c672100QHt.o = true;
        }
    }

    public static final void accept$38(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C670480QBn c670480QBn = ((C670510QBq) aConsumerS102S0100000_15.l0).LIZ;
        c670480QBn.getClass();
        if (!VideoCameraABUtils.canOpenEffect()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b4f, 1);
            ALogger.e("VideoTalkLinkView", "COMPOSER INIT : fail for that can not open effect.");
            return;
        }
        if (c670480QBn.i == null) {
            ALogger.e("VideoTalkLinkView", "COMPOSER INIT : fail for that broadcastEffectService is null.");
            return;
        }
        if (c670480QBn.d) {
            return;
        }
        c670480QBn.d = true;
        ALogger.d("VideoTalkLinkView", "COMPOSER INIT : bind effect");
        LinkEffectHelper.LJ().LIZLLL(c670480QBn.b);
        final InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            InterfaceC637860OtJ interfaceC637860OtJ = new InterfaceC637860OtJ() { // from class: X.0QBt
                @Override // X.InterfaceC637860OtJ
                public final void onMessageReceived(int i, int i2, int i3, String str) {
                    interfaceC670560QBv.LIZJ().LIZ().LLLLLIL(new C638600OuV(i, i2, i3, str), ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                }
            };
            c670480QBn.getClass();
            c670480QBn.b.b = interfaceC637860OtJ;
        }
        Iterator it = ((HashSet) c670480QBn.h).iterator();
        while (it.hasNext()) {
            ((InterfaceC670570QBw) it.next()).LJLJL();
        }
    }

    public static final void accept$113(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C0Q7A c0q7a = (C0Q7A) aConsumerS102S0100000_15.l0;
        C312290C5w c312290C5w = (C312290C5w) obj;
        c0q7a.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSceneEvent.curScene:");
        sb.append(c0q7a.a);
        sb.append(",eventScene:");
        sb.append(c312290C5w.LIZ);
        sb.append(",uiLayout:");
        sb.append(c312290C5w.LIZIZ);
        ALogger.i("[FM]RadioWidget", StringBuilderCache.release(sb));
        if (c0q7a.a != c312290C5w.LIZ && c0q7a.dataCenter.get("cmd_stop_live_broadcast") == null) {
            if (c0q7a.a == -1) {
                int i = c312290C5w.LIZ;
                int i2 = 5;
                if (i != 0) {
                    if (i != 5) {
                        if (i != 9) {
                            i2 = 0;
                        } else if (C0Q7A.uh()) {
                            i2 = 100;
                        } else {
                            i2 = 1;
                        }
                    } else {
                        i2 = 2;
                    }
                }
                C0Q7G c0q7g = c0q7a.y;
                if (c0q7g != null) {
                    int iLJ = c0q7g.LJ();
                    if (iLJ != 0 && iLJ != i2) {
                        return;
                    }
                } else {
                    return;
                }
            }
            c0q7a.a = c312290C5w.LIZ;
            c0q7a.G = c312290C5w.LIZIZ;
            C0QC0 c0qc0 = c0q7a.x;
            if (c0qc0 != null && c0qc0.isShowing()) {
                c0q7a.x.dismiss();
            }
            if (c312290C5w.LIZ == 9 || !c0q7a.wh()) {
                return;
            }
            ((IInteractService) ServiceManager.getService(IInteractService.class)).getThemeManager(true).LJIILL(2);
        }
    }

    public static final void accept$114(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        IRoom iRoom;
        IRoom iRoom2;
        C0Q7A c0q7a = (C0Q7A) aConsumerS102S0100000_15.l0;
        LiveEvent liveEvent = (LiveEvent) obj;
        c0q7a.getClass();
        int action = liveEvent.getAction();
        if (action != 3) {
            if (action != 30) {
                if (action == 31 && !c0q7a.d && ((iRoom2 = c0q7a.b) == null || iRoom2.getBasisRoomData() == null || !c0q7a.b.getBasisRoomData().isCustomizeAudioRoom().booleanValue())) {
                    c0q7a.f2006t.setVisibility(0);
                    C0Q7A.Bh("receive ACTION_LIVE_RESUME", true);
                }
            } else if (!c0q7a.d || ((iRoom = c0q7a.b) != null && iRoom.getBasisRoomData() != null && c0q7a.b.getBasisRoomData().isCustomizeAudioRoom().booleanValue())) {
                c0q7a.f2006t.setVisibility(8);
                C0Q7A.Bh("receive ACTION_LIVE_PAUSE", false);
            }
        } else if (c0q7a.c) {
            c0q7a.q.setVisibility(0);
            C666800Pyt c666800Pyt = c0q7a.D;
            if (c666800Pyt != null) {
                c666800Pyt.LIZJ(c0q7a.F);
            }
        }
        C0Q97 c0q97 = c0q7a.Q;
        if (c0q97 != null) {
            c0q97.onEvent(liveEvent);
        }
    }

    public static final void accept$129(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        String string;
        C312290C5w switchSceneEvent = (C312290C5w) obj;
        Intrinsics.checkNotNullParameter(switchSceneEvent, "switchSceneEvent");
        C0Q97 c0q97 = (C0Q97) aConsumerS102S0100000_15.l0;
        if (c0q97.h == switchSceneEvent.LIZ && c0q97.i == switchSceneEvent.LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVoiceChatRoomSubSceneChange--scene:");
        sb.append(c0q97.h);
        sb.append("->");
        sb.append(switchSceneEvent.LIZ);
        sb.append(", uilayout:");
        sb.append(c0q97.i);
        sb.append("->");
        sb.append(switchSceneEvent.LIZIZ);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (switchSceneEvent.LIZ != 0) {
            if (c0q97.h == 0) {
                if (C669130Q6i.LIZIZ(Integer.valueOf(switchSceneEvent.LIZIZ))) {
                    C317200COt c317200COt = c0q97.d;
                    if (c317200COt != null) {
                        c317200COt.LJIIJ();
                    }
                } else {
                    C0Q96 c0q96 = c0q97.c;
                    if (c0q96 != null) {
                        ALogger.i("RadioStageContainerWidget", "[RadioMessageComponent] stop--");
                        IMessageManager iMessageManager = c0q96.c;
                        if (iMessageManager != null) {
                            iMessageManager.removeMessageListener(c0q96);
                        }
                        InterfaceC317250COy interfaceC317250COy = c0q96.b;
                        if (interfaceC317250COy != null) {
                            interfaceC317250COy.onStop();
                        }
                        if (C307660Buz.LIZLLL() && c0q96.f) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                            linkedHashMap.put("duration", String.valueOf((int) ((System.currentTimeMillis() - c0q96.d) / 1000)));
                            Long l = c0q96.e;
                            if (l == null || (string = l.toString()) == null) {
                                string = "";
                            }
                            linkedHashMap.put("choose_gift_id", string);
                            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_leave_message_on_wall_function_close", linkedHashMap, IRoom.class);
                        }
                        c0q96.f = false;
                    }
                    C317200COt c317200COt2 = c0q97.d;
                    if (c317200COt2 != null) {
                        c317200COt2.LJIIJ();
                    }
                    C0Q3K c0q3k = c0q97.e;
                    if (c0q3k != null) {
                        c0q3k.LJIIIZ = false;
                        c0q3k.LJIIJ = false;
                        c0q3k.LJII("destroy");
                    }
                }
            }
        } else if (c0q97.h != 0) {
            c0q97.Jg();
        }
        c0q97.h = switchSceneEvent.LIZ;
        c0q97.i = switchSceneEvent.LIZIZ;
    }

    public static final void accept$146(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        DownloadResourceType downloadResourceType;
        float f;
        C0PDC c0pdc;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        if (abstractC1443570nYm != null && (c0pdc = (C0PDC) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            downloadResourceType = c0pdc.LIZ;
        } else {
            downloadResourceType = null;
        }
        if (downloadResourceType == DownloadResourceType.OTHER_RESOURCE) {
            C0PDC c0pdc2 = (C0PDC) C1579790r6U.LIZIZ(abstractC1443570nYm);
            boolean zLJJIIZI = false;
            if (c0pdc2 != null && c0pdc2.LIZIZ) {
                return;
            }
            MusicPanel musicPanelHV = ((PracticeSongFragment) aConsumerS102S0100000_15.l0).HV();
            if (musicPanelHV != null) {
                zLJJIIZI = KtvUtilsKt.LJJIIZI(musicPanelHV);
            }
            MusicControlItem musicControlItem = ((PracticeSongFragment) aConsumerS102S0100000_15.l0).l;
            if (!zLJJIIZI) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            PracticeSongFragment.AV(f, musicControlItem, true);
            C653560PdX c653560PdX = C653560PdX.LIZ;
            MusicPanel musicPanelHV2 = ((PracticeSongFragment) aConsumerS102S0100000_15.l0).HV();
            c653560PdX.getClass();
            boolean zLIZ = C653560PdX.LIZ(musicPanelHV2);
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager != null) {
                soloKtvRecordManager.LJIIJ(zLIZ);
            }
            if (zLIZ) {
                MusicControlItem musicControlItem2 = ((PracticeSongFragment) aConsumerS102S0100000_15.l0).l;
                if (musicControlItem2 == null) {
                    return;
                }
                Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086e01);
                Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
                musicControlItem2.setIconDrawable(drawableLJIIJJI);
                return;
            }
            MusicControlItem musicControlItem3 = ((PracticeSongFragment) aConsumerS102S0100000_15.l0).l;
            if (musicControlItem3 == null) {
                return;
            }
            Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086e00);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI2, "getDrawable(...)");
            musicControlItem3.setIconDrawable(drawableLJIIJJI2);
        }
    }

    public static final void accept$19(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C672760QKh c672760QKh = ((C672800QKl) aConsumerS102S0100000_15.l0).LIZ;
        if (!c672760QKh.o) {
            c672760QKh.o = true;
            C0QCN c0qcn = c672760QKh.f2022t;
            if (c0qcn != null) {
                c0qcn.LLILII(c672760QKh.f);
            }
            C0QCN c0qcn2 = c672760QKh.f2022t;
            if (c0qcn2 != null) {
                StickerEffectHandler stickerEffectHandlerLLIIZ = c0qcn2.LLIIZ();
                c672760QKh.j = stickerEffectHandlerLLIIZ;
                AbstractC659440Pn1 abstractC659440Pn1 = c672760QKh.f;
                if (abstractC659440Pn1 != null) {
                    ((C637810OtE) abstractC659440Pn1).LIZLLL(stickerEffectHandlerLLIIZ);
                }
            }
            InterfaceC2399651Iq0 interfaceC2399651Iq0 = (InterfaceC2399651Iq0) c672760QKh.v.createStartLiveFragment().getFragment();
            c672760QKh.f2021m = interfaceC2399651Iq0;
            if (interfaceC2399651Iq0 != null) {
                interfaceC2399651Iq0.X8(c672760QKh.w);
                c672760QKh.f2021m.U1(c672760QKh);
                c672760QKh.f2021m.setBundle(c672760QKh.getArguments());
                c672760QKh.f2021m.mp();
                FragmentTransaction fragmentTransactionBeginTransaction = c672760QKh.getActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.content_container, c672760QKh.f2021m.getFragment());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                ((C639520Ovz) ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).startLiveManager()).LIZLLL(c672760QKh);
                if (c672760QKh.p) {
                    c672760QKh.f2021m.LLJ();
                }
            }
        }
    }

    public static final void accept$251(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        AbstractC650230PVq abstractC650230PVq;
        long jLJIILIIL;
        String str;
        MutableLiveData<Boolean> mutableLiveData;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aConsumerS102S0100000_15.l0;
        String str2 = null;
        if (abstractC1443570nYm != null) {
            abstractC650230PVq = (AbstractC650230PVq) C1579790r6U.LIZIZ(abstractC1443570nYm);
        } else {
            abstractC650230PVq = null;
        }
        ktvComponentUIWidget.getClass();
        if (abstractC650230PVq instanceof C0PW4) {
            InterfaceC649360PSh interfaceC649360PSh = ktvComponentUIWidget.n;
            if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                jLJIILIIL = music.LJIILIIL();
            } else {
                jLJIILIIL = 0;
            }
            C0PW4 c0pw4 = (C0PW4) abstractC650230PVq;
            Long lLJIIIIZZ = c0pw4.LJIIIIZZ();
            if ((lLJIIIIZZ == null || lLJIIIIZZ.longValue() != jLJIILIIL) && jLJIILIIL != 0) {
                C661500PqL.LIZIZ("KtvComponentUIWidget", "onSongFeedbackShow but current song not match");
                return;
            }
            if (ktvComponentUIWidget.i || !ktvComponentUIWidget.L || !c0pw4.LIZLLL()) {
                return;
            }
            ktvComponentUIWidget.i = true;
            View view = ktvComponentUIWidget.U.LIZLLL;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            ktvComponentUIWidget.V.LIZLLL(c0pw4);
            C0PWW c0pww = ktvComponentUIWidget.f6723t;
            if (c0pww != null && (mutableLiveData = c0pww.p) != null) {
                mutableLiveData.setValue(Boolean.FALSE);
            }
            ktvComponentUIWidget.Zh();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            if (Intrinsics.areEqual(currentUserIdStr, c0pw4.LJIIJ())) {
                str = "oneself";
            } else {
                str = "others";
            }
            int iLJI = (int) c0pw4.LJI();
            String strLJIIJ = c0pw4.LJIIJ();
            if (c0pw4.LJIIL()) {
                str2 = "mark";
            }
            KtvLoggerHelper.LJJLI(iLJI, strLJIIJ, str, str2);
            KtvComponentMidiViewModel ktvComponentMidiViewModel = ktvComponentUIWidget.f6719O;
            if (ktvComponentMidiViewModel == null) {
                return;
            }
            ktvComponentMidiViewModel.fl1(c0pw4.LJIIIIZZ());
        }
    }

    public static final void accept$271(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        boolean zAreEqual;
        boolean z;
        String midiLocalPath;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        MusicPanel musicPanelLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean bool = (Boolean) obj;
        KtvRoomInteractViewModel ktvRoomInteractViewModel = (KtvRoomInteractViewModel) aConsumerS102S0100000_15.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        ktvRoomInteractViewModel.getClass();
        if (zBooleanValue) {
            KtvContext ktvContext = ktvRoomInteractViewModel.d;
            boolean z2 = false;
            if (ktvContext != null && (mutableLiveData = ktvContext.o) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual && !C0PSE.LIZLLL()) {
                z = false;
            } else {
                z = true;
            }
            C0PVZ curState = ktvRoomInteractViewModel.getCurState();
            if (curState != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
                midiLocalPath = musicPanelLIZIZ.getMidiLocalPath();
            } else {
                midiLocalPath = null;
            }
            boolean z3 = !TextUtils.isEmpty(midiLocalPath);
            MutableLiveData<Boolean> mutableLiveData2 = ktvRoomInteractViewModel.K;
            if (z3 && !z) {
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                if ((c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) || C0C07.LJJJJI.LIZ().booleanValue()) {
                    z2 = true;
                }
            }
            mutableLiveData2.setValue(Boolean.valueOf(z2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KtvMvStageWidget, initMidiViewAndSendMidiStatusSei: isChallenging = ");
            sb.append(z);
            sb.append(", supportScore = ");
            sb.append(z3);
            sb.append(", source = ");
            sb.append("onValueChanged");
            ALogger.i("ttlive_ktv", StringBuilderCache.release(sb));
        }
    }

    public static final void accept$288(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        AbstractC650230PVq abstractC650230PVq;
        C0PW4 c0pw4;
        String strLJFF;
        String str;
        View view;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        KtvMvMidiWidget ktvMvMidiWidget = (KtvMvMidiWidget) aConsumerS102S0100000_15.l0;
        String str2 = null;
        if (abstractC1443570nYm != null) {
            abstractC650230PVq = (AbstractC650230PVq) C1579790r6U.LIZIZ(abstractC1443570nYm);
        } else {
            abstractC650230PVq = null;
        }
        ktvMvMidiWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSongFeedbackShow1:");
        sb.append(abstractC650230PVq);
        ALogger.i("midi-check", StringBuilderCache.release(sb));
        if ((abstractC650230PVq instanceof C0PW4) && (strLJFF = (c0pw4 = (C0PW4) abstractC650230PVq).LJFF()) != null && strLJFF.length() != 0) {
            C0PX2 c0px2 = ktvMvMidiWidget.g;
            if (c0px2 != null) {
                c0px2.setVisibility(8);
            }
            Object obj2 = ktvMvMidiWidget.h;
            if ((obj2 instanceof View) && (view = (View) obj2) != null) {
                view.setVisibility(0);
            }
            InterfaceC281100AtF interfaceC281100AtF = ktvMvMidiWidget.h;
            if (interfaceC281100AtF != null) {
                interfaceC281100AtF.LLZLLIL(c0pw4);
            }
            View view2 = ktvMvMidiWidget.d;
            if (view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#81000000"));
            }
            View view3 = ktvMvMidiWidget.d;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            if (Intrinsics.areEqual(currentUserIdStr, c0pw4.LJIIJ())) {
                str = "oneself";
            } else {
                str = "others";
            }
            C0PQD.LJI(c0pw4.LJIIIIZZ(), c0pw4.LJIIIZ(), c0pw4.LJFF(), c0pw4.LJI(), c0pw4.LJIIL());
            int iLJI = (int) c0pw4.LJI();
            String strLJIIJ = c0pw4.LJIIJ();
            if (c0pw4.LJIIL()) {
                str2 = "mark";
            }
            KtvLoggerHelper.LJJLI(iLJI, strLJIIJ, str, str2);
            KtvMidiStageViewModel ktvMidiStageViewModel = ktvMvMidiWidget.f;
            if ((ktvMidiStageViewModel instanceof KtvMidiStageViewModel) && ktvMidiStageViewModel != null) {
                ktvMidiStageViewModel.il1();
            }
        }
    }

    public static final void accept$36(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C659490Pn6 c659490Pn6 = ((C659500Pn7) aConsumerS102S0100000_15.l0).LIZ;
        C0QCN c0qcn = c659490Pn6.g;
        if (c0qcn == null) {
            ALogger.e("VoiceRoomVideoView", "COMPOSER INIT : fail for that broadcastEffectService is null.");
            return;
        }
        if (c659490Pn6.d) {
            return;
        }
        c659490Pn6.d = true;
        if (c659490Pn6.a == null) {
            StickerEffectHandler stickerEffectHandlerLLIIZ = c0qcn.LLIIZ();
            c659490Pn6.a = stickerEffectHandlerLLIIZ;
            ((C637810OtE) c659490Pn6.b).LIZLLL(stickerEffectHandlerLLIIZ);
        }
        InterfaceC672830QKo interfaceC672830QKo = c659490Pn6.a;
        ALogger.d("VoiceRoomVideoView", "COMPOSER INIT : initializing config");
        if (c659490Pn6.g == null) {
            ALogger.e("VoiceRoomVideoView", "COMPOSER INIT : fail for that broadcastEffectService is null.");
        } else {
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
            C1433350nII c1433350nII = new C1433350nII();
            c1433350nII.LIZJ = c659490Pn6.g.LLIL(interfaceC672830QKo);
            c1433350nII.LIZ = Arrays.asList(C1431860nFt.LJIIIIZZ, C1431860nFt.LIZIZ, "beauty", C1431860nFt.LIZJ, C1431860nFt.LJIIJ);
            iLiveEffectComposerManagerLIZ.LLLLZIL(new C1433580nIf(c1433350nII));
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LJIIIZ().LIZIZ();
        C1434340nJt c1434340nJtLIZIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LIZIZ();
        String str = C1431860nFt.LJIIIIZZ;
        c1434340nJtLIZIZ.getClass();
        c1434340nJtLIZIZ.LIZJ(null, str, false);
        ALogger.w("ttlive_link_rtc", "VoiceRoomVideoView effect initiated");
        Iterator it = ((HashSet) c659490Pn6.f).iterator();
        while (it.hasNext()) {
            ((InterfaceC670570QBw) it.next()).LJLJL();
        }
    }

    public static final void accept$40(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        C672100QHt c672100QHt = ((C672140QHx) aConsumerS102S0100000_15.l0).LIZ;
        C0QCN c0qcn = c672100QHt.f2016t;
        if (c0qcn == null) {
            ALogger.e("AudioWidget", "COMPOSER INIT : fail for that broadcastEffectService is null.");
            return;
        }
        if (c672100QHt.f2015m) {
            return;
        }
        c672100QHt.f2015m = true;
        if (c672100QHt.l == null) {
            StickerEffectHandler stickerEffectHandlerLLIIZ = c0qcn.LLIIZ();
            c672100QHt.l = stickerEffectHandlerLLIIZ;
            ((C637810OtE) c672100QHt.k).LIZLLL(stickerEffectHandlerLLIIZ);
        }
        InterfaceC672830QKo interfaceC672830QKo = c672100QHt.l;
        ALogger.d("AudioWidget", "COMPOSER INIT : initializing config");
        if (c672100QHt.f2016t == null) {
            ALogger.e("AudioWidget", "COMPOSER INIT : fail for that broadcastEffectService is null.");
        } else {
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
            C1433350nII c1433350nII = new C1433350nII();
            c1433350nII.LIZJ = c672100QHt.f2016t.LLIL(interfaceC672830QKo);
            c1433350nII.LIZ = Arrays.asList(C1431860nFt.LJIIIIZZ, C1431860nFt.LIZIZ, "beauty", C1431860nFt.LIZJ, C1431860nFt.LJIIJ);
            iLiveEffectComposerManagerLIZ.LLLLZIL(new C1433580nIf(c1433350nII));
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LJIIIZ().LIZIZ();
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().LIZIZ().LIZJ(null, C1431860nFt.LJIIIIZZ, LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ());
    }

    public static final void accept$290(AConsumerS102S0100000_15 aConsumerS102S0100000_15, Object obj) {
        AbstractC650230PVq abstractC650230PVq;
        C0PW4 c0pw4;
        long jLongValue;
        C0PW4 c0pw42;
        String strLJFF;
        String str;
        View view;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        View viewAsView;
        Long lLJIIIIZZ;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        KtvOpusMidiWidget ktvOpusMidiWidget = (KtvOpusMidiWidget) aConsumerS102S0100000_15.l0;
        String str2 = null;
        if (abstractC1443570nYm != null) {
            abstractC650230PVq = (AbstractC650230PVq) C1579790r6U.LIZIZ(abstractC1443570nYm);
        } else {
            abstractC650230PVq = null;
        }
        ktvOpusMidiWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSongFeedbackShow1:");
        sb.append(abstractC650230PVq);
        sb.append(", copyright: ");
        C0PV9 c0pv9 = C0PV9.LIZ;
        boolean z = abstractC650230PVq instanceof C0PW4;
        if (z) {
            c0pw4 = (C0PW4) abstractC650230PVq;
        } else {
            c0pw4 = null;
        }
        long jLongValue2 = 0;
        if (c0pw4 != null && (lLJIIIIZZ = c0pw4.LJIIIIZZ()) != null) {
            jLongValue = lLJIIIIZZ.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        c0pv9.getClass();
        sb.append(C0PV9.LJ(lValueOf));
        ALogger.i("midi-check", StringBuilderCache.release(sb));
        if (z && (strLJFF = (c0pw42 = (C0PW4) abstractC650230PVq).LJFF()) != null && strLJFF.length() != 0) {
            Long lLJIIIIZZ2 = c0pw42.LJIIIIZZ();
            if (lLJIIIIZZ2 != null) {
                jLongValue2 = lLJIIIIZZ2.longValue();
            }
            if (C0PV9.LJ(Long.valueOf(jLongValue2))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSongFeedbackShow:");
                sb2.append(abstractC650230PVq);
                ALogger.i("midi-check", StringBuilderCache.release(sb2));
                C0PXB c0pxb = ktvOpusMidiWidget.g;
                if (c0pxb != null && (viewAsView = c0pxb.asView()) != null) {
                    viewAsView.setVisibility(8);
                }
                Object obj2 = ktvOpusMidiWidget.g;
                if ((obj2 instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj2) != null) {
                    abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(8);
                }
                Object obj3 = ktvOpusMidiWidget.h;
                if ((obj3 instanceof View) && (view = (View) obj3) != null) {
                    view.setVisibility(0);
                }
                InterfaceC281100AtF interfaceC281100AtF = ktvOpusMidiWidget.h;
                if (interfaceC281100AtF != null) {
                    interfaceC281100AtF.LLZLLIL(c0pw42);
                }
                View view2 = ktvOpusMidiWidget.d;
                if (view2 != null) {
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#81000000"));
                }
                View view3 = ktvOpusMidiWidget.d;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr.toString();
                if (Intrinsics.areEqual(currentUserIdStr, c0pw42.LJIIJ())) {
                    str = "oneself";
                } else {
                    str = "others";
                }
                C0PQD.LJI(c0pw42.LJIIIIZZ(), c0pw42.LJIIIZ(), c0pw42.LJFF(), c0pw42.LJI(), c0pw42.LJIIL());
                int iLJI = (int) c0pw42.LJI();
                String strLJIIJ = c0pw42.LJIIJ();
                if (c0pw42.LJIIL()) {
                    str2 = "mark";
                }
                KtvLoggerHelper.LJJLI(iLJI, strLJIIJ, str, str2);
                KtvMidiStageViewModel ktvMidiStageViewModel = ktvOpusMidiWidget.f;
                if ((ktvMidiStageViewModel instanceof KtvMidiStageViewModel) && ktvMidiStageViewModel != null) {
                    ktvMidiStageViewModel.il1();
                }
                Function0<Unit> function0 = ktvOpusMidiWidget.l;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }
}
