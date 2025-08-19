package com.bytedance.android.live.liveinteract.hamlet;

import O.O;
import X.AbstractC1443570nYm;
import X.AbstractC647820PMj;
import X.C04NE;
import X.C04OI;
import X.C0C62;
import X.C0C7H;
import X.C0C8D;
import X.C0C8G;
import X.C0C8L;
import X.C0C8O;
import X.C0C8P;
import X.C0CAZ;
import X.C0CBI;
import X.C0CCD;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0CIP;
import X.C0CLA;
import X.C0PHS;
import X.C0PN0;
import X.C0PN4;
import X.C0PN5;
import X.C0PN6;
import X.C0PN8;
import X.C0PNB;
import X.C0PNC;
import X.C0PND;
import X.C0PNF;
import X.C0PNG;
import X.C0PNL;
import X.C0PNN;
import X.C0PNT;
import X.C0PNU;
import X.C0PNX;
import X.C0PNY;
import X.C0Q26;
import X.C0Q6W;
import X.C12M5;
import X.C1477710oRq;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1756906nc;
import X.C183P;
import X.C183Q;
import X.C1883907Ji;
import X.C274780Aj3;
import X.C307660Buz;
import X.C309290Bxc;
import X.C309310Bxe;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C310010Bym;
import X.C310290BzE;
import X.C313820CBt;
import X.C641020OyP;
import X.C645000PBn;
import X.C645310PCs;
import X.C647770PMe;
import X.C647790PMg;
import X.C647800PMh;
import X.C647880PMp;
import X.C648040PNf;
import X.C648110PNm;
import X.C648130PNo;
import X.C648160PNr;
import X.C662830PsU;
import X.C665940PxV;
import X.C945080aal;
import X.InterfaceC1129404Nd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1466950oAU;
import X.InterfaceC1477820oS1;
import X.InterfaceC1702406ep;
import X.InterfaceC271200AdH;
import X.InterfaceC304490Bps;
import X.InterfaceC312270C5u;
import X.InterfaceC313400CAd;
import X.InterfaceC314510CEk;
import X.InterfaceC639450Ovs;
import X.InterfaceC644720PAl;
import X.InterfaceC645010PBo;
import X.InterfaceC645320PCt;
import X.InterfaceC647850PMm;
import X.InterfaceC647870PMo;
import X.InterfaceC648070PNi;
import X.InterfaceC648240PNz;
import X.InterfaceC651700PaX;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS72S0200000_15;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IHamletAvatarStartContent;
import com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage;
import com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream;
import com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent;
import com.bytedance.android.live.base.model.message.IXplayInitContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget;
import com.bytedance.android.live.liveinteract.hamlet.api.HamletAvatarApi;
import com.bytedance.android.live.liveinteract.hamlet.media.audio.RecordAudioFrameProcessorManager;
import com.bytedance.android.live.liveinteract.hamlet.model.GetXplayInitInfoResponse;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.multicamera.api.MultiCameraApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.api.XplayBasicMessageType;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.api.XplayException;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo;
import com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse;
import com.bytedance.android.livesdk.config.LIVE_BIG_EVENT_ENABLE_LOCAl;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.BigEventAvatarConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import com.ss.bytertc.engine.live.MixedStreamType;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.AudioVADType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.AFLambdaS428S0000000_15;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS97S0100100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class HamletAvatarWidget extends C0C8D implements C0Q26, OnMessageListener, InterfaceC648070PNi {
    public LinkedList<String> A;
    public Disposable B;
    public final StreamSycnInfoConfig C;
    public Disposable D;
    public boolean E;
    public Config.MixStreamType F;
    public boolean G;
    public long H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f5868J;
    public C647770PMe K;
    public final Map<String, C645000PBn> L;
    public final C648040PNf M;
    public final HamletAvatarWidget$mChangeAvatarMessageSendCallback$1 N;

    /* renamed from: O, reason: collision with root package name */
    public final C648130PNo f5869O;
    public long P;
    public long Q;
    public long R;
    public final C647800PMh S;
    public final C0PN6 T;
    public final ViewGroup a;
    public final Function0<C0CBI> b;
    public final Function0<InterfaceC645010PBo> c;
    public InterfaceC651700PaX e;
    public InterfaceC647870PMo f;
    public C0PNL g;
    public Disposable h;
    public C0PN5 i;
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> j;
    public RecordAudioFrameProcessorManager l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC647850PMm f5870m;
    public volatile boolean n;
    public C0PNF o;
    public boolean p;
    public volatile boolean q;
    public View r;
    public C1477710oRq s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f5871t;
    public final C0PNX u;
    public final C0PN4 v;
    public C648160PNr w;
    public IXplayInitContent x;
    public final List<ICameraInfo> y;
    public String z;
    public final CompositeDisposable d = new CompositeDisposable();
    public final C0PHS k = new C0PHS();

    public static void Lg(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1710973434);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0Q26
    public final String za() {
        return this.f5868J;
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        C0PNB.LIZIZ.LIZ(true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C0PNB.LIZIZ.LIZ(false);
    }

    public final C0C8G vh() {
        return (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    @Override // X.C0Q26
    public final boolean Ra() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtLl1 = c0pn5.ll1()) != null) {
            return interfaceC1162204ZtLl1.getValue().booleanValue();
        }
        return false;
    }

    public final void Vh() {
        ALogger.i("HamletAvatar", "stopCheckAudioDelay");
        C0PNF c0pnf = this.o;
        if (c0pnf != null) {
            c0pnf.LIZ();
        }
        this.n = false;
        QmiHandler.removeCallbacks2(this.f5871t, this.u);
        Wh(-1L);
    }

    @Override // X.C0Q26
    public final boolean Y6() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            return true;
        }
        return false;
    }

    @Override // X.C0Q26
    public final Long k3() {
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162704ZyBl1 = c0pn5.bl1()) != null) {
            return interfaceC1162704ZyBl1.getValue();
        }
        return null;
    }

    @Override // X.C0Q26
    public final boolean o5() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtGl1 = c0pn5.gl1()) != null) {
            return interfaceC1162204ZtGl1.getValue().booleanValue();
        }
        return true;
    }

    public final boolean Ig() {
        boolean zBooleanValue;
        C0PNF c0pnf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtIl1 = c0pn5.il1()) != null) {
            zBooleanValue = interfaceC1162204ZtIl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z = C648110PNm.LIZ;
        if (!C0Q6W.LJJJ().LIZLLL() || this.n || (c0pnf = this.o) == null) {
            return false;
        }
        C0PNG<Long> c0png = c0pnf.LIZ;
        if (c0png.LIZJ.get() < c0png.LIZ || zBooleanValue) {
            return false;
        }
        return true;
    }

    public final void Jg() {
        int i;
        C0PNF c0pnf = this.o;
        if (c0pnf != null && (i = c0pnf.LIZ.LIZJ.get()) > 0) {
            Iterator<Long> it = c0pnf.LIZ.LIZIZ.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().longValue();
            }
            long j = jLongValue / i;
            if (j > 0) {
                Wh(j);
            }
        }
    }

    @Override // X.C0Q26
    public final int LLLIIIL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtLl1 = c0pn5.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
            LinkedList<String> linkedList = this.A;
            if (linkedList == null) {
                return 0;
            }
            return CollectionsKt___CollectionsKt.indexOf((List<? extends String>) linkedList, this.z);
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ == null) {
            return 0;
        }
        return interfaceC1129404NdLIZ.LLLIIIL();
    }

    @Override // X.C0Q26
    public final boolean T9() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtLl1 = c0pn5.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
            C0PN5 c0pn52 = this.i;
            if (c0pn52 == null) {
                return false;
            }
            return c0pn52.D;
        }
        C0PN5 c0pn53 = this.i;
        if (c0pn53 == null) {
            return false;
        }
        return c0pn53.C;
    }

    public final void Uh() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCheckAudioDelay, interval=");
        boolean z = C648110PNm.LIZ;
        sb.append(C0Q6W.LJJJ().LJ());
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        this.n = true;
        QmiHandler.removeCallbacks2(this.f5871t, this.u);
        Jg();
        this.f5871t.postDelayed(this.u, C0Q6W.LJJJ().LJ());
    }

    @Override // X.C0Q26
    public final boolean m0() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1162204ZtIl1 = c0pn5LIZ.il1()) != null && interfaceC1162204ZtIl1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void th() {
        Long cameraId;
        List<ICameraInfo> list = this.y;
        if (list != null) {
            for (ICameraInfo iCameraInfo : list) {
                if (iCameraInfo != null && (cameraId = iCameraInfo.getCameraId()) != null) {
                    uh(Long.valueOf(cameraId.longValue()));
                }
            }
        }
    }

    public final void Nh() {
        boolean zBooleanValue;
        boolean z;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        boolean z2 = false;
        if (LLLIIIL() > 0) {
            Ih(false, false);
            return;
        }
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtGl1 = c0pn5.gl1()) != null) {
            zBooleanValue = interfaceC1162204ZtGl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0PN5 c0pn52 = this.i;
        if (c0pn52 != null && (interfaceC1162204ZtDl1 = c0pn52.dl1()) != null && interfaceC1162204ZtDl1.getValue().intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!zBooleanValue && !z) {
            z2 = true;
        }
        Ih(z2, Sc());
    }

    @Override // X.C0Q26
    public final boolean Sc() {
        ArrayList arrayList;
        Collection onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            arrayList = new ArrayList();
            for (Object obj : onlineUserList) {
                if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (iLinkPlayerInfoBridge != null) {
            return ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge);
        }
        return false;
    }

    @Override // X.C0Q26
    public final void r0() {
        HamletAvatarApi hamletAvatarApi = (HamletAvatarApi) LiveClient.get().getService(HamletAvatarApi.class);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Single<C12M5<GetXplayInitInfoResponse>> xplayInitInfo = hamletAvatarApi.getXplayInitInfo(C1883907Ji.LJ(dataCenter).getRoomId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = xplayInitInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 43), 63), new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(59), 63));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0PMn] */
    public final void Qh() {
        InterfaceC647870PMo interfaceC647870PMo;
        C0PNL c0pnl;
        Observable<InterfaceC644720PAl> observableLIZLLL;
        Disposable disposableSubscribe;
        Observable<XplayBasicState> observableLJIIIZ;
        Disposable disposableSubscribe2;
        Observable<XplayException> observableLJIIIIZZ;
        Disposable disposableSubscribe3;
        InterfaceC651700PaX interfaceC651700PaX = this.e;
        Disposable disposable = null;
        if (interfaceC651700PaX != null) {
            interfaceC647870PMo = (InterfaceC647870PMo) interfaceC651700PaX.getService(InterfaceC647870PMo.class);
        } else {
            interfaceC647870PMo = 0;
        }
        this.f = interfaceC647870PMo;
        if (interfaceC647870PMo != 0) {
            interfaceC647870PMo.LJII(new InterfaceC1477820oS1() { // from class: X.0PMn
                @Override // X.InterfaceC1477820oS1
                public final void onCloudPlayerList(List<String> players) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(players, "players");
                    C647790PMg.LIZ.LIZ("onCloudPlayerList ", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("players", String.valueOf(GsonProtectorUtils.toJson(GsonHelper.get(), players)))));
                    HamletAvatarWidget hamletAvatarWidget = this.LIZ;
                    for (String str : players) {
                        C0PN5 c0pn5 = hamletAvatarWidget.i;
                        if (c0pn5 != null) {
                            z = c0pn5.E;
                        } else {
                            z = false;
                        }
                        InterfaceC647870PMo interfaceC647870PMo2 = hamletAvatarWidget.f;
                        if (interfaceC647870PMo2 != null) {
                            interfaceC647870PMo2.LIZ(str, z);
                        }
                    }
                }

                @Override // X.InterfaceC1477820oS1
                public final void LIZ(String str, String str2) {
                    InterfaceC647850PMm interfaceC647850PMm;
                    if (str2 != null) {
                        HamletAvatarWidget hamletAvatarWidget = this.LIZ;
                        if (Intrinsics.areEqual(hamletAvatarWidget.z, str) && (interfaceC647850PMm = hamletAvatarWidget.f5870m) != null) {
                            interfaceC647850PMm.LIZ(str2);
                        }
                    }
                }

                @Override // X.InterfaceC1477820oS1
                public final void LIZIZ(String str, C648030PNe c648030PNe) {
                    C647790PMg.LIZ.LIZ("onFirstFrame ", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playerName", String.valueOf(str)), TuplesKt.to("cloudRtcInfo", String.valueOf(GsonProtectorUtils.toJson(GsonHelper.get(), c648030PNe)))));
                }
            });
        }
        InterfaceC647870PMo interfaceC647870PMo2 = this.f;
        if (interfaceC647870PMo2 != null && (observableLJIIIIZZ = interfaceC647870PMo2.LJIIIIZZ()) != null && (disposableSubscribe3 = observableLJIIIIZZ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 174), 63))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.d);
        }
        InterfaceC647870PMo interfaceC647870PMo3 = this.f;
        if (interfaceC647870PMo3 != null && (observableLJIIIZ = interfaceC647870PMo3.LJIIIZ()) != null && (disposableSubscribe2 = observableLJIIIZ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 175), 63))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
        }
        InterfaceC651700PaX interfaceC651700PaX2 = this.e;
        if (interfaceC651700PaX2 != null) {
            c0pnl = (C0PNL) interfaceC651700PaX2.getService(C0PNL.class);
        } else {
            c0pnl = null;
        }
        this.g = c0pnl;
        if (c0pnl != null) {
            c0pnl.LIZ(XplayBasicMessageType.Orser_Song_Message, this);
        }
        InterfaceC647870PMo interfaceC647870PMo4 = this.f;
        if (interfaceC647870PMo4 != null && (observableLIZLLL = interfaceC647870PMo4.LIZLLL()) != null && (disposableSubscribe = observableLIZLLL.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 176), 63), new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(58), 63))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            disposable = disposableSubscribe;
        }
        this.h = disposable;
    }

    public final void Rh() {
        C0CBI c0cbiInvoke;
        Client client;
        C0CBI c0cbiInvoke2;
        Client client2;
        C0CBI c0cbiInvoke3;
        Client client3;
        C0CBI c0cbiInvoke4;
        Client client4;
        if (this.F != Config.MixStreamType.SERVER_MIX) {
            if (this.I) {
                Function0<C0CBI> function0 = this.b;
                C641020OyP config = null;
                if (function0 != null && (c0cbiInvoke4 = function0.invoke()) != null && (client4 = c0cbiInvoke4.getClient()) != null) {
                    config = client4.getConfig();
                }
                if ((config instanceof C641020OyP) && config != null) {
                    config.LJJLIL = false;
                }
            }
            Function0<C0CBI> function02 = this.b;
            if (function02 != null && (c0cbiInvoke3 = function02.invoke()) != null && (client3 = c0cbiInvoke3.getClient()) != null) {
                client3.LLLFZ(this.F);
            }
            Function0<C0CBI> function03 = this.b;
            if (function03 != null && (c0cbiInvoke2 = function03.invoke()) != null && (client2 = c0cbiInvoke2.getClient()) != null) {
                client2.LIZLLL();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String str : ((LinkedHashMap) this.L).keySet()) {
            Function0<C0CBI> function04 = this.b;
            if (function04 != null && (c0cbiInvoke = function04.invoke()) != null && (client = c0cbiInvoke.getClient()) != null) {
                client.LLLIL(str);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(',');
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
        }
        C647790PMg.LIZ.LIZ("stopAllExtraMixerTask", 2, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("all_tasks", String.valueOf(sb))));
        Map<String, C645000PBn> map = this.L;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        th();
    }

    public final void Xh() {
        Config.MixStreamType mixStreamType;
        Client client;
        C0CBI c0cbiInvoke;
        Client client2;
        C0CBI c0cbiInvoke2;
        Client client3;
        C0CBI c0cbiInvoke3;
        Client client4;
        C0CBI c0cbiInvoke4;
        C0CBI c0cbiInvoke5;
        Client client5;
        C641020OyP config;
        this.P = System.currentTimeMillis();
        Function0<C0CBI> function0 = this.b;
        C641020OyP config2 = null;
        if (function0 != null && (c0cbiInvoke5 = function0.invoke()) != null && (client5 = c0cbiInvoke5.getClient()) != null && (config = client5.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        this.F = mixStreamType;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("lastMixType", String.valueOf(mixStreamType));
        Function0<C0CBI> function02 = this.b;
        if (function02 != null && (c0cbiInvoke4 = function02.invoke()) != null) {
            client = c0cbiInvoke4.getClient();
        } else {
            client = null;
        }
        pairArr[1] = TuplesKt.to("client", String.valueOf(client));
        C647790PMg.LIZ.LIZ("switchMainToServerMix", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr));
        Config.MixStreamType mixStreamType2 = this.F;
        Config.MixStreamType mixStreamType3 = Config.MixStreamType.SERVER_MIX;
        if (mixStreamType2 != mixStreamType3) {
            C647880PMp.LIZ.getClass();
            C647880PMp.LJIIZILJ(LinkMonitorData.HamletAvatarMainMixerSwitchStart, new JSONObject());
            if (new SSettingKey<Boolean>() { // from class: X.0Oqx
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Function0<C0CBI> function03 = this.b;
                if (function03 != null && (c0cbiInvoke3 = function03.invoke()) != null && (client4 = c0cbiInvoke3.getClient()) != null) {
                    config2 = client4.getConfig();
                }
                if ((config2 instanceof C641020OyP) && config2 != null) {
                    config2.LJJLIL = true;
                    config2.LJJLJ = MixedStreamPushMode.ON_START_REQUEST;
                }
                this.I = true;
            }
            Function0<C0CBI> function04 = this.b;
            if (function04 != null && (c0cbiInvoke2 = function04.invoke()) != null && (client3 = c0cbiInvoke2.getClient()) != null) {
                client3.LLLFZ(mixStreamType3);
            }
            Function0<C0CBI> function05 = this.b;
            if (function05 != null && (c0cbiInvoke = function05.invoke()) != null && (client2 = c0cbiInvoke.getClient()) != null) {
                client2.LIZLLL();
            }
        }
    }

    @Override // X.C0Q26
    public final void switchCamera() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        ALogger.i("HamletAvatar", "switchCamera");
        C647790PMg.LIZ.LIZ("switchCamera", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_camera_index", String.valueOf(LLLIIIL()))));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.H;
        if (j > 0 && jCurrentTimeMillis - j < 1000) {
            ToastUtil.centerToast(R.string.__res_0x7f119a0d);
            return;
        }
        this.H = jCurrentTimeMillis;
        C647880PMp.LIZ.getClass();
        C647880PMp.LJIIZILJ(LinkMonitorData.HamletAvatarSwitchCameraStart, new JSONObject());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162204ZtLl1 = c0pn5.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
            InterfaceC647870PMo interfaceC647870PMo = this.f;
            if (interfaceC647870PMo != null) {
                interfaceC647870PMo.LJFF(new ALambdaS97S0100100_15(this, jCurrentTimeMillis2, 1));
                return;
            }
            return;
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ != null) {
            interfaceC1129404NdLIZ.LLLLILI(null, null, false, null, Boolean.FALSE);
        }
        Nh();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        boolean z;
        boolean z2;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC313400CAd interfaceC313400CAdMw2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        Boolean value;
        Long value2;
        View xplayView;
        ViewGroup viewGroup;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyAl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl12;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value3;
        IXplayHamletAvatarInitContent hamletAvatarInit;
        C04NE interactFloatWindowService;
        C0C8G c0c8gVh;
        C0CBI c0cbiLJLJLJ;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        boolean z3 = true;
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null && ((C0CAZ) interactFloatWindowService).LIZ() && (c0c8gVh = vh()) != null && (c0cbiLJLJLJ = c0c8gVh.LJLJLJ()) != null && c0cbiLJLJLJ.LJJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0PN5 c0pn5 = this.i;
            if (c0pn5 != null && (interfaceC1162704ZyBl1 = c0pn5.bl1()) != null && (value3 = interfaceC1162704ZyBl1.getValue()) != null) {
                long jLongValue = value3.longValue();
                IXplayInitContent iXplayInitContent = this.x;
                if (iXplayInitContent != null && (hamletAvatarInit = iXplayInitContent.getHamletAvatarInit()) != null) {
                    hamletAvatarInit.setAvatarId(jLongValue);
                }
            }
            String str = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLZLL(this.x);
            C0PNU c0pnu = new C0PNU();
            c0pnu.LIZIZ = this.e;
            C0PN5 c0pn52 = this.i;
            if (c0pn52 != null && (interfaceC1162204ZtIl12 = c0pn52.il1()) != null) {
                value = interfaceC1162204ZtIl12.getValue();
            } else {
                value = null;
            }
            c0pnu.LIZ = value;
            C0PN5 c0pn53 = this.i;
            if (c0pn53 != null && (interfaceC1162704ZyAl1 = c0pn53.al1()) != null) {
                value2 = interfaceC1162704ZyAl1.getValue();
            } else {
                value2 = null;
            }
            c0pnu.LIZJ = value2;
            C04OI.LIZ().LLLLLL(c0pnu);
            InterfaceC647870PMo interfaceC647870PMo = this.f;
            if (interfaceC647870PMo != null && (xplayView = interfaceC647870PMo.getXplayView()) != null) {
                ViewParent parent = xplayView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, xplayView);
                }
            }
        } else {
            String str2 = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLZLL(null);
            C04OI.LIZ().LLLLLL(null);
        }
        C0PN5 c0pn54 = this.i;
        if (c0pn54 != null && (interfaceC1162204ZtIl1 = c0pn54.il1()) != null && interfaceC1162204ZtIl1.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i = null;
        if (z && z2) {
            z3 = false;
        }
        Kg("widget destroy", z3);
        super.onDestroy();
        C648160PNr c648160PNr = this.w;
        if (c648160PNr != null) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null) {
                c0chzLIZIZ.LJJIIJ(c648160PNr);
            }
        }
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS899S0100000_15(this, 173));
        }
        C0C8G c0c8gVh2 = vh();
        if (c0c8gVh2 != null && (interfaceC313400CAdMw2 = c0c8gVh2.mw()) != null) {
            interfaceC313400CAdMw2.LJIJ(this.S);
        }
        C0PNB.LIZIZ.LJFF(this.T);
        this.d.dispose();
        Vh();
        QmiHandler.removeCallbacksAndMessages2(this.f5871t, null);
        C0C8G c0c8gVh3 = vh();
        if (c0c8gVh3 != null && (interfaceC313400CAdMw = c0c8gVh3.mw()) != null) {
            interfaceC313400CAdMw.LJIJ(this.S);
        }
        RecordAudioFrameProcessorManager recordAudioFrameProcessorManager = this.l;
        if (recordAudioFrameProcessorManager != null) {
            recordAudioFrameProcessorManager.LIZIZ.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Oh() {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget.Oh():void");
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [T, io.reactivex.disposables.Disposable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        boolean z;
        boolean z2;
        List<Long> featureList;
        Object objValueOf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        Collection onlineUserList;
        Object next;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyCl1;
        Observable<AbstractC1443570nYm<Integer>> observableOnValueChanged;
        String idString;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyAl1;
        Long l;
        ViewGroup viewGroup;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        List<Long> featureList2;
        List<Long> featureList3;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        ObservableSource observableSourceEmpty;
        ObservableSource observableSourceEmpty2;
        InterfaceC1702406ep<C0CHZ> interfaceC1702406epZk1;
        C0CHZ value;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        Observable<List<C0CI6>> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1129404Nd interfaceC1129404NdLIZ;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        InterfaceC312270C5u value2;
        InterfaceC312270C5u value3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl12;
        C648160PNr c648160PNr;
        Observable<Integer> observableOnValueChanged4;
        Observable<R> observableCompose;
        Disposable disposableSubscribe5;
        Disposable disposableSubscribe6;
        Disposable disposableSubscribe7;
        InterfaceC1162704Zy<C0PN8> interfaceC1162704ZyZk1;
        Observable<AbstractC1443570nYm<C0PN8>> observableOnValueChanged5;
        Disposable disposableSubscribe8;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCreate();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 42));
        }
        this.o = new C0PNF();
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null) {
            C648160PNr c648160PNr2 = new C648160PNr();
            this.w = c648160PNr2;
            Intrinsics.checkNotNull(c648160PNr2);
            c0chzLIZIZ.LJIJJLI(c648160PNr2);
        }
        Pair pairLIZ = C183P.LIZ(HamletAvatarWidget$initContext$pair$1.INSTANCE);
        C0PN5 c0pn5 = (C0PN5) pairLIZ.getFirst();
        this.i = c0pn5;
        c0pn5.el1().LIZLLL(this);
        C183Q.LIZ(InterfaceC645320PCt.class, c0pn5);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        ?? Subscribe = 0;
        Subscribe = 0;
        Subscribe = 0;
        if (iInteractService != null) {
            linkUserInfoCenter = iInteractService.getLinkUserInfoCenter();
        } else {
            linkUserInfoCenter = null;
        }
        this.j = linkUserInfoCenter;
        if (linkUserInfoCenter != null) {
            linkUserInfoCenter.K(this.f5869O);
        }
        this.d.add((Disposable) pairLIZ.getSecond());
        C0C8G c0c8gVh = vh();
        if (c0c8gVh != null && (interfaceC313400CAdMw = c0c8gVh.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(this.S, true);
        }
        RecordAudioFrameProcessorManager recordAudioFrameProcessorManager = new RecordAudioFrameProcessorManager(this.b);
        this.l = recordAudioFrameProcessorManager;
        recordAudioFrameProcessorManager.LJII();
        C0PN5 c0pn52 = this.i;
        if (c0pn52 != null) {
            Observable<Boolean> observableOnValueChanged6 = c0pn52.ll1().onValueChanged();
            Observable<Boolean> observableOnValueChanged7 = c0pn52.jl1().onValueChanged();
            Observable<Boolean> observableOnValueChanged8 = c0pn52.il1().onValueChanged();
            final AFLambdaS477S0000000_15 aFLambdaS477S0000000_15 = AFLambdaS477S0000000_15.get$arr$(4);
            RxUtilKt.LIZIZ(Observable.combineLatest(observableOnValueChanged6, observableOnValueChanged7, observableOnValueChanged8, new Function3(aFLambdaS477S0000000_15) { // from class: X.0PNW
                public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS477S0000000_15, "function");
                    this.LIZ = aFLambdaS477S0000000_15;
                }

                @Override // io.reactivex.functions.Function3
                public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                    return this.LIZ.invoke(obj, obj2, obj3);
                }
            }).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 166), 63)), this.d);
            Observable<Boolean> observableOnValueChanged9 = c0pn52.ll1().onValueChanged();
            Observable<Boolean> observableOnValueChanged10 = c0pn52.jl1().onValueChanged();
            Observable<Boolean> observableOnValueChanged11 = c0pn52.kl1().onValueChanged();
            final AFLambdaS477S0000000_15 aFLambdaS477S0000000_152 = AFLambdaS477S0000000_15.get$arr$(5);
            RxUtilKt.LIZIZ(Observable.combineLatest(observableOnValueChanged9, observableOnValueChanged10, observableOnValueChanged11, new Function3(aFLambdaS477S0000000_152) { // from class: X.0PNW
                public final /* synthetic */ kotlin.jvm.functions.Function3 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS477S0000000_152, "function");
                    this.LIZ = aFLambdaS477S0000000_152;
                }

                @Override // io.reactivex.functions.Function3
                public final /* synthetic */ Object apply(Object obj, Object obj2, Object obj3) {
                    return this.LIZ.invoke(obj, obj2, obj3);
                }
            }).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 167), 63)), this.d);
            if (C307660Buz.LIZLLL() && (interfaceC1162704ZyZk1 = c0pn52.Zk1()) != null && (observableOnValueChanged5 = interfaceC1162704ZyZk1.onValueChanged()) != null && (disposableSubscribe8 = observableOnValueChanged5.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 130), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe8, this.d);
            }
            Observable<AbstractC1443570nYm<C0PN8>> observableOnValueChanged12 = c0pn52.Zk1().onValueChanged();
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose2 = observableOnValueChanged12.compose(new C945080aal());
            if (observableCompose2 != 0 && (disposableSubscribe7 = observableCompose2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 168), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe7, this.d);
            }
            Observable<R> observableCompose3 = c0pn52.gl1().onValueChanged().compose(new C945080aal());
            if (observableCompose3 != 0 && (disposableSubscribe6 = observableCompose3.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 169), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe6, this.d);
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1 = c0pn52.dl1();
            if (interfaceC1162204ZtDl1 != null && (observableOnValueChanged4 = interfaceC1162204ZtDl1.onValueChanged()) != null && (observableCompose = observableOnValueChanged4.compose(new C945080aal())) != 0 && (disposableSubscribe5 = observableCompose.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 170), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.d);
            }
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtJl12 = interactiveSongContextLIZIZ.jl1()) != null && interfaceC1162204ZtJl12.getValue().booleanValue() && (c648160PNr = this.w) != null) {
                c648160PNr.d = Boolean.TRUE;
                c648160PNr.LJ();
            }
            InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ2.jl1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged3.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 171), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.d);
            }
            C0C62 c0c62LJI = C309360Bxj.LJI(this);
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJI.LJJ();
            if (interfaceC1702406epLJJ == null || (value3 = interfaceC1702406epLJJ.getValue()) == null || (observableSourceEmpty = value3.LIZ()) == null) {
                observableSourceEmpty = Observable.empty();
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = c0c62LJI.LJJ();
            if (interfaceC1702406epLJJ2 == null || (value2 = interfaceC1702406epLJJ2.getValue()) == null || (observableSourceEmpty2 = value2.LJJIIJ()) == null) {
                observableSourceEmpty2 = Observable.empty();
            }
            final AFLambdaS416S0000000_3 aFLambdaS416S0000000_3 = AFLambdaS416S0000000_3.get$arr$(1);
            Observable observableCombineLatest = Observable.combineLatest(observableSourceEmpty, observableSourceEmpty2, new BiFunction(aFLambdaS416S0000000_3) { // from class: X.0PNV
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS416S0000000_3, "function");
                    this.LIZ = aFLambdaS416S0000000_3;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            });
            if (observableCombineLatest != null && (disposableSubscribe3 = observableCombineLatest.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 163), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.d);
            }
            if (C307660Buz.LIZLLL() && (interfaceC1162704Zy = (InterfaceC1162704Zy) c0pn52.f1944m.LIZ(c0pn52, C0PN5.H[10])) != null && (observableOnValueChanged2 = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 164), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
            }
            if (!C307660Buz.LIZLLL() && (interfaceC1129404NdLIZ = C1756906nc.LIZ()) != null) {
                interfaceC1129404NdLIZ.LLLIL(this, new AObjectS72S0200000_15(c0pn52, this, 1));
            }
            C0C8O c0c8oLIZ = C0C8P.LIZ();
            if (c0c8oLIZ != null && (interfaceC1702406epZk1 = c0c8oLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null && (behaviorSubject = value.LJI) != null && (observableObserveOn = behaviorSubject.observeOn(Schedulers.io())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 165), 63))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
        }
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null && (eventHub = currentClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.observe(this, new C309310Bxe(new ALambdaS899S0100000_15(this, 172)));
        }
        ILinkerDetail linkerDetail = C309490Bxw.LIZ().getLinkerDetail();
        if (linkerDetail != null && (featureList3 = linkerDetail.getFeatureList()) != null && featureList3.contains(1L)) {
            z = true;
        } else {
            z = false;
        }
        ILinkerDetail linkerDetail2 = C309490Bxw.LIZ().getLinkerDetail();
        if (linkerDetail2 != null && (featureList2 = linkerDetail2.getFeatureList()) != null && featureList2.contains(2L)) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init featureListContainHamletAvatar:");
        sb.append(z);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        Pair[] pairArr = new Pair[1];
        Gson gson = GsonHelper.get();
        ILinkerDetail linkerDetail3 = C309490Bxw.LIZ().getLinkerDetail();
        if (linkerDetail3 != null) {
            featureList = linkerDetail3.getFeatureList();
        } else {
            featureList = null;
        }
        pairArr[0] = TuplesKt.to("feature_list", GsonProtectorUtils.toJson(gson, featureList));
        C647790PMg.LIZ.LIZ("room enter", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr));
        this.dataCenter.lambda$put$1("data_hamlet_avatar_status", Boolean.valueOf(z));
        C0PN5 c0pn53 = this.i;
        if (c0pn53 != null && (interfaceC1162204ZtIl1 = c0pn53.il1()) != null) {
            interfaceC1162204ZtIl1.setValue(Boolean.valueOf(z2));
        }
        C0PN5 c0pn54 = this.i;
        if (c0pn54 != null) {
            c0pn54.w = z2;
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIILIIL = Boolean.valueOf(z2);
        if (z2 && (viewGroup = this.a) != null) {
            viewGroup.setVisibility(0);
        }
        this.p = C307660Buz.LIZLLL();
        C0PNB c0pnb = C0PNB.LIZIZ;
        c0pnb.LIZIZ();
        c0pnb.LIZJ(this.T);
        C0PN5 c0pn55 = this.i;
        if (c0pn55 != null) {
            Observable<Boolean> observableOnValueChanged13 = c0pn55.fl1().onValueChanged();
            Observable<Boolean> observableOnValueChanged14 = c0pn55.jl1().onValueChanged();
            final AFLambdaS428S0000000_15 aFLambdaS428S0000000_15 = AFLambdaS428S0000000_15.get$arr$(0);
            RxUtilKt.LIZIZ(Observable.combineLatest(observableOnValueChanged13, observableOnValueChanged14, new BiFunction(aFLambdaS428S0000000_15) { // from class: X.0PNV
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS428S0000000_15, "function");
                    this.LIZ = aFLambdaS428S0000000_15;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 177), 63)), this.d);
        }
        String str = LinkmicOnlineFloatWindowManager.W;
        LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ = C04OI.LIZ();
        if (linkmicOnlineFloatWindowManagerLIZ != null) {
            this.x = linkmicOnlineFloatWindowManagerLIZ.LLJJIJIL();
            C0PNU c0pnuLJLLLLLL = linkmicOnlineFloatWindowManagerLIZ.LJLLLLLL();
            C0PN5 c0pn56 = this.i;
            if (c0pn56 != null && (interfaceC1162704ZyAl1 = c0pn56.al1()) != null) {
                if (c0pnuLJLLLLLL != null) {
                    l = c0pnuLJLLLLLL.LIZJ;
                } else {
                    l = null;
                }
                interfaceC1162704ZyAl1.setValue(l);
            }
            String strLJJJJZI = C309430Bxq.LJJJJZI();
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null && (linkUserInfoCenter2 = iVoiceChatGuestServiceLIZ.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter2.getOnlineUserList()) != null) {
                Iterator it = onlineUserList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, strLJJJJZI)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.isEnlarged()) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C0PN5 c0pn57 = this.i;
                    if (c0pn57 != null && (interfaceC1162704ZyCl1 = c0pn57.cl1()) != null && (observableOnValueChanged = interfaceC1162704ZyCl1.onValueChanged()) != null) {
                        Subscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS238S0300000_15(c0pnuLJLLLLLL, (C0PNU) this, (HamletAvatarWidget) objectRef, (Ref.ObjectRef<Disposable>) 5), 63));
                    }
                    objectRef.element = Subscribe;
                    if (Subscribe != 0) {
                        RxUtilKt.LIZIZ(Subscribe, this.d);
                    }
                }
            }
            IXplayInitContent iXplayInitContent = this.x;
            if (iXplayInitContent != null) {
                if (c0pnuLJLLLLLL != null && Intrinsics.areEqual(c0pnuLJLLLLLL.LIZ, Boolean.TRUE)) {
                    this.e = c0pnuLJLLLLLL.LIZIZ;
                    C0PN5 c0pn58 = this.i;
                    if (c0pn58 != null && (interfaceC1162204ZtFl1 = c0pn58.fl1()) != null) {
                        interfaceC1162204ZtFl1.setValue(Boolean.TRUE);
                    }
                    Qh();
                    Bh(iXplayInitContent, false, false, false);
                    Oh();
                } else {
                    Bh(iXplayInitContent, true, true, false);
                }
                Pair[] pairArr2 = new Pair[5];
                pairArr2[0] = TuplesKt.to("init_type", String.valueOf(iXplayInitContent.getInitType()));
                pairArr2[1] = TuplesKt.to("init_param", String.valueOf(iXplayInitContent.getInitParam()));
                pairArr2[2] = TuplesKt.to("channel", String.valueOf(iXplayInitContent.getChannel()));
                pairArr2[3] = TuplesKt.to("game_id", String.valueOf(iXplayInitContent.getGameId()));
                IXplayHamletAvatarInitContent hamletAvatarInit = iXplayInitContent.getHamletAvatarInit();
                if (hamletAvatarInit != null) {
                    objValueOf = Long.valueOf(hamletAvatarInit.getAvatarId());
                } else {
                    objValueOf = "";
                }
                pairArr2[4] = TuplesKt.to("avatar_id", String.valueOf(objValueOf));
                C647790PMg.LIZ.LIZ("resume_from_float_window", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr2));
            }
        }
    }

    @Override // X.C0Q26
    public final void x2(List<Long> avatarIds) {
        Intrinsics.checkNotNullParameter(avatarIds, "avatarIds");
        C0PNC c0pnc = new C0PNC();
        c0pnc.LIZIZ(avatarIds);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), c0pnc);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    public static void Fh(int i) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "action_index_change");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("index", Integer.valueOf(i));
        jsonObject.add("data", jsonObject2);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
        }
    }

    public static void Kh(boolean z) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "xplay_first_frame_state");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("state", Integer.valueOf(z ? 1 : 0));
        jsonObject.add("data", jsonObject2);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
        }
    }

    public static void Th(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "receive_xplay_msg");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("msg", str);
        jsonObject.add("data", jsonObject2);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
        }
    }

    public final boolean Ch(INotifyMultiAvatarPublicStream iNotifyMultiAvatarPublicStream) {
        String strLIZ;
        String rtcRoomId = iNotifyMultiAvatarPublicStream.getRtcRoomId();
        C647770PMe c647770PMe = this.K;
        String strLIZIZ = null;
        if (c647770PMe != null) {
            strLIZ = c647770PMe.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(rtcRoomId, strLIZ)) {
            String rtcUserId = iNotifyMultiAvatarPublicStream.getRtcUserId();
            C647770PMe c647770PMe2 = this.K;
            if (c647770PMe2 != null) {
                strLIZIZ = c647770PMe2.LIZIZ();
            }
            if (Intrinsics.areEqual(rtcUserId, strLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PNS, java.lang.Object] */
    @Override // X.C0Q26
    public final void Jc(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeFullBody, isFullBody:");
        sb.append(z);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        ?? r1 = new C0PNY() { // from class: X.0PNS

            @SerializedName("fullBody")
            public Integer LIZIZ;

            public final void LIZIZ(Integer num) {
                this.LIZIZ = num;
            }
        };
        r1.LIZIZ(Integer.valueOf(z ? 1 : 0));
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Mh(java.lang.Integer r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L35
            int r0 = r4.intValue()
            r2 = 1
            if (r0 != r2) goto L35
        L9:
            X.0PN5 r0 = r3.i
            if (r0 == 0) goto L33
            X.04Zt r0 = r0.gl1()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r0.getValue()
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L32
            X.0PN5 r0 = r3.i
            if (r0 == 0) goto L32
            X.04Zt r1 = r0.gl1()
            if (r1 == 0) goto L32
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r0)
        L32:
            return
        L33:
            r1 = 0
            goto L17
        L35:
            r2 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget.Mh(java.lang.Integer):void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PNH, java.lang.Object] */
    @Override // X.C0Q26
    public final void V5(String bs) {
        Intrinsics.checkNotNullParameter(bs, "bs");
        ?? r2 = new C0PNY() { // from class: X.0PNH

            @SerializedName("blendShape")
            public String LIZIZ;

            @SerializedName("timestamp")
            public long LIZJ;

            public final void LIZIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZJ(long j) {
                this.LIZJ = j;
            }
        };
        r2.LIZIZ(bs);
        r2.LIZJ(System.currentTimeMillis());
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r2);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C0PNL c0pnl = this.g;
        if (c0pnl != null) {
            c0pnl.sendFrequentCustomMessage(json);
        }
    }

    public final void Wh(long j) {
        int i;
        C0CBI c0cbiInvoke;
        if (j > 0) {
            i = 1;
        } else {
            i = 2;
        }
        C647790PMg.LIZ.LIZ("delay_send_audio", i, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("delay_time", String.valueOf(j))));
        Function0<C0CBI> function0 = this.b;
        if (function0 != null && (c0cbiInvoke = function0.invoke()) != null) {
            c0cbiInvoke.LJJJJL(j);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PNK, java.lang.Object] */
    @Override // X.C0Q26
    public final void l8(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAnimation, animationId:");
        sb.append(j);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        ?? r1 = new C0PNY() { // from class: X.0PNK

            @SerializedName("expressionIndex")
            public Long LIZIZ;

            public final void LIZIZ(Long l) {
                this.LIZIZ = l;
            }
        };
        r1.LIZIZ(Long.valueOf(j));
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    @Override // X.C0Q26
    public final void r4(boolean z) {
        C0PN5 c0pn5;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        if (!z && !C0C7H.LJIIJ().LJIIL() && (c0pn5 = this.i) != null && (interfaceC1162204ZtLl1 = c0pn5.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
            Kg("admin changed", true);
        }
    }

    public static void Jh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLynxMultiCameraStatus, multiCamera=");
        sb.append(z);
        sb.append(", trace=");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALogger.e("HamletAvatar", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "multi_camera_status");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("multi_camera_status", Integer.valueOf(z ? 1 : 0));
        jsonObject.add("data", jsonObject2);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
        }
    }

    public static void wh(String str) {
        try {
            C0PNN c0pnn = (C0PNN) GsonHelper.get().fromJson(str, C0PNN.class);
            Integer numLIZIZ = c0pnn.LIZIZ();
            String strLIZJ = c0pnn.LIZJ();
            if ((numLIZIZ == null || numLIZIZ.intValue() != 0) && strLIZJ != null && strLIZJ.length() > 0) {
                ToastUtil.centerToast(strLIZJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ham1", "handleActionRspMessage", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HamletAvatar", O.C("handleActionRspMessage exception=", Log.getStackTraceString(e)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Hh(boolean r7) {
        /*
            r6 = this;
            com.google.gson.JsonObject r4 = new com.google.gson.JsonObject
            r4.<init>()
            X.0PCs r0 = X.C0PN5.G
            r0.getClass()
            X.0PN5 r0 = X.C645310PCs.LIZ()
            r3 = 0
            if (r0 == 0) goto L7c
            X.04Zt r0 = r0.ll1()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 1
            if (r0 != r5) goto L7c
        L24:
            java.lang.String r1 = "type"
            java.lang.String r0 = "render"
            r4.addProperty(r1, r0)
            com.google.gson.JsonObject r2 = new com.google.gson.JsonObject
            r2.<init>()
            java.lang.String r1 = "is_render"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r2.addProperty(r1, r0)
            X.0PN5 r0 = r6.i
            if (r0 == 0) goto L51
            X.04Zy r0 = r0.bl1()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L53
        L51:
            java.lang.String r1 = "0"
        L53:
            java.lang.String r0 = "avatar_id"
            r2.addProperty(r0, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = "is_xplay_running"
            r2.addProperty(r0, r1)
            java.lang.String r0 = "data"
            r4.add(r0, r2)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.0CEk r2 = r0.dynamicService()
            if (r2 == 0) goto L7b
            java.lang.String r1 = "avatar"
            java.lang.String r0 = "avatar_event"
            r2.X3(r1, r4, r0, r3)
        L7b:
            return
        L7c:
            r5 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget.Hh(boolean):void");
    }

    public final void Lh(int i) {
        Observable<C12M5<Object>> observableXplayInitCallback = ((LinkApi) LiveClient.get().getService(LinkApi.class)).xplayInitCallback(C309430Bxq.LJJJJZ(), i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableXplayInitCallback.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS30S0001000_15(i, 0), 63), new AConsumerS94S0100000_6((Function1) new ALambdaS30S0001000_15(i, 1), 63)), this.d);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PNJ, java.lang.Object] */
    @Override // X.C0Q26
    public final void Ob(long j) {
        InterfaceC1162704Zy<Long> interfaceC1162704ZyAl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAnimation, animationId:");
        sb.append(j);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162704ZyAl1 = c0pn5.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(Long.valueOf(j));
        }
        ?? r1 = new C0PNY() { // from class: X.0PNJ

            @SerializedName("animationIndex")
            public Long LIZIZ;

            public final void LIZIZ(Long l) {
                this.LIZIZ = l;
            }
        };
        r1.LIZIZ(Long.valueOf(j));
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    @Override // X.InterfaceC648070PNi
    public final void s6(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ALogger.e("HamletAvatar", O.C("onXplayMessage, msg=", message));
            int i = JSONObjectProtectorUtils.getInt(new JSONObject(message), "messageID");
            if (i != 7 && i != 8 && i != 9 && i != 10) {
                if (i == 11) {
                    xh(message);
                }
            } else {
                Ah(message);
            }
            if (i == 2001 || i == 2002 || i == 2011 || i == 2012) {
                Th(message);
            }
            if (i == 2021 || i == 2022 || i == 2003) {
                wh(message);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ham1", "oxplme", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HamletAvatar", O.C("onXplayMessage exception=", Log.getStackTraceString(e)));
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PNE, java.lang.Object] */
    @Override // X.C0Q26
    public final void sa(long j) {
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar, avatarId:");
        sb.append(j);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (interfaceC1162704ZyBl1 = c0pn5.bl1()) != null) {
            interfaceC1162704ZyBl1.setValue(Long.valueOf(j));
        }
        ?? r1 = new C0PNY() { // from class: X.0PNE

            @SerializedName("avatarID")
            public Long LIZIZ = 0L;

            public final void LIZIZ(Long l) {
                this.LIZIZ = l;
            }
        };
        r1.LIZIZ(Long.valueOf(j));
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, this.N);
    }

    public final void uh(Long l) {
        RxUtilKt.LIZIZ(((MultiCameraApi) LiveClient.get().getService(MultiCameraApi.class)).updateCameraInfo(Long.valueOf(C309430Bxq.LJJJJZ()), l, 4, 2).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(53), 63), new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(54), 63)), this.d);
    }

    @Override // X.C0Q26
    public final void xc(String msg) throws JSONException {
        long jP;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                jP = linkUserInfoCenter.P();
            } else {
                jP = 0;
            }
            JSONObject jSONObject = new JSONObject(msg);
            jSONObject.put("linkVersion", jP);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ALogger.e("HamletAvatar", O.C("sendXplayMessage, msg=", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            Sh(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ham1", "sendXplayMessage", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HamletAvatar", O.C("sendXplayMessage exception=", Log.getStackTraceString(e)));
        }
    }

    public static void xh(String str) throws JSONException {
        String ownerUserIdString;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        boolean z = C648110PNm.LIZ;
        if (!C0Q6W.LJJJ().LJII()) {
            return;
        }
        try {
            C0PNT c0pnt = (C0PNT) GsonHelper.get().fromJson(str, C0PNT.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strLIZJ = c0pnt.LIZJ();
            if (strLIZJ != null && (itKeys = (jSONObject = new JSONObject(strLIZJ)).keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, obj.toString());
                }
            }
            IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL == null || (ownerUserIdString = iRoomLIZLLL.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            linkedHashMap.put("anchor_id", ownerUserIdString);
            linkedHashMap.put("live_type", "voice_live");
            MiddlewareLiveLogger.inst().sendLog(c0pnt.LIZIZ(), linkedHashMap, IRoom.class, C274780Aj3.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ham1", "happlme", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleAppLogMessage exception=");
            sb.append(Log.getStackTraceString(e));
            ALogger.e("HamletAvatar", StringBuilderCache.release(sb));
        }
    }

    public final void Ah(String str) {
        C0PN5 c0pn5;
        Map<Long, Float> map;
        Map<Long, Float> map2;
        Map<Long, Float> map3;
        try {
            C0PND c0pnd = (C0PND) GsonHelper.get().fromJson(str, C0PND.class);
            Integer numLIZ = c0pnd.LIZ();
            if (numLIZ != null) {
                if (numLIZ.intValue() == 7) {
                    Long lLIZIZ = c0pnd.LIZIZ();
                    if (lLIZIZ != null) {
                        C0PN5 c0pn52 = this.i;
                        if (c0pn52 != null && (map3 = c0pn52.i) != null) {
                            map3.put(lLIZIZ, Float.valueOf(0.0f));
                        }
                        Eh(0.0f, lLIZIZ.longValue());
                        return;
                    }
                    return;
                }
                if (numLIZ.intValue() == 8) {
                    Long lLIZIZ2 = c0pnd.LIZIZ();
                    Float fLIZJ = c0pnd.LIZJ();
                    if (lLIZIZ2 != null && fLIZJ != null) {
                        C0PN5 c0pn53 = this.i;
                        if (c0pn53 != null && (map2 = c0pn53.i) != null) {
                            map2.put(lLIZIZ2, fLIZJ);
                        }
                        Eh(fLIZJ.floatValue(), lLIZIZ2.longValue());
                        return;
                    }
                    return;
                }
                if (numLIZ.intValue() == 9) {
                    Long lLIZIZ3 = c0pnd.LIZIZ();
                    if (lLIZIZ3 != null) {
                        C0PN5 c0pn54 = this.i;
                        if (c0pn54 != null && (map = c0pn54.i) != null) {
                            map.put(lLIZIZ3, Float.valueOf(1.0f));
                        }
                        Eh(1.0f, lLIZIZ3.longValue());
                        if (Intrinsics.areEqual(lLIZIZ3, k3()) && (c0pn5 = this.i) != null) {
                            c0pn5.v = 0;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (numLIZ.intValue() == 10) {
                    zh(c0pnd.LIZIZ());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ham1", "havdowme", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HamletAvatar", O.C("handleAvatarDownloadMessage exception=", Log.getStackTraceString(e)));
        }
    }

    public final void Dh(String str) {
        InterfaceC271200AdH commonService;
        InterfaceC639450Ovs liveStream;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        View view;
        C0CBI anchorRtcManager;
        Client client;
        C0CBI anchorRtcManager2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (commonService = iInteractService.getCommonService()) != null && (liveStream = commonService.getLiveStream()) != null) {
            C0PN5 c0pn5 = this.i;
            if (c0pn5 != null && (interfaceC1162204ZtJl1 = c0pn5.jl1()) != null) {
                zBooleanValue = interfaceC1162204ZtJl1.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            C0PN5 c0pn52 = this.i;
            if (c0pn52 != null && (interfaceC1162204ZtLl1 = c0pn52.ll1()) != null) {
                zBooleanValue2 = interfaceC1162204ZtLl1.getValue().booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            if (C307660Buz.LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyAnchorVideoPush, from=");
                sb.append(str);
                sb.append(" isHamletStreamRending=");
                sb.append(zBooleanValue2);
                sb.append(", isRtcClientInited=");
                sb.append(zBooleanValue);
                ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
                if (zBooleanValue2) {
                    boolean z = C648110PNm.LIZ;
                    if (C0Q6W.LJJJ().LJIIIZ()) {
                        this.r = liveStream.getSurfaceView();
                        liveStream.X(null);
                    }
                    Lg(liveStream, 4);
                    liveStream.pauseEffect();
                    C647790PMg.LIZ.LIZ("switch_extern_video_capture", 1, 0, "", null);
                } else {
                    boolean z2 = C648110PNm.LIZ;
                    if (C0Q6W.LJJJ().LJIIIZ() && (view = this.r) != null) {
                        liveStream.X(view);
                    }
                    Lg(liveStream, 5);
                    liveStream.resumeEffect();
                    C647790PMg.LIZ.LIZ("switch_radio_video_capture", 2, 0, "", null);
                }
                if (zBooleanValue) {
                    InterfaceC304490Bps.O3.getClass();
                    InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
                    if (interfaceC304490BpsLIZ != null && (anchorRtcManager2 = interfaceC304490BpsLIZ.getAnchorRtcManager()) != null) {
                        anchorRtcManager2.LJJJLZIJ("hamlet avatar video frame push", false);
                    }
                    InterfaceC304490Bps interfaceC304490BpsLIZ2 = C0C8L.LIZ();
                    if (interfaceC304490BpsLIZ2 != null && (anchorRtcManager = interfaceC304490BpsLIZ2.getAnchorRtcManager()) != null && (client = anchorRtcManager.getClient()) != null) {
                        client.LIZLLL();
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0PNM, java.lang.Object] */
    @Override // X.C0Q26
    public final void Xc(long j) {
        ArrayList arrayList;
        Collection onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            arrayList = new ArrayList();
            for (Object obj : onlineUserList) {
                if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInteractiveAnimation, animationIndex=");
        sb.append(j);
        sb.append(", enlargeUserList.size=");
        sb.append(arrayList.size());
        ALogger.e("wuzhixin", StringBuilderCache.release(sb));
        if (arrayList.size() < 2) {
            ToastUtil.centerToast(R.string.__res_0x7f11905f);
        }
        ?? r1 = new C0PNY() { // from class: X.0PNM

            @SerializedName("animationIndex")
            public long LIZIZ;

            public final void LIZIZ(long j2) {
                this.LIZIZ = j2;
            }
        };
        r1.LIZIZ(j);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    public final void zh(Long l) {
        int i;
        Map<Long, Float> map;
        if (l == null) {
            return;
        }
        if (Intrinsics.areEqual(l, k3())) {
            C647790PMg.LIZ.LIZ("current_avatar_download_failed", 1, 0, "", null);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleAvatarDownloadFailed, avatarId=");
            sb.append(l);
            ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        }
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && (map = c0pn5.i) != null) {
            map.put(l, Float.valueOf(0.0f));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("retryStartXplayIfCan, avatarId=");
        sb2.append(l);
        sb2.append(", currentSelectAvatarID=");
        sb2.append(k3());
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(l, k3())) {
            C0PN5 c0pn52 = this.i;
            if (c0pn52 != null) {
                i = c0pn52.v;
            } else {
                i = 0;
            }
            boolean z = C648110PNm.LIZ;
            if (i < C0Q6W.LJJJ().LJI()) {
                C0PN5 c0pn53 = this.i;
                if (c0pn53 != null) {
                    c0pn53.v = i + 1;
                }
                sa(l.longValue());
                return;
            }
            C0PN5 c0pn54 = this.i;
            if (c0pn54 != null) {
                c0pn54.v = 0;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11b289);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        boolean z;
        long jLongValue;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value;
        long jLongValue2;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl12;
        Long value2;
        Object objValueOf;
        Object obj;
        String initParam;
        String channel;
        String gameId;
        Object objValueOf2;
        Boolean boolValueOf;
        Boolean value3;
        String videoSimulcast;
        IXplayInitContent xplayINitContent;
        IXplayInitContent xplayINitContent2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        IXplayHamletAvatarInitContent hamletAvatarInit;
        IXplayHamletAvatarInitContent hamletAvatarInit2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyCl1;
        C0CBI c0cbiInvoke;
        Client client;
        C0CBI c0cbiInvoke2;
        Client client2;
        Integer value4;
        Long lValueOf;
        String strLIZ;
        long j;
        C0CBI c0cbiInvoke3;
        Client client3;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyCl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl12;
        if (iMessage instanceof ILinkmicEcologyMessage) {
            ILinkmicEcologyMessage iLinkmicEcologyMessage = (ILinkmicEcologyMessage) iMessage;
            int msg_type = iLinkmicEcologyMessage.getMsg_type();
            Integer value5 = null;
            String strLIZIZ = null;
            value5 = null;
            if (msg_type != 3) {
                if (msg_type != 4) {
                    if (msg_type != 5) {
                        if (msg_type != 100) {
                            if (msg_type == 101) {
                                DataCenter dataCenter = this.dataCenter;
                                Boolean bool = Boolean.FALSE;
                                dataCenter.lambda$put$1("data_hamlet_avatar_status", bool);
                                ViewGroup viewGroup = this.a;
                                if (viewGroup != null) {
                                    viewGroup.setVisibility(8);
                                }
                                C0PN5 c0pn5 = this.i;
                                if (c0pn5 != null && (interfaceC1162204ZtIl12 = c0pn5.il1()) != null) {
                                    interfaceC1162204ZtIl12.setValue(bool);
                                }
                                return;
                            }
                            return;
                        }
                        DataCenter dataCenter2 = this.dataCenter;
                        Boolean bool2 = Boolean.TRUE;
                        dataCenter2.lambda$put$1("data_hamlet_avatar_status", bool2);
                        IHamletAvatarStartContent hamletAvatarStartContent = iLinkmicEcologyMessage.getHamletAvatarStartContent();
                        if (hamletAvatarStartContent == null || !hamletAvatarStartContent.getMultiAvatarMode()) {
                            return;
                        }
                        C0PN5 c0pn52 = this.i;
                        if (c0pn52 != null && (interfaceC1162204ZtIl1 = c0pn52.il1()) != null) {
                            interfaceC1162204ZtIl1.setValue(bool2);
                        }
                        C0PN5 c0pn53 = this.i;
                        if (c0pn53 != null) {
                            c0pn53.w = true;
                        }
                        TalkRoomLogUtils.LJIILIIL = bool2;
                        ViewGroup viewGroup2 = this.a;
                        if (viewGroup2 == null) {
                            return;
                        }
                        viewGroup2.setVisibility(0);
                        return;
                    }
                    final INotifyMultiAvatarPublicStream notifyMultiAvatarPublicStream = iLinkmicEcologyMessage.getNotifyMultiAvatarPublicStream();
                    if (notifyMultiAvatarPublicStream != null) {
                        C0PN5.G.getClass();
                        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                        if (c0pn5LIZ != null && (interfaceC1162704ZyCl12 = c0pn5LIZ.cl1()) != null) {
                            value4 = interfaceC1162704ZyCl12.getValue();
                        } else {
                            value4 = null;
                        }
                        if (C307660Buz.LIZLLL() && value4 != null && value4.intValue() == 3) {
                            String prompt = notifyMultiAvatarPublicStream.getPrompt();
                            if (prompt != null && prompt.length() > 0) {
                                ToastUtil.centerToast(prompt);
                            }
                            if (notifyMultiAvatarPublicStream.getStatus() == 0) {
                                if (TextUtils.isEmpty(notifyMultiAvatarPublicStream.getMixStreamTaskId())) {
                                    this.f5868J = notifyMultiAvatarPublicStream.getPublicStreamId();
                                    C0PN5 c0pn54 = this.i;
                                    if (c0pn54 != null) {
                                        c0pn54.y = true;
                                    }
                                    Function0<C0CBI> function0 = this.b;
                                    if (function0 != null && (c0cbiInvoke3 = function0.invoke()) != null && (client3 = c0cbiInvoke3.getClient()) != null) {
                                        client3.LIZLLL();
                                    }
                                    C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
                                    if (c0pn5LIZ2 != null) {
                                        j = c0pn5LIZ2.F;
                                    } else {
                                        j = 0;
                                    }
                                    C647880PMp.LIZ.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                    try {
                                        LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarOpenSuccess;
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("duration", jCurrentTimeMillis);
                                        C647880PMp.LJIIZILJ(linkMonitorData, jSONObject);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorPlayModeOpenSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    C647880PMp.LIZ.getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - 0;
                                    try {
                                        LinkMonitorData linkMonitorData2 = LinkMonitorData.HamletAvatarMainPublicStreamCreateSuccess;
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("duration", jCurrentTimeMillis2);
                                        C647880PMp.LJIIZILJ(linkMonitorData2, jSONObject2);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorMainPublicStreamCreateSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } else {
                                    C647880PMp.LIZ.getClass();
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - 0;
                                    try {
                                        LinkMonitorData linkMonitorData3 = LinkMonitorData.HamletAvatarSubPublicStreamCreateSuccess;
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("duration", jCurrentTimeMillis3);
                                        C647880PMp.LJIIZILJ(linkMonitorData3, jSONObject3);
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorSubPublicStreamCreateSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    if (Ch(notifyMultiAvatarPublicStream)) {
                                        th();
                                        C647790PMg.LIZ.LIZ("createNewCamera start", 1, 0, "", new LinkedHashMap());
                                        C647880PMp.LIZ.getClass();
                                        C647880PMp.LJIIZILJ(LinkMonitorData.HamletAvatarCameraCreateStart, new JSONObject());
                                        final long jCurrentTimeMillis4 = System.currentTimeMillis();
                                        MultiCameraApi multiCameraApi = (MultiCameraApi) LiveClient.get().getService(MultiCameraApi.class);
                                        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
                                        if (iRoomLIZLLL != null) {
                                            lValueOf = Long.valueOf(iRoomLIZLLL.getRoomId());
                                        } else {
                                            lValueOf = null;
                                        }
                                        Single<C12M5<ICreateCameraInfoResponse>> singleCreateCameraInfo = multiCameraApi.createCameraInfo(lValueOf, null, 2);
                                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                                        Disposable disposableSubscribe = singleCreateCameraInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ICreateCameraInfoResponse>, Unit>() { // from class: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget$createNewCamera$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(C12M5<ICreateCameraInfoResponse> c12m5) throws JSONException {
                                                Long cameraId;
                                                String rtmpPushUrl;
                                                String strLIZ2;
                                                String strLIZIZ2;
                                                ICameraInfo camera;
                                                Long cameraId2;
                                                ICameraInfo camera2;
                                                String rtmpPushUrl2;
                                                String strLIZ3;
                                                String strLIZIZ3;
                                                Client client4;
                                                InterfaceC645010PBo interfaceC645010PBoInvoke;
                                                C641020OyP config;
                                                C0CBI c0cbiInvoke4;
                                                ICameraInfo camera3;
                                                ICameraInfo camera4;
                                                C12M5<ICreateCameraInfoResponse> c12m52 = c12m5;
                                                C647880PMp c647880PMp = C647880PMp.LIZ;
                                                long j2 = jCurrentTimeMillis4;
                                                c647880PMp.getClass();
                                                long jCurrentTimeMillis5 = System.currentTimeMillis() - j2;
                                                try {
                                                    LinkMonitorData linkMonitorData4 = LinkMonitorData.HamletAvatarCameraCreateSuccess;
                                                    JSONObject jSONObject4 = new JSONObject();
                                                    jSONObject4.put("duration", jCurrentTimeMillis5);
                                                    C647880PMp.LJIIZILJ(linkMonitorData4, jSONObject4);
                                                } catch (Exception e4) {
                                                    CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorCameraCreateSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                Pair[] pairArr = new Pair[7];
                                                pairArr[0] = TuplesKt.to("logId", String.valueOf(c12m52.logId));
                                                ICreateCameraInfoResponse iCreateCameraInfoResponse = c12m52.LIZJ;
                                                if (iCreateCameraInfoResponse != null && (camera4 = iCreateCameraInfoResponse.getCamera()) != null) {
                                                    cameraId = camera4.getCameraId();
                                                } else {
                                                    cameraId = null;
                                                }
                                                pairArr[1] = TuplesKt.to("cameraId", String.valueOf(cameraId));
                                                ICreateCameraInfoResponse iCreateCameraInfoResponse2 = c12m52.LIZJ;
                                                if (iCreateCameraInfoResponse2 != null && (camera3 = iCreateCameraInfoResponse2.getCamera()) != null) {
                                                    rtmpPushUrl = camera3.getRtmpPushUrl();
                                                } else {
                                                    rtmpPushUrl = null;
                                                }
                                                pairArr[2] = TuplesKt.to("rtmpPushUrl", String.valueOf(rtmpPushUrl));
                                                pairArr[3] = TuplesKt.to("targetStreamInfo_roomId", String.valueOf(notifyMultiAvatarPublicStream.getRtcRoomId()));
                                                pairArr[4] = TuplesKt.to("targetStreamInfo_uid", String.valueOf(notifyMultiAvatarPublicStream.getRtcUserId()));
                                                C647770PMe c647770PMe = this.K;
                                                if (c647770PMe != null) {
                                                    strLIZ2 = c647770PMe.LIZ();
                                                } else {
                                                    strLIZ2 = null;
                                                }
                                                pairArr[5] = TuplesKt.to("currentStreamInfo_roomId", String.valueOf(strLIZ2));
                                                C647770PMe c647770PMe2 = this.K;
                                                if (c647770PMe2 != null) {
                                                    strLIZIZ2 = c647770PMe2.LIZIZ();
                                                } else {
                                                    strLIZIZ2 = null;
                                                }
                                                pairArr[6] = TuplesKt.to("currentStreamInfo_uid", String.valueOf(strLIZIZ2));
                                                C647790PMg.LIZ.LIZ("createNewCamera success", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr));
                                                List<ICameraInfo> list = this.y;
                                                ICreateCameraInfoResponse iCreateCameraInfoResponse3 = c12m52.LIZJ;
                                                if (iCreateCameraInfoResponse3 != null) {
                                                    camera = iCreateCameraInfoResponse3.getCamera();
                                                } else {
                                                    camera = null;
                                                }
                                                ((ArrayList) list).add(camera);
                                                if (this.Ch(notifyMultiAvatarPublicStream)) {
                                                    ICreateCameraInfoResponse iCreateCameraInfoResponse4 = c12m52.LIZJ;
                                                    if (iCreateCameraInfoResponse4 != null && (camera2 = iCreateCameraInfoResponse4.getCamera()) != null && (rtmpPushUrl2 = camera2.getRtmpPushUrl()) != null) {
                                                        HamletAvatarWidget hamletAvatarWidget = this;
                                                        INotifyMultiAvatarPublicStream iNotifyMultiAvatarPublicStream = notifyMultiAvatarPublicStream;
                                                        hamletAvatarWidget.getClass();
                                                        Pair[] pairArr2 = new Pair[6];
                                                        pairArr2[0] = TuplesKt.to("targetStreamInfo_roomId", String.valueOf(iNotifyMultiAvatarPublicStream.getRtcRoomId()));
                                                        pairArr2[1] = TuplesKt.to("targetStreamInfo_uid", String.valueOf(iNotifyMultiAvatarPublicStream.getRtcUserId()));
                                                        pairArr2[2] = TuplesKt.to("publicStreamId", "publicStreamInfo.publicStreamId");
                                                        C647770PMe c647770PMe3 = hamletAvatarWidget.K;
                                                        if (c647770PMe3 != null) {
                                                            strLIZ3 = c647770PMe3.LIZ();
                                                        } else {
                                                            strLIZ3 = null;
                                                        }
                                                        pairArr2[3] = TuplesKt.to("currentStreamInfo_roomId", String.valueOf(strLIZ3));
                                                        C647770PMe c647770PMe4 = hamletAvatarWidget.K;
                                                        if (c647770PMe4 != null) {
                                                            strLIZIZ3 = c647770PMe4.LIZIZ();
                                                        } else {
                                                            strLIZIZ3 = null;
                                                        }
                                                        pairArr2[4] = TuplesKt.to("currentStreamInfo_uid", String.valueOf(strLIZIZ3));
                                                        pairArr2[5] = TuplesKt.to("pushUrl", rtmpPushUrl2);
                                                        C647790PMg.LIZ.LIZ("createAndStartExtraViewStreamMixTask", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr2));
                                                        C647880PMp.LIZ.getClass();
                                                        C647880PMp.LJIIZILJ(LinkMonitorData.HamletAvatarSubMixerStart, new JSONObject());
                                                        hamletAvatarWidget.Q = System.currentTimeMillis();
                                                        Function0<C0CBI> function02 = hamletAvatarWidget.b;
                                                        if (function02 != null && (c0cbiInvoke4 = function02.invoke()) != null) {
                                                            client4 = c0cbiInvoke4.getClient();
                                                        } else {
                                                            client4 = null;
                                                        }
                                                        C0CCD c0ccd = new C0CCD();
                                                        Function0<InterfaceC645010PBo> function03 = hamletAvatarWidget.c;
                                                        if (function03 != null) {
                                                            interfaceC645010PBoInvoke = function03.invoke();
                                                        } else {
                                                            interfaceC645010PBoInvoke = null;
                                                        }
                                                        C645000PBn c645000PBn = new C645000PBn(interfaceC645010PBoInvoke, iNotifyMultiAvatarPublicStream.getPublicStreamId());
                                                        for (String str : ((LinkedHashMap) hamletAvatarWidget.L).keySet()) {
                                                            C645000PBn c645000PBn2 = (C645000PBn) ((LinkedHashMap) hamletAvatarWidget.L).get(str);
                                                            if (c645000PBn2 != null) {
                                                                c645000PBn2.LJFF = iNotifyMultiAvatarPublicStream.getPublicStreamId();
                                                            }
                                                            if (client4 != null) {
                                                                client4.LLLIL(str);
                                                            }
                                                        }
                                                        String mixStreamTaskId = iNotifyMultiAvatarPublicStream.getMixStreamTaskId();
                                                        if (mixStreamTaskId != null) {
                                                            hamletAvatarWidget.L.put(mixStreamTaskId, c645000PBn);
                                                        }
                                                        if (client4 != null) {
                                                            config = client4.getConfig();
                                                        } else {
                                                            config = null;
                                                        }
                                                        c645000PBn.LIZIZ = config;
                                                        c0ccd.LIZ = Config.MixStreamType.SERVER_MIX;
                                                        c0ccd.LIZIZ = rtmpPushUrl2;
                                                        c0ccd.LIZJ = c645000PBn;
                                                        if (client4 != null) {
                                                            client4.LLJZIJLIL(iNotifyMultiAvatarPublicStream.getMixStreamTaskId(), c0ccd);
                                                        }
                                                    }
                                                } else {
                                                    HamletAvatarWidget hamletAvatarWidget2 = this;
                                                    ICameraInfo camera5 = c12m52.LIZJ.getCamera();
                                                    if (camera5 != null) {
                                                        cameraId2 = camera5.getCameraId();
                                                    } else {
                                                        cameraId2 = null;
                                                    }
                                                    hamletAvatarWidget2.uh(cameraId2);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, 63), new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(52), 63));
                                        if (disposableSubscribe != null) {
                                            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
                                        }
                                    }
                                }
                                Pair[] pairArr = new Pair[4];
                                pairArr[0] = TuplesKt.to("targetStreamInfo_roomId", String.valueOf(notifyMultiAvatarPublicStream.getRtcRoomId()));
                                pairArr[1] = TuplesKt.to("targetStreamInfo_uid", String.valueOf(notifyMultiAvatarPublicStream.getRtcUserId()));
                                C647770PMe c647770PMe = this.K;
                                if (c647770PMe != null) {
                                    strLIZ = c647770PMe.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                pairArr[2] = TuplesKt.to("currentStreamInfo_roomId", String.valueOf(strLIZ));
                                C647770PMe c647770PMe2 = this.K;
                                if (c647770PMe2 != null) {
                                    strLIZIZ = c647770PMe2.LIZIZ();
                                }
                                pairArr[3] = TuplesKt.to("currentStreamInfo_uid", String.valueOf(strLIZIZ));
                                C647790PMg.LIZ.LIZ("onMultiAvatarPublicStreamMessageRev", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr));
                            } else if (TextUtils.isEmpty(notifyMultiAvatarPublicStream.getMixStreamTaskId())) {
                                C647880PMp.LIZ.getClass();
                                C647880PMp.LJIIZILJ(LinkMonitorData.HamletAvatarMainPublicStreamCreateFail, new JSONObject());
                            } else {
                                C647880PMp.LIZ.getClass();
                                try {
                                    LinkMonitorData linkMonitorData4 = LinkMonitorData.HamletAvatarSubPublicStreamCreateFail;
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("error_code", 0);
                                    C647880PMp.LJIIZILJ(linkMonitorData4, jSONObject4);
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorSubPublicStreamCreateFailure", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                    try {
                        C647790PMg.LIZ.LIZ("notify_multiAvatar_public_stream_msg", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, GsonHelper.get().toJson(iMessage))));
                        return;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.ham.ham1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                Kg("IM from server", true);
                C647790PMg.LIZ.LIZ("Xplay close message recieved", 2, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_id", String.valueOf(iMessage.getMessageId()))));
                C648160PNr c648160PNr = this.w;
                if (c648160PNr != null) {
                    c648160PNr.b = null;
                    c648160PNr.c = null;
                    c648160PNr.d = null;
                    c648160PNr.LJ();
                }
                if (C648110PNm.LIZJ()) {
                    C647790PMg.LIZ.LIZ("disable_audio_vad_report", 2, 0, "", null);
                    Function0<C0CBI> function02 = this.b;
                    if (function02 != null && (c0cbiInvoke2 = function02.invoke()) != null && (client2 = c0cbiInvoke2.getClient()) != null) {
                        client2.LLIIIL();
                    }
                }
                if (!C0Q6W.LJJJ().LIZ()) {
                    return;
                }
                C647790PMg.LIZ.LIZ("disable_audio_aed_report", 2, 0, "", null);
                Function0<C0CBI> function03 = this.b;
                if (function03 == null || (c0cbiInvoke = function03.invoke()) == null || (client = c0cbiInvoke.getClient()) == null) {
                    return;
                }
                client.LLD();
                return;
            }
            C0PN5.G.getClass();
            C0PN5 c0pn5LIZ3 = C645310PCs.LIZ();
            if (c0pn5LIZ3 != null && (interfaceC1162704ZyCl1 = c0pn5LIZ3.cl1()) != null) {
                value5 = interfaceC1162704ZyCl1.getValue();
            }
            Pair[] pairArr2 = new Pair[11];
            IXplayInitContent xplayINitContent3 = iLinkmicEcologyMessage.getXplayINitContent();
            Object objValueOf3 = "";
            if (xplayINitContent3 == null) {
                objValueOf = "";
            } else {
                objValueOf = Long.valueOf(xplayINitContent3.getInitType());
            }
            pairArr2[0] = TuplesKt.to("init_type", String.valueOf(objValueOf));
            if (value5 == null) {
                obj = "";
            } else {
                obj = value5;
            }
            pairArr2[1] = TuplesKt.to("xplay_state", String.valueOf(obj));
            IXplayInitContent xplayINitContent4 = iLinkmicEcologyMessage.getXplayINitContent();
            if (xplayINitContent4 == null || (initParam = xplayINitContent4.getInitParam()) == null) {
                initParam = "";
            }
            pairArr2[2] = TuplesKt.to("init_param", initParam);
            IXplayInitContent xplayINitContent5 = iLinkmicEcologyMessage.getXplayINitContent();
            if (xplayINitContent5 == null || (channel = xplayINitContent5.getChannel()) == null) {
                channel = "";
            }
            pairArr2[3] = TuplesKt.to("channel", channel);
            IXplayInitContent xplayINitContent6 = iLinkmicEcologyMessage.getXplayINitContent();
            if (xplayINitContent6 == null || (gameId = xplayINitContent6.getGameId()) == null) {
                gameId = "";
            }
            pairArr2[4] = TuplesKt.to("game_id", gameId);
            IXplayInitContent xplayINitContent7 = iLinkmicEcologyMessage.getXplayINitContent();
            if (xplayINitContent7 == null || (hamletAvatarInit2 = xplayINitContent7.getHamletAvatarInit()) == null) {
                objValueOf2 = "";
            } else {
                objValueOf2 = Long.valueOf(hamletAvatarInit2.getAvatarId());
            }
            pairArr2[5] = TuplesKt.to("avatar_id", String.valueOf(objValueOf2));
            IXplayInitContent xplayINitContent8 = iLinkmicEcologyMessage.getXplayINitContent();
            if (xplayINitContent8 != null && (hamletAvatarInit = xplayINitContent8.getHamletAvatarInit()) != null) {
                boolValueOf = Boolean.valueOf(hamletAvatarInit.getMultiAvatarMode());
            } else {
                boolValueOf = null;
            }
            pairArr2[6] = TuplesKt.to("multi_avatar_mode", String.valueOf(boolValueOf));
            C0PN5 c0pn55 = this.i;
            if (c0pn55 != null && (interfaceC1162204ZtJl1 = c0pn55.jl1()) != null) {
                value3 = interfaceC1162204ZtJl1.getValue();
            } else {
                value3 = null;
            }
            pairArr2[7] = TuplesKt.to("rtc_client_inited", String.valueOf(value3));
            pairArr2[8] = TuplesKt.to("msg_id", String.valueOf(iMessage.getMessageId()));
            ILinkmicEcologyMessage iLinkmicEcologyMessage2 = (ILinkmicEcologyMessage) iMessage;
            IXplayInitContent xplayINitContent9 = iLinkmicEcologyMessage2.getXplayINitContent();
            if (xplayINitContent9 == null || (videoSimulcast = xplayINitContent9.getVideoSimulcast()) == null) {
                videoSimulcast = "";
            }
            pairArr2[9] = TuplesKt.to("video_simulcast", videoSimulcast);
            IXplayInitContent xplayINitContent10 = iLinkmicEcologyMessage2.getXplayINitContent();
            if (xplayINitContent10 != null) {
                objValueOf3 = Long.valueOf(xplayINitContent10.getVideoSimulcastIndex());
            }
            pairArr2[10] = TuplesKt.to("video_simulcast_index", String.valueOf(objValueOf3));
            C647790PMg.LIZ.LIZ("init_xplay_message_receive", 1, 0, "", MapsKt__MapsKt.mutableMapOf(pairArr2));
            if ((new SSettingKey<BigEventAvatarConfig>() { // from class: X.0PNb
                {
                    new BigEventAvatarConfig();
                    new BigEventAvatarConfig();
                }
            }.getValue().getEnableBlockInitMsg() && value5 != null && value5.intValue() == 3) || (xplayINitContent = iLinkmicEcologyMessage2.getXplayINitContent()) == null || xplayINitContent.getInitType() != 0 || (xplayINitContent2 = iLinkmicEcologyMessage2.getXplayINitContent()) == null) {
                return;
            }
            this.x = xplayINitContent2;
            Bh(xplayINitContent2, true, true, false);
            IXplayHamletAvatarInitContent hamletAvatarInit3 = xplayINitContent2.getHamletAvatarInit();
            if (hamletAvatarInit3 == null) {
                return;
            }
            long avatarId = hamletAvatarInit3.getAvatarId();
            if (avatarId <= 0) {
                return;
            }
            Observable<C12M5<Object>> observableNotifyAvatarChange = ((LinkApi) LiveClient.get().getService(LinkApi.class)).notifyAvatarChange(C309430Bxq.LJJJJZ(), avatarId);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableNotifyAvatarChange.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS20S0000100_15(avatarId, 1), 63), new AConsumerS94S0100000_6((Function1) AFLambdaS369S0000000_15.get$arr$(57), 63)), this.d);
            return;
        }
        if (!(iMessage instanceof ILinkMicBigEventMessage)) {
            return;
        }
        if (!LIVE_BIG_EVENT_ENABLE_LOCAl.INSTANCE.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LIVE_BIG_EVENT_ENABLE_LOCAl=false messageType=");
            sb.append(((ILinkMicBigEventMessage) iMessage).getMsgType());
            ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
            return;
        }
        ILinkMicBigEventMessage iLinkMicBigEventMessage = (ILinkMicBigEventMessage) iMessage;
        switch (iLinkMicBigEventMessage.getMsgType()) {
            case 14:
                long avatarId2 = iLinkMicBigEventMessage.getSwitch_avatar_content().getAvatarId();
                C0PN5 c0pn56 = this.i;
                if (c0pn56 != null && (interfaceC1162704ZyBl12 = c0pn56.bl1()) != null && (value2 = interfaceC1162704ZyBl12.getValue()) != null) {
                    jLongValue2 = value2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LinkMicBigEventMessage.SwitchAvatar, fromAvatarId:");
                sb2.append(jLongValue2);
                sb2.append(" toAvatarId:");
                sb2.append(avatarId2);
                ALogger.i("HamletAvatar", StringBuilderCache.release(sb2));
                C647790PMg.LIZ.LIZ("receive_big_event_msg", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "switch_avatar_act"), TuplesKt.to("from_id", String.valueOf(jLongValue2)), TuplesKt.to("to_id", String.valueOf(avatarId2))));
                if (jLongValue2 != avatarId2 && avatarId2 > 0) {
                    sa(avatarId2);
                    break;
                }
                break;
            case 15:
                C0PN5 c0pn57 = this.i;
                if (c0pn57 != null && (interfaceC1162704ZyBl1 = c0pn57.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                    jLongValue = value.longValue();
                } else {
                    jLongValue = 0;
                }
                int avatarActionType = iLinkMicBigEventMessage.getSwitch_avatar_action_content().getAvatarActionType();
                long avatarId3 = iLinkMicBigEventMessage.getSwitch_avatar_action_content().getAvatarId();
                long loopActionIndex = iLinkMicBigEventMessage.getSwitch_avatar_action_content().getLoopActionIndex();
                long singleActionId = iLinkMicBigEventMessage.getSwitch_avatar_action_content().getSingleActionId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("LinkMicBigEventMessage.SwitchAvatarAction, currentAvatarId:");
                sb3.append(jLongValue);
                sb3.append(" toChangeActionAvatarId:");
                sb3.append(avatarId3);
                sb3.append(" avatarActionType=");
                sb3.append(avatarActionType);
                sb3.append(" toChangeLoopActionIndex=");
                sb3.append(loopActionIndex);
                sb3.append(" toChangeSingeActionId=");
                sb3.append(singleActionId);
                ALogger.i("HamletAvatar", StringBuilderCache.release(sb3));
                C647790PMg.LIZ.LIZ("receive_big_event_msg", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "switch_avatar_act"), TuplesKt.to("avatar_id", String.valueOf(jLongValue)), TuplesKt.to("to_avatar_id", String.valueOf(avatarId3)), TuplesKt.to("act_type", String.valueOf(avatarActionType)), TuplesKt.to("singe_act_id", String.valueOf(singleActionId)), TuplesKt.to("loop_act_index", String.valueOf(loopActionIndex))));
                if (jLongValue == avatarId3) {
                    if (avatarActionType == LinkMicBigEventMessage.SwitchAvatarActionContent.AvatarActionType.ActionTypeLoop.value && loopActionIndex >= 0) {
                        Ob(loopActionIndex);
                        Fh((int) loopActionIndex);
                        break;
                    } else if (avatarActionType == LinkMicBigEventMessage.SwitchAvatarActionContent.AvatarActionType.ActionTypeSingle.value && singleActionId >= 0) {
                        l8(singleActionId);
                        break;
                    }
                }
                break;
            case 16:
                boolean zLIZJ = C648110PNm.LIZJ();
                int avatarVADMode = iLinkMicBigEventMessage.getSwitch_avatar_vad_mode_content().getAvatarVADMode();
                C647790PMg.LIZ.LIZ("receive_big_event_msg", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "switch_vad_status"), TuplesKt.to("vad_enable_before", String.valueOf(zLIZJ)), TuplesKt.to("to_vad_status", String.valueOf(avatarVADMode))));
                if (avatarVADMode == LinkMicBigEventMessage.SwitchAvatarVADModeContent.AvatarVADMode.VADModeOn.value || avatarVADMode == LinkMicBigEventMessage.SwitchAvatarVADModeContent.AvatarVADMode.VADModeOff.value) {
                    if (avatarVADMode == LinkMicBigEventMessage.SwitchAvatarVADModeContent.AvatarVADMode.VADModeOff.value) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C648110PNm.LIZ = z;
                    boolean zLIZJ2 = C648110PNm.LIZJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("LinkMicBigEventMessage.SwitchAvatarVADMode, vadModeByServer=");
                    sb4.append(avatarVADMode);
                    sb4.append(" isVadEnableBefore=");
                    sb4.append(zLIZJ);
                    sb4.append(" isVadEnableNow=");
                    sb4.append(zLIZJ2);
                    ALogger.i("HamletAvatar", StringBuilderCache.release(sb4));
                    if (zLIZJ != zLIZJ2) {
                        boolean z2 = C0PN0.LIZJ;
                        C0PN0.LIZJ = C648110PNm.LIZJ();
                        break;
                    }
                }
                break;
        }
    }

    public final void Sh(String str, InterfaceC648240PNz interfaceC648240PNz) {
        C0PNL c0pnl = this.g;
        if (c0pnl != null) {
            if (interfaceC648240PNz == null) {
                interfaceC648240PNz = this.M;
            }
            c0pnl.LIZJ(str, interfaceC648240PNz);
        }
    }

    public static void Ih(boolean z, boolean z2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "big_head");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("display", Boolean.valueOf(z));
        jsonObject2.addProperty("talking", Boolean.valueOf(z2));
        jsonObject.add("data", jsonObject2);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
        }
    }

    @Override // X.C0Q26
    public final void F2(int i, boolean z) throws JSONException {
        boolean z2;
        Hh(z);
        if (!z && i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Ih(z2, Sc());
        C647880PMp c647880PMp = C647880PMp.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.R;
        c647880PMp.getClass();
        try {
            LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarFirstSeiDuration;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            C647880PMp.LJIIZILJ(linkMonitorData, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorFirstSeiDuration", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void Eh(float f, long j) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("avatar_id", Long.valueOf(j));
        jsonObject.addProperty("progress", Float.valueOf(f));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("type", "avatar_progress");
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("avatar_progress", jsonObject);
        jsonObject2.add("data", jsonObject3);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("avatar", jsonObject2, "avatar_event", false);
        }
    }

    public final void Kg(String str, boolean z) {
        boolean zBooleanValue;
        int iLLLIIIL;
        boolean zBooleanValue2;
        boolean z2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        ILivePlayerClient currentClient;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        boolean z3 = false;
        if (c0pn5LIZ != null && (interfaceC1162204ZtIl1 = c0pn5LIZ.il1()) != null) {
            zBooleanValue = interfaceC1162204ZtIl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeXPlay reason=");
        sb.append(str);
        sb.append(", isMultiAvatarMode=");
        sb.append(zBooleanValue);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        C0PN5 c0pn5 = this.i;
        if (c0pn5 != null && c0pn5.E && (currentClient = C662830PsU.a.getCurrentClient()) != null) {
            currentClient.unmute("HamletAvatarWidget.closeXPlay");
        }
        this.q = false;
        C0PNL c0pnl = this.g;
        if (c0pnl != null) {
            c0pnl.LIZIZ(XplayBasicMessageType.Orser_Song_Message);
        }
        if (z) {
            C0PNB.LIZIZ.LJ(str);
        }
        C0PN5 c0pn52 = this.i;
        if (c0pn52 != null) {
            c0pn52.ml1();
        }
        if (!zBooleanValue) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("closeXPlay, reason=");
            sb2.append(str);
            Dh(StringBuilderCache.release(sb2));
        }
        RecordAudioFrameProcessorManager recordAudioFrameProcessorManager = this.l;
        if (recordAudioFrameProcessorManager != null) {
            C647790PMg.LIZ.LIZ("stop_audio_frame_observe", 2, 0, "", null);
            for (AbstractC647820PMj abstractC647820PMj = recordAudioFrameProcessorManager.LIZJ; abstractC647820PMj != null; abstractC647820PMj = abstractC647820PMj.LIZ) {
                abstractC647820PMj.LIZJ();
            }
        }
        InterfaceC647850PMm interfaceC647850PMm = this.f5870m;
        if (interfaceC647850PMm != null) {
            interfaceC647850PMm.release();
        }
        Disposable disposable = this.B;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.D;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.G = false;
        if (C307660Buz.LIZLLL()) {
            if (zBooleanValue) {
                Rh();
                return;
            }
            return;
        }
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ != null) {
            iLLLIIIL = interfaceC1129404NdLIZ.LLLIIIL();
        } else {
            iLLLIIIL = 0;
        }
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 != null && (interfaceC1162204ZtGl1 = c0pn5LIZ2.gl1()) != null) {
            zBooleanValue2 = interfaceC1162204ZtGl1.getValue().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        C0PN5 c0pn5LIZ3 = C645310PCs.LIZ();
        if (c0pn5LIZ3 != null && (interfaceC1162204ZtDl1 = c0pn5LIZ3.dl1()) != null && interfaceC1162204ZtDl1.getValue().intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (iLLLIIIL <= 0 && !zBooleanValue2 && !z2) {
            z3 = true;
        }
        Ih(z3, Sc());
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0PNf] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget$mChangeAvatarMessageSendCallback$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0PNo] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0PMh] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0PN6] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PNX] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PN4] */
    public HamletAvatarWidget(HamletInterceptTouchFrameLayout hamletInterceptTouchFrameLayout, Function0 function0, Function0 function02) {
        this.a = hamletInterceptTouchFrameLayout;
        this.b = function0;
        this.c = function02;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HamletAvatarWidget_<init>_hamletMainHandler");
        this.f5871t = transmitHandler;
        this.u = new Runnable() { // from class: X.0PNX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Jg();
            }
        };
        this.v = new Runnable() { // from class: X.0PN4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Integer numValueOf;
                HamletAvatarWidget hamletAvatarWidget = this.a;
                hamletAvatarWidget.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realRetryStartXplay, (lastXplayEnv!=null)=");
                if (hamletAvatarWidget.s != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" currentRetryCount=");
                C0PN5 c0pn5 = hamletAvatarWidget.i;
                if (c0pn5 != null) {
                    numValueOf = Integer.valueOf(c0pn5.u);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", maxCount=");
                boolean z2 = C648110PNm.LIZ;
                sb.append(C0Q6W.LJJJ().LJIILIIL());
                ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
                C1477710oRq c1477710oRq = hamletAvatarWidget.s;
                if (c1477710oRq != null) {
                    hamletAvatarWidget.R = System.currentTimeMillis();
                    C0PNB.LIZIZ.LIZLLL(c1477710oRq, false, true);
                }
            }
        };
        this.y = new ArrayList();
        this.C = new StreamSycnInfoConfig(StreamIndex.STREAM_INDEX_MAIN, 0, StreamSycnInfoConfig.SyncInfoStreamType.SYNC_INFO_STREAM_TYPE_AUDIO);
        this.F = Config.MixStreamType.NONE;
        this.L = new LinkedHashMap();
        this.M = new InterfaceC648240PNz() { // from class: X.0PNf
            @Override // X.InterfaceC648240PNz
            public final void onSendResult(boolean z, int i, String str, String str2) {
            }
        };
        this.N = new InterfaceC648240PNz() { // from class: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget$mChangeAvatarMessageSendCallback$1
            @Override // X.InterfaceC648240PNz
            public final void onSendResult(boolean z, int i, String str, String str2) {
                Long value;
                String string;
                String currentUserIdStr;
                String str3;
                InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
                Long value2;
                String string2;
                InterfaceC1162704Zy<Long> interfaceC1162704ZyBl12;
                Long value3;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                InterfaceC1162704Zy<Long> interfaceC1162704ZyBl13;
                if (z) {
                    ToastUtil.centerToast("形象切换成功");
                    C0PN5 c0pn5 = this.LIZ.i;
                    DataCenter value4 = null;
                    if (c0pn5 != null && (interfaceC1162704ZyBl13 = c0pn5.bl1()) != null) {
                        value = interfaceC1162704ZyBl13.getValue();
                    } else {
                        value = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("play_layout", "avatar");
                    String str4 = "0";
                    if (value == null || (string = value.toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("avatar_id", string);
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                        currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                    } else {
                        currentUserIdStr = null;
                    }
                    linkedHashMap.put("user_id", String.valueOf(currentUserIdStr));
                    boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
                    List<String> list = C665940PxV.LIZ;
                    InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C309360Bxj.LJIIJ().Kb();
                    if (interfaceC1702406epKb != null) {
                        value4 = interfaceC1702406epKb.getValue();
                    }
                    if (DataCenterMiddlewareExKt.isMiddlewareAnchor(value4, false)) {
                        str3 = "anchor";
                    } else if (zIsAdmin) {
                        str3 = "administrator";
                    } else {
                        str3 = "guest";
                    }
                    linkedHashMap.put("enlarge_user_type", str3);
                    String strLJJJJZI = C309430Bxq.LJJJJZI();
                    strLJJJJZI.toString();
                    linkedHashMap.put("enlarge_user_id", strLJJJJZI);
                    C309290Bxc.LIZIZ(linkedHashMap);
                    C310290BzE c310290BzELIZ = C309290Bxc.LIZ();
                    if (c310290BzELIZ != null) {
                        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_request_song_dress_success", c310290BzELIZ.LIZ(linkedHashMap, false), IRoom.class, C274780Aj3.class);
                    }
                    C0PN5 c0pn52 = this.LIZ.i;
                    if (c0pn52 != null && (interfaceC1162704ZyBl12 = c0pn52.bl1()) != null && (value3 = interfaceC1162704ZyBl12.getValue()) != null) {
                        Observable<C12M5<Object>> observableNotifyAvatarChange = ((LinkApi) LiveClient.get().getService(LinkApi.class)).notifyAvatarChange(C309430Bxq.LJJJJZ(), value3.longValue());
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        observableNotifyAvatarChange.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(54), 63), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(55), 63));
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", "avatar_change");
                    JsonObject jsonObject2 = new JsonObject();
                    C0PN5 c0pn53 = this.LIZ.i;
                    if (c0pn53 != null && (interfaceC1162704ZyBl1 = c0pn53.bl1()) != null && (value2 = interfaceC1162704ZyBl1.getValue()) != null && (string2 = value2.toString()) != null) {
                        str4 = string2;
                    }
                    jsonObject2.addProperty("avatar_id", str4);
                    jsonObject.add("data", jsonObject2);
                    InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
                    if (interfaceC314510CEkDynamicService != null) {
                        interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
                    }
                }
            }
        };
        this.f5869O = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0PNo
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                String strLJJJJZI;
                Pair pair;
                String idString;
                boolean zBooleanValue;
                C0C8G c0c8gVh;
                C0CBI c0cbiLJLJLJ;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl12;
                C0PN5 c0pn5;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
                Set set;
                C0PN5 c0pn52;
                InterfaceC1162304Zu interfaceC1162304Zu;
                InterfaceC1162304Zu interfaceC1162304Zu2;
                Pair pair2;
                IBaseUser user;
                String idString2;
                IBaseUser user2;
                String idString3;
                C0PN5 c0pn53 = this.a.i;
                if (c0pn53 != null && c0pn53.isCleared()) {
                    return;
                }
                if (C307660Buz.LIZLLL() && (c0pn5 = this.a.i) != null && (interfaceC1162204ZtIl1 = c0pn5.il1()) != null && interfaceC1162204ZtIl1.getValue().booleanValue()) {
                    this.a.getClass();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (list != null) {
                        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
                            if (iLinkPlayerInfoBridge.isEnlarged() && (user2 = iLinkPlayerInfoBridge.getUser()) != null && (idString3 = user2.getIdString()) != null) {
                                linkedHashSet.add(idString3);
                            }
                        }
                    }
                    this.a.getClass();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    if (list != null) {
                        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 : list) {
                            if (!iLinkPlayerInfoBridge2.isEnlarged() && (user = iLinkPlayerInfoBridge2.getUser()) != null && (idString2 = user.getIdString()) != null) {
                                linkedHashSet2.add(idString2);
                            }
                        }
                    }
                    C0PN5 c0pn54 = this.a.i;
                    if (c0pn54 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c0pn54.f1944m.LIZ(c0pn54, C0PN5.H[10])) != null && (pair2 = (Pair) interfaceC1162304Zu2.getValue()) != null) {
                        set = (Set) pair2.getFirst();
                    } else {
                        set = null;
                    }
                    this.a.getClass();
                    if ((set == null || linkedHashSet.size() != set.size() || !linkedHashSet.containsAll(set) || !set.containsAll(linkedHashSet)) && (c0pn52 = this.a.i) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pn52.f1944m.LIZ(c0pn52, C0PN5.H[10])) != null) {
                        interfaceC1162304Zu.setValue(new Pair(linkedHashSet, linkedHashSet2));
                    }
                }
                this.a.getClass();
                if (list != null && (strLJJJJZI = C309430Bxq.LJJJJZI()) != null && strLJJJJZI.length() != 0) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                    Iterator it = copyOnWriteArrayList.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IBaseUser user3 = ((ILinkPlayerInfoBridge) it.next()).getUser();
                        if (user3 != null) {
                            idString = user3.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, strLJJJJZI)) {
                            if (i < 0 || i >= copyOnWriteArrayList.size() || !((ILinkPlayerInfoBridge) copyOnWriteArrayList.get(i)).isEnlarged()) {
                                break;
                            } else {
                                pair = new Pair(Boolean.TRUE, Integer.valueOf(i));
                            }
                        } else {
                            i++;
                        }
                    }
                    pair = new Pair(Boolean.FALSE, 0);
                } else {
                    pair = new Pair(Boolean.FALSE, 0);
                }
                boolean zBooleanValue2 = ((Boolean) pair.getFirst()).booleanValue();
                C0PN5 c0pn55 = this.a.i;
                if (c0pn55 != null && (interfaceC1162204ZtKl12 = c0pn55.kl1()) != null) {
                    zBooleanValue = interfaceC1162204ZtKl12.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOnlineListChanged, selfIsCPositionUser=");
                sb.append(zBooleanValue2);
                sb.append(", lastSelfCPosition=");
                sb.append(zBooleanValue);
                ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
                if (zBooleanValue != zBooleanValue2) {
                    C0PN5 c0pn56 = this.a.i;
                    if (c0pn56 != null && (interfaceC1162204ZtKl1 = c0pn56.kl1()) != null) {
                        interfaceC1162204ZtKl1.setValue(Boolean.valueOf(zBooleanValue2));
                    }
                    C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.a.dataCenter.hashCode()));
                    if (c1631206KdLIZ != null) {
                        c1631206KdLIZ.LIZIZ(new C1587250rIW(false, true, "HAMLET_AVATAR_C_POSITION_CHANGED"));
                    }
                }
                if (zBooleanValue && !zBooleanValue2 && (c0c8gVh = this.a.vh()) != null && (c0cbiLJLJLJ = c0c8gVh.LJLJLJ()) != null && c0cbiLJLJLJ.LJJ()) {
                    this.a.Vh();
                }
            }
        };
        this.S = new C0CLA() { // from class: X.0PMh
            @Override // X.C0CA4
            public final /* synthetic */ void A2() {
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void B() {
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LJJJJ() {
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC299950BiY
            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                C299920BiV.LIZ(operateType, baseCheckException);
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CA3
            public final /* synthetic */ void W4() {
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                return null;
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void o0() {
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void q0() {
            }

            @Override // X.C0CLA
            public final /* synthetic */ void q9() {
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.C0CLA
            public final void LLLLLLLZIL() {
                C0PN5 c0pn5 = this.a.i;
                if (c0pn5 != null && !c0pn5.isCleared()) {
                    C0PN5 c0pn52 = this.a.i;
                    if (c0pn52 != null) {
                        c0pn52.E = false;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1 = c0pn52.ll1();
                        if (interfaceC1162204ZtLl1 != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
                            HamletAvatarWidget hamletAvatarWidget = this.a;
                            hamletAvatarWidget.getClass();
                            String json = GsonProtectorUtils.toJson(GsonHelper.get(), new C0PNY() { // from class: X.0PMi
                            });
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            hamletAvatarWidget.Sh(json, null);
                            C647790PMg.LIZ.LIZ("audienceBecomingGuest", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("custom_msg", String.valueOf(json))));
                        }
                    }
                    InterfaceC647870PMo interfaceC647870PMo = this.a.f;
                    if (interfaceC647870PMo != null) {
                        Iterator<T> it = interfaceC647870PMo.LLZZLLIL().iterator();
                        while (it.hasNext()) {
                            interfaceC647870PMo.LIZ(((C648030PNe) it.next()).LIZ, false);
                        }
                    }
                }
            }

            @Override // X.InterfaceC316290CLg
            public final void q1(long j, Client client) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
                Intrinsics.checkNotNullParameter(client, "client");
                ALogger.i("HamletAvatar", "onRtcClientInitSuccess");
                C0PN5 c0pn5 = this.a.i;
                if (c0pn5 != null && !c0pn5.isCleared()) {
                    C0PN5 c0pn52 = this.a.i;
                    if (c0pn52 != null && (interfaceC1162204ZtJl1 = c0pn52.jl1()) != null) {
                        interfaceC1162204ZtJl1.setValue(Boolean.TRUE);
                    }
                    C0PN5.G.getClass();
                    C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                    if (c0pn5LIZ == null || (interfaceC1162204ZtIl1 = c0pn5LIZ.il1()) == null || !interfaceC1162204ZtIl1.getValue().booleanValue()) {
                        this.a.Dh("onRtcClientInitSuccess");
                    }
                    if (C307660Buz.LIZLLL()) {
                        HamletAvatarWidget hamletAvatarWidget = this.a;
                        if (hamletAvatarWidget.G) {
                            hamletAvatarWidget.Xh();
                        }
                    }
                }
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) throws JSONException {
                C0PN5 c0pn5;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
                C0PN5 c0pn52;
                C0PN5 c0pn53;
                InterfaceC1162304Zu interfaceC1162304Zu;
                C0PN5 c0pn54;
                C0PN5 c0pn55;
                InterfaceC1162304Zu interfaceC1162304Zu2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(Arrays.copyOf(params, params.length), "params");
                if (i != 5) {
                    if (i != 401) {
                        if (i != 28) {
                            if (i != 29) {
                                switch (i) {
                                    case 404:
                                        if (params.length > 1) {
                                            Object obj = params[0];
                                            String str = (String) params[1];
                                            if (params.length > 2) {
                                                Object obj2 = params[2];
                                                if (!(obj2 instanceof Boolean)) {
                                                    obj2 = null;
                                                }
                                                if (!Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                                }
                                            } else if (str != null && str.length() != 0) {
                                            }
                                            C0PN5 c0pn56 = this.a.i;
                                            if (c0pn56 != null) {
                                                c0pn56.z = Intrinsics.areEqual(obj, Integer.valueOf(MixedStreamType.MIXED_STREAM_TYPE_BY_SERVER.value()));
                                            }
                                            Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                                            final HamletAvatarWidget hamletAvatarWidget = this.a;
                                            handlerLIZIZ.post(new Runnable() { // from class: X.0PMf
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C0CBI c0cbiInvoke;
                                                    Client client2;
                                                    Function0<C0CBI> function03 = hamletAvatarWidget.b;
                                                    if (function03 != null && (c0cbiInvoke = function03.invoke()) != null && (client2 = c0cbiInvoke.getClient()) != null) {
                                                        client2.LIZLLL();
                                                    }
                                                }
                                            });
                                            C647880PMp c647880PMp = C647880PMp.LIZ;
                                            long j2 = this.a.P;
                                            c647880PMp.getClass();
                                            C647880PMp.LJIJI(j2);
                                            break;
                                        }
                                        break;
                                    case 405:
                                        int i2 = (int) j;
                                        C647880PMp.LIZ.getClass();
                                        try {
                                            LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarSubMixerStartFail;
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("error_code", i2);
                                            C647880PMp.LJIIZILJ(linkMonitorData, jSONObject);
                                            break;
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorSubMixerStartFailure", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                    case 406:
                                        C647880PMp c647880PMp2 = C647880PMp.LIZ;
                                        long j3 = this.a.Q;
                                        c647880PMp2.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - j3;
                                        try {
                                            LinkMonitorData linkMonitorData2 = LinkMonitorData.HamletAvatarSubMixerStartSuccess;
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put("duration", jCurrentTimeMillis);
                                            C647880PMp.LJIIZILJ(linkMonitorData2, jSONObject2);
                                            break;
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorSubMixerStartSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                }
                                return;
                            }
                            if (params.length == 0 || (c0pn54 = this.a.i) == null || c0pn54.isCleared()) {
                                return;
                            }
                            Object obj3 = params[0];
                            if (!(obj3 instanceof AudioAEDType) || (c0pn55 = this.a.i) == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c0pn55.f1945t.LIZ(c0pn55, C0PN5.H[17])) == null) {
                                return;
                            }
                            interfaceC1162304Zu2.setValue(Integer.valueOf(((AudioAEDType) obj3).value()));
                            return;
                        }
                        if (params.length == 0 || (c0pn52 = this.a.i) == null || c0pn52.isCleared()) {
                            return;
                        }
                        Object obj4 = params[0];
                        if (!(obj4 instanceof AudioVADType) || (c0pn53 = this.a.i) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pn53.s.LIZ(c0pn53, C0PN5.H[16])) == null) {
                            return;
                        }
                        interfaceC1162304Zu.setValue(Integer.valueOf(((AudioVADType) obj4).value()));
                        return;
                    }
                    if (j == 0) {
                        return;
                    }
                    int i3 = (int) j;
                    C647880PMp.LIZ.getClass();
                    try {
                        LinkMonitorData linkMonitorData3 = LinkMonitorData.HamletAvatarMainMixerSwitchFail;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("error_code", i3);
                        C647880PMp.LJIIZILJ(linkMonitorData3, jSONObject3);
                        return;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorMainMixerSwitchFailure", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                C0PN5 c0pn57 = this.a.i;
                if (c0pn57 != null && !c0pn57.isCleared() && (c0pn5 = this.a.i) != null && (interfaceC1162204ZtJl1 = c0pn5.jl1()) != null) {
                    interfaceC1162204ZtJl1.setValue(Boolean.FALSE);
                }
                ALogger.i("HamletAvatar", "MSG_INFO_END_SUCCEED");
                RecordAudioFrameProcessorManager recordAudioFrameProcessorManager = this.a.l;
                if (recordAudioFrameProcessorManager == null) {
                    return;
                }
                C647790PMg.LIZ.LIZ("stop_audio_frame_observe", 2, 0, "", null);
                for (AbstractC647820PMj abstractC647820PMj = recordAudioFrameProcessorManager.LIZJ; abstractC647820PMj != null; abstractC647820PMj = abstractC647820PMj.LIZ) {
                    abstractC647820PMj.LIZJ();
                }
            }
        };
        this.T = new InterfaceC1466950oAU() { // from class: X.0PN6
            @Override // X.InterfaceC1466950oAU
            public final void LIZLLL(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                ALogger.i("HamletAvatar", "onInstanceCreate");
                HamletAvatarWidget hamletAvatarWidget = this.LIZ;
                hamletAvatarWidget.e = instance;
                hamletAvatarWidget.Qh();
            }

            @Override // X.InterfaceC1466950oAU
            public final void LIZ(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                ALogger.i("HamletAvatar", "onInstanceDestroy");
                HamletAvatarWidget hamletAvatarWidget = this.LIZ;
                hamletAvatarWidget.getClass();
                if (C307660Buz.LIZLLL()) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS312S0000000_15.get$arr$(77));
                }
                Disposable disposable = hamletAvatarWidget.h;
                if (disposable != null) {
                    disposable.dispose();
                }
                ViewGroup viewGroup = hamletAvatarWidget.a;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                C0PNL c0pnl = hamletAvatarWidget.g;
                if (c0pnl != null) {
                    c0pnl.LIZIZ(XplayBasicMessageType.Orser_Song_Message);
                }
                hamletAvatarWidget.f = null;
                HamletAvatarWidget.Kh(false);
                hamletAvatarWidget.Kg("onXplayDestory", true);
                this.LIZ.e = null;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PNA, java.lang.Object] */
    @Override // X.C0Q26
    public final void a0(long j, long j2, Long l) {
        if (!LivePluginProperties.LIZJ.LIZ().booleanValue() && j > 0) {
            boolean z = C648110PNm.LIZ;
            final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 131);
            try {
                Context contextLJI = C1621630sBy.LJI();
                if (contextLJI != null) {
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI), "live_hamlet_avatar");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    String str = (String) C0Q6W.K2.getValue(null, C0Q6W.LIZ[424]);
                    String lastPathSegment = Uri.parse(str).getLastPathSegment();
                    if (lastPathSegment != null) {
                        File file2 = new File(file, lastPathSegment);
                        if (file2.exists()) {
                            String absolutePath = file2.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            aLambdaS890S0100000_6.invoke(absolutePath);
                        } else {
                            final DownloadTask downloadTaskWith = BaseDownloader.with(contextLJI);
                            downloadTaskWith.url(str);
                            downloadTaskWith.name(lastPathSegment);
                            downloadTaskWith.monitorScene("hamlet_guide_image_download");
                            downloadTaskWith.savePath(file.getAbsolutePath());
                            downloadTaskWith.onlyWifi(false);
                            downloadTaskWith.retryCount(2);
                            downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0KG2
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    String targetFilePath;
                                    super.onSuccessed(downloadInfo);
                                    if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                                        aLambdaS890S0100000_6.invoke(targetFilePath);
                                    }
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    super.onFailed(downloadInfo, baseException);
                                }
                            });
                            Single.create(new SingleOnSubscribe() { // from class: X.0Dd9
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<Object> singleEmitter) {
                                    downloadTaskWith.download();
                                }
                            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.ham2", "dowguweb1fi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinCPosition, avatarId:");
        sb.append(j);
        sb.append("， version:");
        sb.append(j2);
        sb.append(", position=");
        sb.append(l);
        ALogger.i("HamletAvatar", StringBuilderCache.release(sb));
        ?? r1 = new C0PNY() { // from class: X.0PNA

            @SerializedName("avatarID")
            public long LIZIZ;

            @SerializedName("version")
            public long LIZJ;

            @SerializedName("position")
            public Long LIZLLL = 0L;

            public final void LIZIZ(long j3) {
                this.LIZIZ = j3;
            }

            public final void LIZJ(Long l2) {
                this.LIZLLL = l2;
            }

            public final void LIZLLL(long j3) {
                this.LIZJ = j3;
            }
        };
        r1.LIZIZ(j);
        r1.LIZLLL(j2);
        r1.LIZJ(l);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Sh(json, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0389  */
    /* JADX WARN: Type inference failed for: r1v19, types: [X.0PN7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh(com.bytedance.android.live.base.model.message.IXplayInitContent r40, boolean r41, boolean r42, boolean r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget.Bh(com.bytedance.android.live.base.model.message.IXplayInitContent, boolean, boolean, boolean):void");
    }
}
