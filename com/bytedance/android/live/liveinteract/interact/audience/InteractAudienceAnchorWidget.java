package com.bytedance.android.live.liveinteract.interact.audience;

import X.C0BSG;
import X.C0BST;
import X.C0BZ6;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C5O;
import X.C0C62;
import X.C0C7H;
import X.C0C85;
import X.C0C9E;
import X.C0CB7;
import X.C0CKN;
import X.C0CLT;
import X.C0CNN;
import X.C0PAR;
import X.C0Q6W;
import X.C0Q6Z;
import X.C0XNL;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C1989507k2;
import X.C21248617yr;
import X.C274780Aj3;
import X.C292570BSa;
import X.C293240BUp;
import X.C294510BZm;
import X.C294890BaO;
import X.C294920BaR;
import X.C295190Bas;
import X.C295830Bbu;
import X.C297320BeJ;
import X.C297540Bef;
import X.C297730Bey;
import X.C300230Bj0;
import X.C304610Bq4;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307070Bu2;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309570By4;
import X.C309580By5;
import X.C310000Byl;
import X.C310440BzT;
import X.C312360C6d;
import X.C312610C7c;
import X.C312620C7d;
import X.C312630C7e;
import X.C316830CNi;
import X.C640880OyB;
import X.C641020OyP;
import X.C645060PBt;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2472109fg;
import X.InterfaceC271210AdI;
import X.InterfaceC295540BbR;
import X.InterfaceC311580C3d;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC641520OzD;
import X.InterfaceC645080PBv;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0300000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.OpenPanelType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAnchorContext;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicChannelKickOutMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class InteractAudienceAnchorWidget extends BaseAnchorLinkWidget<ILinkPlayerInfoBridge> implements Observer<KVData>, InterfaceC645080PBv, InterfaceC295540BbR, OnMessageListener {
    public boolean A;
    public IMessageManager B;
    public long C;
    public int D;
    public final InterfaceC316240CLb q;
    public LinkUserInfoCenterV2 r;
    public C309570By4 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5872t;
    public C640880OyB u;
    public InterfaceC641520OzD v;
    public C641020OyP w;
    public final CompositeDisposable x;
    public final C312610C7c y;
    public InterfaceC311580C3d z;

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public int Fh() {
        return 1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    public int Yh() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4282;
    }

    @Override // X.C0C8F
    public int getScene() {
        return 4;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    /* renamed from: if, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo296if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public final void onEvent(C304610Bq4 c304610Bq4) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC316240CLb B3() {
        return this.q;
    }

    @Override // X.InterfaceC295540BbR
    public C309570By4 LJJIJIIJI() {
        return this.s;
    }

    public final C641020OyP Xh() {
        return this.w;
    }

    public final InterfaceC641520OzD Zh() {
        return this.v;
    }

    public final C640880OyB ai() {
        return this.u;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public InterfaceC316240CLb th() {
        return this.q;
    }

    @Override // X.InterfaceC295540BbR
    public C0C85 LLLLIIIILLL() {
        return Bh();
    }

    @Override // X.InterfaceC295540BbR
    public InterfaceC639450Ovs Qa() {
        return this.q.getLiveStream();
    }

    @Override // X.InterfaceC295540BbR
    public boolean isEngineOn() {
        return Eh().p;
    }

    public void LJJZZIII() {
        this.A = true;
        Eh().LJLILLLLZI();
    }

    @Override // X.InterfaceC295540BbR
    public int LLILLIZIL() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            return linkUserInfoCenterV2.LIZJ();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        if (Eh().p) {
            Eh().onPause();
            getLinkUserCenter().onEnterBackground();
        }
        super.onPause();
    }

    private final void ei() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
                Boolean boolLIZ = C0C07.LLJJJIL.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                TalkRoomLogUtils.LLIL("interact_chat", boolLIZ.booleanValue());
                dataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJFF() {
        boolean zBooleanValue;
        Boolean bool;
        super.LJFF();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Eh().getClass();
            dataCenter.lambda$put$1("data_interact_debug_info", new C312630C7e());
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c0c3eLIZ.Pg(LiveAudienceAvatarConfig.DEFAULT, zBooleanValue);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJJJJ() {
        C645060PBt c645060PBt;
        CheckLinkIdUtils checkLinkIdUtils;
        InterfaceC641520OzD interfaceC641520OzD = this.v;
        if ((interfaceC641520OzD instanceof C645060PBt) && (c645060PBt = (C645060PBt) interfaceC641520OzD) != null && (checkLinkIdUtils = c645060PBt.LJIIIIZZ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
        if (this.A) {
            this.A = false;
            InterfaceC311580C3d interfaceC311580C3d = this.z;
            if (interfaceC311580C3d != null) {
                interfaceC311580C3d.onSuccess();
                return;
            }
            return;
        }
        super.LJJJJ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        if (Eh().p) {
            Eh().onResume();
            getLinkUserCenter().onEnterForeground();
        }
        C312620C7d.LIZJ(4);
        C312620C7d.LIZIZ();
    }

    @Override // X.InterfaceC295540BbR
    public void showInviteAndPermitDialog() {
        LinkDialog linkDialogLIZ = LinkDialog.builder(this.dataCenter, this).LIZ();
        linkDialogLIZ.setInitFragment(C293240BUp.CV(linkDialogLIZ, this.dataCenter));
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            linkDialogLIZ.show(supportFragmentManager, "LinkDialog");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.InterfaceC295540BbR
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserCenter() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        if (this.r == null) {
            if (C0Q6W.LJLJJI().LJIIL()) {
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                if (!(linkUserInfoCenter instanceof LinkUserInfoCenterV2) || (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter) == null) {
                    IRoom room = getRoom();
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    linkUserInfoCenterV2 = new LinkUserInfoCenterV2(room, dataCenter);
                }
                this.r = linkUserInfoCenterV2;
            } else {
                IRoom room2 = getRoom();
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                this.r = new LinkUserInfoCenterV2(room2, dataCenter2);
            }
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV22 = this.r;
        Intrinsics.checkNotNull(linkUserInfoCenterV22, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2");
        return linkUserInfoCenterV22;
    }

    private final void li() {
        Map<String, C0CLT> map;
        C309570By4 c309570By4;
        float f;
        RtcManager rtcManagerEh = Eh();
        if (rtcManagerEh != null && (map = rtcManagerEh.D) != null) {
            for (Map.Entry<String, C0CLT> entry : map.entrySet()) {
                entry.getKey();
                Object obj = entry.getValue().LIZ;
                if ((obj instanceof ILayerControl.ILayer) && (c309570By4 = this.s) != null) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.core.ILayerControl.ILayer");
                    ILayerControl.ILayer iLayer = (ILayerControl.ILayer) obj;
                    if (c309570By4.F != null) {
                        VideoMixer.VideoMixerDescription layerDescription = iLayer.getLayerDescription();
                        DataCenter dataCenter = c309570By4.F;
                        Boolean bool = Boolean.FALSE;
                        float fLJIL = C1621630sBy.LJIL() * 1.0f;
                        float fLIZJ = (fLJIL - (C1621630sBy.LIZJ(8.0f) * 2)) - C1621630sBy.LIZJ(36.0f);
                        if (((Boolean) ((Pair) dataCenter.get("data_broadcast_stream_size_adjusted", (String) Pair.create(bool, bool))).second).booleanValue()) {
                            f = 1.0f;
                        } else {
                            f = (fLIZJ * 1.0f) / fLJIL;
                        }
                        layerDescription.setTop(f - ((c309570By4.p * 1.0f) / fLJIL));
                        layerDescription.setBottom(f);
                        iLayer.updateDescription(layerDescription);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC295540BbR
    public void If() {
        Integer value;
        String value2;
        Integer value3;
        String value4;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params : openPanelType = ");
        InterfaceC1162204Zt<Integer> openPanelType = c0c62LJI.getOpenPanelType();
        String source = null;
        if (openPanelType != null) {
            value = openPanelType.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", platformActivityId = ");
        InterfaceC1162204Zt<String> interfaceC1162204ZtLJIL = c0c62LJI.LJIL();
        if (interfaceC1162204ZtLJIL != null) {
            value2 = interfaceC1162204ZtLJIL.getValue();
        } else {
            value2 = null;
        }
        sb.append(value2);
        ALogger.d("open_panel_for_schema", StringBuilderCache.release(sb));
        InterfaceC1162204Zt<Integer> openPanelType2 = c0c62LJI.getOpenPanelType();
        if (openPanelType2 != null) {
            value3 = openPanelType2.getValue();
        } else {
            value3 = null;
        }
        InterfaceC1162204Zt<String> interfaceC1162204ZtLJIL2 = c0c62LJI.LJIL();
        if (interfaceC1162204ZtLJIL2 != null) {
            value4 = interfaceC1162204ZtLJIL2.getValue();
        } else {
            value4 = null;
        }
        C0CB7.LJJJJLI(value3, value4);
        if (C294890BaO.LJII()) {
            if (C294920BaR.LJ()) {
                InterfaceC271210AdI interactAudienceService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService();
                Context context = this.context;
                InterfaceC1162204Zt<String> interfaceC1162204ZtLJIL3 = C309360Bxj.LJI(this).LJIL();
                if (interfaceC1162204ZtLJIL3 != null) {
                    source = interfaceC1162204ZtLJIL3.getValue();
                }
                interactAudienceService.getClass();
                if (C0BSG.LIZ() && context != null) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    C297320BeJ.LIZIZ(context, source);
                }
                InterfaceC1162204Zt<Integer> openPanelType3 = C309360Bxj.LJI(this).getOpenPanelType();
                if (openPanelType3 != null) {
                    openPanelType3.setValue(Integer.valueOf(OpenPanelType.NONE.getValue()));
                    return;
                }
                return;
            }
            LinkDialog linkDialogLIZIZ = LinkDialog.builder(this.dataCenter, this).LIZIZ(15);
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            linkDialogLIZIZ.show(supportFragmentManager, "LinkDialog");
            return;
        }
        InterfaceC1162204Zt<Integer> openPanelType4 = C309360Bxj.LJI(this).getOpenPanelType();
        if (openPanelType4 == null) {
            return;
        }
        openPanelType4.setValue(Integer.valueOf(OpenPanelType.NONE.getValue()));
    }

    private final void ki() {
        ICircleInfo circleInfo;
        Map<String, C0CLT> mapEmptyMap;
        Integer numValueOf;
        C641020OyP c641020OyPLJJJJJ;
        RtcManager rtcManagerEh;
        String rtcExtInfo;
        ILinkerResumeAudienceContent iLinkerResumeAudienceContent;
        List<IAnchorLinkUserBridge> mLinkUsers;
        List<IAnchorLinkUserBridge> mLinkUsers2;
        IRoom room = getRoom();
        String liveCoreExtInfo = null;
        if (room != null) {
            circleInfo = room.getCircleInfo();
        } else {
            circleInfo = null;
        }
        C295190Bas.LJIIJ("", circleInfo);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            ILinkerResumeAudienceContent iLinkerResumeAudienceContent2 = C0C58.LJIIL().LJJJ;
            if (!(iLinkerResumeAudienceContent2 instanceof ILinkerResumeAudienceContent)) {
                iLinkerResumeAudienceContent2 = null;
            }
            linkUserInfoCenterV2.LJJIIJZLJL(iLinkerResumeAudienceContent2);
        }
        boolean zLJJIJL = ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFirstVideoFrame isLinkAudience = ");
        sb.append(zLJJIJL);
        ALogger.w("ttlive_link_audience", StringBuilderCache.release(sb));
        if (!zLJJIJL) {
            return;
        }
        C316830CNi c316830CNiCreateRevRtcData = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).createRevRtcData();
        if (c316830CNiCreateRevRtcData != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateFirstVideoFrame isEngineOn = ");
            sb2.append(c316830CNiCreateRevRtcData.LIZIZ);
            sb2.append(", size = ");
            ILinkerResumeAudienceContent iLinkerResumeAudienceContent3 = C0C58.LJIIL().LJJJ;
            if (iLinkerResumeAudienceContent3 != null && (mLinkUsers2 = iLinkerResumeAudienceContent3.getMLinkUsers()) != null) {
                numValueOf = Integer.valueOf(mLinkUsers2.size());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            ALogger.w("ttlive_link_audience", StringBuilderCache.release(sb2));
            if (c316830CNiCreateRevRtcData.LIZIZ || ((iLinkerResumeAudienceContent = C0C58.LJIIL().LJJJ) != null && (mLinkUsers = iLinkerResumeAudienceContent.getMLinkUsers()) != null && mLinkUsers.size() > 1)) {
                RtcManager rtcManagerEh2 = Eh();
                if (rtcManagerEh2 != null) {
                    c641020OyPLJJJJJ = rtcManagerEh2.LJJJJJ();
                } else {
                    c641020OyPLJJJJJ = null;
                }
                LJL(c641020OyPLJJJJJ);
                Th();
                RtcManager rtcManagerEh3 = Eh();
                if (rtcManagerEh3 != null) {
                    rtcManagerEh3.LJJI(C0CNN.LIZ(c316830CNiCreateRevRtcData), this.v);
                }
                RtcManager rtcManagerEh4 = Eh();
                if (rtcManagerEh4 != null) {
                    rtcManagerEh4.LJJJJ(true);
                }
                RtcManager rtcManagerEh5 = Eh();
                if (rtcManagerEh5 != null) {
                    rtcManagerEh5.LIZLLL();
                }
                RtcManager rtcManagerEh6 = Eh();
                if (rtcManagerEh6 != null) {
                    ILinkerResumeAudienceContent iLinkerResumeAudienceContent4 = C0C58.LJIIL().LJJJ;
                    if (iLinkerResumeAudienceContent4 != null) {
                        rtcExtInfo = iLinkerResumeAudienceContent4.getRtcExtInfo();
                    } else {
                        rtcExtInfo = null;
                    }
                    rtcManagerEh6.LJIIIIZZ(rtcExtInfo);
                }
                RtcManager rtcManagerEh7 = Eh();
                if (rtcManagerEh7 != null) {
                    ILinkerResumeAudienceContent iLinkerResumeAudienceContent5 = C0C58.LJIIL().LJJJ;
                    if (iLinkerResumeAudienceContent5 != null) {
                        liveCoreExtInfo = iLinkerResumeAudienceContent5.getLiveCoreExtInfo();
                    }
                    rtcManagerEh7.LJJLIIIIJ(liveCoreExtInfo);
                }
                RtcManager rtcManagerEh8 = Eh();
                if (rtcManagerEh8 != null && Intrinsics.areEqual(rtcManagerEh8.LJJJJLI(), Boolean.TRUE) && (rtcManagerEh = Eh()) != null) {
                    rtcManagerEh.LJJLIIIJ("pk switch normal", true);
                }
                if (C0Q6Z.LIZLLL()) {
                    InterfaceC639450Ovs liveStream = this.q.getLiveStream();
                    if (liveStream != null) {
                        liveStream.LJLJL();
                    }
                } else {
                    Eh().f.LJ();
                }
            }
        }
        RtcManager rtcManagerEh9 = Eh();
        if (rtcManagerEh9 == null || (mapEmptyMap = rtcManagerEh9.D) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry<String, C0CLT> entry : mapEmptyMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.equals(key, ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJLL()) && ci(key)) {
                if (value instanceof SurfaceView) {
                    LJIJJ(key, (SurfaceView) value, 0, 0);
                } else if (value instanceof ILayerControl.ILayer) {
                    LJZ(key, (ILayerControl.ILayer) value, 0, 0);
                } else if (value instanceof TextureView) {
                    LJIJI(key, (TextureView) value, 0, 0);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C640880OyB c640880OyB;
        C300230Bj0 c300230Bj0;
        super.onCreate();
        if (Eh().a.getStreamUrlExtraSafely().getAnchorInteractProfile() > 0) {
            c640880OyB = C640880OyB.LJIIJ;
        } else {
            c640880OyB = C640880OyB.LJIIIZ;
        }
        this.u = c640880OyB;
        this.v = new C645060PBt(c640880OyB, this);
        xh().setScene(4);
        kotlin.Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(122));
        InteractAnchorContext interactAnchorContext = (InteractAnchorContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        C183Q.LIZ("interact_anchor_service", interactAnchorContext);
        ((InterfaceC1702506eq) interactAnchorContext.b.LIZ(interactAnchorContext, InteractAnchorContext.c[0])).LIZLLL(this);
        this.x.add(disposable);
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.LJII(this, SceneType.SCENE_INTERACT_AUDIENCE);
        }
        this.dataCenter.observe("cmd_force_close_linkin", this);
        this.dataCenter.observe("cmd_force_close_linkin_before_videotalk", this);
        getLinkUserCenter().K(this.y);
        IRoom room = getRoom();
        ViewGroup viewGroup = this.containerView;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.FrameLayout");
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C309570By4 c309570By4 = new C309570By4(room, true, (FrameLayout) viewGroup, linkUserInfoCenterV2, (FragmentActivity) context, this);
        this.s = c309570By4;
        c309570By4.LJJIFFI(this.dataCenter);
        C309570By4 c309570By42 = this.s;
        if (c309570By42 != null) {
            c309570By42.l = new ACListenerS40S0100000_2(this, 370);
            c309570By42.a = this.f5872t;
            c309570By42.LIZLLL(true);
        }
        C309570By4 c309570By43 = this.s;
        if (c309570By43 != null) {
            c309570By43.LJJII(false);
        }
        if (!C0BST.LIZ) {
            C0C58.LJIIL().getClass();
            if (!C0Q6W.LJJJJLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a23c, 1);
            }
        }
        C0C58.LJIIL().getClass();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.B = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_OFFICIAL_KICK_OUT.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.B;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        this.C = System.currentTimeMillis();
        this.x.add(RxBus.LIZJ().LIZIZ(C304610Bq4.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 133), 64)));
        bi(this.f5872t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate resumeAudienceContent = ");
        sb.append(C0C58.LJIIL().LJJJ);
        ALogger.w("ttlive_link_audience", StringBuilderCache.release(sb));
        TalkRoomLogUtils.LJJIJIIJI(null, null, null, null, false);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c300230Bj0 = (C300230Bj0) dataCenter.get("data_gift_message_board_linkmic_event", (String) new C300230Bj0(0))) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(c300230Bj0.LIZ)) {
            RxBus.LIZJ().LIZ(c300230Bj0);
            this.dataCenter.lambda$put$1("data_gift_message_board_linkmic_event", null);
        }
        if (C0C58.LJIIL().LJJJ != null) {
            ki();
        }
        C0CKN c0ckn = C0CKN.LJFF;
        c0ckn.LJIIIZ();
        c0ckn.LJIIJ(this.dataCenter);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        String str;
        String str2;
        C310440BzT value;
        C645060PBt c645060PBt;
        CheckLinkIdUtils checkLinkIdUtils;
        String circleName;
        TalkRoomLogUtils.LJJIJIL(null, null, "layout_type_close", null);
        DataCenter dataCenter = this.dataCenter;
        long j = this.C;
        int i2 = this.D;
        ICircleInfo circleInfo = getRoom().getCircleInfo();
        String str3 = "off";
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("shoot_way", "null");
        map.put("auction_mode_status", "off");
        Integer numLIZ = C0C07.LJLJJL.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            obj = "off";
        } else {
            obj = "on";
        }
        map.put("reminder_type", obj);
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        if (i2 != 0) {
            i = i2 - 1;
        } else {
            i = 0;
        }
        map.put("connect_pcu", String.valueOf(i));
        if (!C0C07.LLJJJIL.LIZ().booleanValue()) {
            obj2 = "off";
        } else {
            obj2 = "on";
        }
        map.put("admin_switch_type", obj2);
        if (!C0C07.LLJILJIL.LIZ().booleanValue()) {
            obj3 = "off";
        } else {
            obj3 = "on";
        }
        map.put("fans_apply_switch_type", obj3);
        if (C0C07.LLFF.LIZ().booleanValue()) {
            str3 = "on";
        }
        map.put("apply_approve_switch_type", str3);
        if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
            map.put("circle_name", circleName);
        }
        TalkRoomLogUtils.LLI(Integer.valueOf(C309430Bxq.LJ()), map);
        map.put("play_mode", C297540Bef.LIZIZ());
        if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_invite_only", str);
        TalkRoomLogUtils.LJLJLJ(map);
        if (dataCenter == null || (str2 = (String) dataCenter.get("data_room_video_talk_log_over_for_over_path", "")) == null) {
            str2 = "";
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("over_path", str2);
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "");
            }
        } else {
            map.put("over_path", "live_over");
        }
        MiddlewareLiveLogger.inst().sendLog("anchor_audience_connection_over", map, IRoom.class, C274780Aj3.class);
        IMessageManager iMessageManager = this.B;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        super.onDestroy();
        this.x.dispose();
        C309570By4 c309570By4 = this.s;
        if (c309570By4 != null) {
            c309570By4.LJII();
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        InterfaceC641520OzD interfaceC641520OzD = this.v;
        if ((interfaceC641520OzD instanceof C645060PBt) && (c645060PBt = (C645060PBt) interfaceC641520OzD) != null && (checkLinkIdUtils = c645060PBt.LJIIIIZZ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
        ei();
        C312360C6d.LIZIZ();
        RxBus.LIZJ().LIZ(new C304610Bq4(15));
        C0C7H.LJIIJ().LJIILL(0);
        ALogger.w("ttlive_link_audience", "onDestroy");
        C0C58.LJIIL().LJJJ = null;
        C312620C7d.LIZ();
        this.v = null;
        C0CKN.LJFF.LJIIJJI();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.al1();
        }
    }

    public final void gi(C641020OyP c641020OyP) {
        this.w = c641020OyP;
    }

    public final void hi(InterfaceC641520OzD interfaceC641520OzD) {
        this.v = interfaceC641520OzD;
    }

    public final void ji(C640880OyB c640880OyB) {
        this.u = c640880OyB;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void onPermitSuccess(String str) {
        super.onPermitSuccess(str);
    }

    @Override // X.InterfaceC295540BbR
    public void LLLZZIL(InterfaceC311580C3d callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.z = callback;
    }

    public final void Wh(boolean z) {
        this.f5872t = z;
        C309570By4 c309570By4 = this.s;
        if (c309570By4 != null) {
            c309570By4.a = z;
            c309570By4.LIZLLL(true);
        }
        bi(z);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void s3(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.s3(message);
    }

    @Override // X.InterfaceC645080PBv
    public String Ef(String str) {
        IBaseUser iBaseUserO;
        String idString;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 == null || (iBaseUserO = linkUserInfoCenterV2.O(str)) == null || (idString = iBaseUserO.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    public final void bi(boolean z) {
        DataCenter dataCenter;
        if (!z) {
            C297730Bey.h.getClass();
            if (C0BZ6.LIZIZ() != null && (dataCenter = this.dataCenter) != null) {
                dataCenter.lambda$put$1("data_paid_link_profile_show", Boolean.FALSE);
            }
        }
    }

    @Override // X.InterfaceC295540BbR
    public void finishInteract(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        this.dataCenter.lambda$put$1("data_interact_number_dot_show", "");
        uh(zh(), reqFrom);
        ei();
    }

    @Override // X.InterfaceC645080PBv
    public boolean isMicRoomHost(String str) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null && (iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2.z("", str)) != null) {
            return iLinkPlayerInfoBridgeZ.isHost();
        }
        return false;
    }

    @Override // X.InterfaceC645080PBv
    public boolean j8(String str) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2.z("", str);
            if (iLinkPlayerInfoBridgeZ == null) {
                return true;
            }
            return true ^ iLinkPlayerInfoBridgeZ.isBackground();
        }
        return false;
    }

    @Override // X.InterfaceC645080PBv
    public int n2(String str) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2.z("", str);
            if (iLinkPlayerInfoBridgeZ != null) {
                return iLinkPlayerInfoBridgeZ.getLinkType();
            }
            return 1;
        }
        return 0;
    }

    private final boolean ci(String str) {
        List<IAnchorLinkUserBridge> mLinkUsers;
        ILinkerResumeAudienceContent iLinkerResumeAudienceContent = C0C58.LJIIL().LJJJ;
        if (iLinkerResumeAudienceContent != null && (mLinkUsers = iLinkerResumeAudienceContent.getMLinkUsers()) != null) {
            Iterator<IAnchorLinkUserBridge> it = mLinkUsers.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getInteractId(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.InterfaceC295540BbR
    public void LJJIJLIJ(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
        } else {
            super.LJJIJLIJ(user);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void Nf(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.Nf(message);
        IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        iBaseUser.setIdString(message.getFromUserIdStr());
        iBaseUser.setSecUid(message.getSecFromUserId());
        LJJIJLIJ(iBaseUser);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -95319361) {
                if (iHashCode == 1715701863 && key.equals("cmd_force_close_linkin_before_videotalk")) {
                    uh(zh(), "stop_intimate_before_big_party");
                    return;
                }
                return;
            }
            if (!key.equals("cmd_force_close_linkin")) {
                return;
            }
            uh(zh(), "forbidden_notice");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        C645060PBt c645060PBt;
        this.w = c641020OyP;
        String rtmpPushUrl = null;
        if (c641020OyP != null) {
            c641020OyP.LJJJLL = this.v;
            c641020OyP.LJJJLZIJ = "#322542";
            IBaseStreamUrl streamUrl = getRoom().getStreamUrl();
            if (streamUrl != null) {
                rtmpPushUrl = streamUrl.getRtmpPushUrl();
            }
            c641020OyP.LJJJLIIL = rtmpPushUrl;
            c641020OyP.LIZIZ = this.context;
            c641020OyP.LJIIJ(this.u);
            c641020OyP.LJIILJJIL = Config.InteractMode.NORMAL;
            c641020OyP.LJIIJJI = Config.Character.ANCHOR;
            c641020OyP.LJJJJZI = 1;
            c641020OyP.LJIIL = Config.ViewType.TEXTURE_VIEW;
            c641020OyP.LJJ = 1000;
            c641020OyP.LJIIJ = Config.Type.VIDEO;
            c641020OyP.LJJ = 1000;
            c641020OyP.LJJIIZ = true;
            c641020OyP.LJJIIJZLJL = 1000;
        }
        if (C0Q6W.LLFZ().enable && c641020OyP != null) {
            c641020OyP.LJJLIIIJLJLI = true;
            c641020OyP.LJJLIIIJLLLLLLLZ = C0Q6W.LLFZ().stackTraceDepth;
        }
        InterfaceC641520OzD interfaceC641520OzD = this.v;
        if ((interfaceC641520OzD instanceof C645060PBt) && (c645060PBt = (C645060PBt) interfaceC641520OzD) != null) {
            c645060PBt.LJI = c641020OyP;
            c645060PBt.LJIIIIZZ.LIZLLL("rtc_init");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) throws JSONException {
        String rtcExtInfo;
        IImageModel avatarThumb;
        String idString;
        if (iMessage == null) {
            return;
        }
        String str = "";
        if (iMessage instanceof ILinkMicChannelKickOutMessageBridge) {
            ToastUtil.centerToast(((InterfaceC2472109fg) iMessage).getToastMsg());
            ILinkMicChannelKickOutMessageBridge iLinkMicChannelKickOutMessageBridge = (ILinkMicChannelKickOutMessageBridge) iMessage;
            kickOut(iLinkMicChannelKickOutMessageBridge.getUserId(), "", "msequence_msg");
            C309570By4 c309570By4 = this.s;
            if (c309570By4 != null) {
                ((ArrayList) c309570By4.L).add(iLinkMicChannelKickOutMessageBridge.getUserId());
                return;
            }
            return;
        }
        if (!(iMessage instanceof ILinkerMessageBridge)) {
            return;
        }
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
        String liveCoreExtInfo = null;
        if (iLinkerMessageBridge.getMType() == 23) {
            C309570By4 c309570By42 = this.s;
            if (c309570By42 == null || iLinkerMessageBridge.getApplyStrongReminderContent() == null || iLinkerMessageBridge.getApplyStrongReminderContent().getUser() == null) {
                return;
            }
            int source = iLinkerMessageBridge.getApplyStrongReminderContent().getSource();
            IBaseUser user = iLinkerMessageBridge.getApplyStrongReminderContent().getUser();
            if (source == 0) {
                return;
            }
            Iterator it = ((ArrayList) c309570By42.g).iterator();
            while (it.hasNext()) {
                C294510BZm c294510BZm = (C294510BZm) it.next();
                if (c294510BZm.getUser() != null && Objects.equals(c294510BZm.getUser().getIdString(), user.getIdString())) {
                    if (source != 2) {
                        return;
                    }
                    it.remove();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c309570By42.c, c294510BZm);
                    c309570By42.LIZIZ();
                    return;
                }
            }
            if (source == 2 || ((ArrayList) c309570By42.f).size() >= 2 || !C295830Bbu.LIZ()) {
                return;
            }
            final IBaseUser user2 = iLinkerMessageBridge.getApplyStrongReminderContent().getUser();
            final C294510BZm c294510BZm2 = new C294510BZm(c309570By42.c.getContext());
            if (((ArrayList) c309570By42.g).size() > 0 && ((ArrayList) c309570By42.g).size() == 2 - ((ArrayList) c309570By42.f).size()) {
                View view = (View) ((ArrayList) c309570By42.g).remove(0);
                ViewParent parent = view.getParent();
                FrameLayout frameLayout = c309570By42.c;
                if (parent == frameLayout) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
                }
            }
            c294510BZm2.setAcceptClickListener(new ACListenerS19S0200000_6(c309570By42, c294510BZm2, 21));
            c294510BZm2.b = user2;
            ((LottieAnimationView) c294510BZm2.LIZ(R.id.a2i)).setAnimation("connect_loading.json");
            ImageView imageView = (ImageView) c294510BZm2.LIZ(R.id.avatar);
            if (user2 != null) {
                avatarThumb = user2.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImageUtil.LJIIL(imageView, avatarThumb);
            TextView textView = (TextView) c294510BZm2.LIZ(R.id.r_5_res_0x7f0a7879);
            if (user2 != null) {
                liveCoreExtInfo = user2.getNickName();
            }
            textView.setText(liveCoreExtInfo);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c294510BZm2.LIZ(R.id.qm), new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.ui.InteractAudienceAlertWindow$bindUserInfo$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, InteractAudienceAlertWindow$bindUserInfo$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(InteractAudienceAlertWindow$bindUserInfo$1 interactAudienceAlertWindow$bindUserInfo$1, View view2) {
                    String idString2;
                    boolean zIsSubscriber;
                    String simpleName;
                    interactAudienceAlertWindow$bindUserInfo$1.getClass();
                    if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0 && !PkLinkABUtils.INSTANCE.canOpenAudienceLinkInPk()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119ae5);
                    } else {
                        c294510BZm2.getCompositeDisposable().add(Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(user2, 145), 86)));
                        c294510BZm2.setLoading(true);
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        IBaseUser iBaseUser = user2;
                        if (iBaseUser == null || (idString2 = iBaseUser.getIdString()) == null) {
                            idString2 = "";
                        }
                        IBaseUser iBaseUser2 = user2;
                        if (iBaseUser2 != null) {
                            zIsSubscriber = iBaseUser2.isSubscriber();
                        } else {
                            zIsSubscriber = false;
                        }
                        TalkRoomLogUtils.LJJLL(talkRoomLogUtils, idString2, "anchor", null, "seat", false, null, null, null, null, zIsSubscriber, null, null, 3568);
                        c294510BZm2.LIZ(R.id.qm).setVisibility(4);
                        c294510BZm2.LIZ(R.id.loading).setVisibility(0);
                        ((ImageView) c294510BZm2.LIZ(R.id.close)).setVisibility(4);
                        C294510BZm c294510BZm3 = c294510BZm2;
                        View.OnClickListener onClickListener = c294510BZm3.g;
                        if (onClickListener != null) {
                            onClickListener.onClick(c294510BZm3);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(interactAudienceAlertWindow$bindUserInfo$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.ui.InteractAudienceAlertWindow$bindUserInfo$1", "com_bytedance_android_live_liveinteract_interact_audience_ui_InteractAudienceAlertWindow$bindUserInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (user2 != null && (idString = user2.getIdString()) != null) {
                str = idString;
            }
            C295190Bas.LJIIJJI(str, true, null, "seat", true, null, null, null, 8160);
            c294510BZm2.setCloseListener(new ACListenerS7S0300000_6(c309570By42, c294510BZm2, user2, 12));
            c309570By42.c.addView(c294510BZm2);
            ((ArrayList) c309570By42.g).add(c294510BZm2);
            c309570By42.LIZLLL(false);
            c309570By42.LIZIZ();
            return;
        }
        if (iLinkerMessageBridge.getMType() != 46) {
            return;
        }
        C0C58.LJIIL().LJJJ = iLinkerMessageBridge.getLinkerResumeAudienceContent();
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        ILinkerResumeAudienceContent linkerResumeAudienceContent = iLinkerMessageBridge.getLinkerResumeAudienceContent();
        if (linkerResumeAudienceContent != null) {
            rtcExtInfo = linkerResumeAudienceContent.getRtcExtInfo();
        } else {
            rtcExtInfo = null;
        }
        c0c58LJIIL.LJIIJ = rtcExtInfo;
        C0C58 c0c58LJIIL2 = C0C58.LJIIL();
        ILinkerResumeAudienceContent linkerResumeAudienceContent2 = iLinkerMessageBridge.getLinkerResumeAudienceContent();
        if (linkerResumeAudienceContent2 != null) {
            liveCoreExtInfo = linkerResumeAudienceContent2.getLiveCoreExtInfo();
        }
        c0c58LJIIL2.LJIIL = liveCoreExtInfo;
        ki();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJII(long j, Exception exc) {
        super.LJII(j, exc);
        ToastUtil.systemToast(getContext(), R.string.__res_0x7f11a232);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJJI(long j, Exception exc) {
        super.LJJI(j, exc);
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void LJIILIIL(String str, Throwable th) {
        super.LJIILIIL(str, th);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJJIL(String str, long j) {
        C309570By4 c309570By4;
        super.LJJIL(str, j);
        if (str != null && (c309570By4 = this.s) != null) {
            c309570By4.LJIIIIZZ("", str);
        }
        li();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void LLJJLIIIJLLLLLLLZ(String str, Throwable th) {
        super.LLJJLIIIJLLLLLLLZ(str, th);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0C7c] */
    public InteractAudienceAnchorWidget(InterfaceC316240CLb videoClientFactory, C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(videoClientFactory, "videoClientFactory");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.q = videoClientFactory;
        this.u = C640880OyB.LJIIIZ;
        this.x = new CompositeDisposable();
        this.y = new C310000Byl() { // from class: X.0C7c
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList(list);
                this.a.dataCenter.lambda$put$1("data_online_changed_list", arrayList);
                C312620C7d.LJ(arrayList.size());
                RtcManager rtcManagerEh = this.a.Eh();
                if (rtcManagerEh != null) {
                    rtcManagerEh.LIZLLL();
                }
                InteractAudienceAnchorWidget interactAudienceAnchorWidget = this.a;
                interactAudienceAnchorWidget.D = Math.max(interactAudienceAnchorWidget.D, ((CopyOnWriteArrayList) list).size());
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJJI(String userId, String str, boolean z) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                this.a.Eh().LIZLLL();
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LLILIL(long j, Exception exc) {
        C645060PBt c645060PBt;
        CheckLinkIdUtils checkLinkIdUtils;
        InterfaceC641520OzD interfaceC641520OzD = this.v;
        if ((interfaceC641520OzD instanceof C645060PBt) && (c645060PBt = (C645060PBt) interfaceC641520OzD) != null && (checkLinkIdUtils = c645060PBt.LJIIIIZZ) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
        if (this.A) {
            this.A = false;
            InterfaceC311580C3d interfaceC311580C3d = this.z;
            if (interfaceC311580C3d != null) {
                interfaceC311580C3d.onFailed(2);
                return;
            }
            return;
        }
        super.LLILIL(j, exc);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0C9I
    public void D7(String str, IBaseUser user, ILinkMultiInviteResponse result) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(result, "result");
        super.D7(str, user, result);
        ToastUtil.centerToast(R.string.__res_0x7f119cf7);
    }

    @Override // X.InterfaceC295540BbR
    public void kickOut(String str, String str2, String reqFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (reqFrom.length() == 0) {
            reqFrom = "anchor_stop_normal";
        }
        C0C85 c0c85Bh = Bh();
        if (str == null) {
            str = "";
        }
        c0c85Bh.LJFF(str, str2, reqFrom);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) {
        super.LJIJI(str, textureView, i, i2);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            linkUserInfoCenterV2.LJIIJ(str);
        }
        C309570By4 c309570By4 = this.s;
        if (c309570By4 != null) {
            c309570By4.LJJ(textureView, str, i, i2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        super.LJIJJ(str, surfaceView, i, i2);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 != null) {
            linkUserInfoCenterV2.LJIIJ(str);
        }
        C309570By4 c309570By4 = this.s;
        if (c309570By4 != null) {
            c309570By4.LJJ(surfaceView, str, i, i2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        String strLJIIJ;
        int iLIZLLL;
        C645060PBt c645060PBt;
        int i3;
        super.LJZ(str, iLayer, i, i2);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.r;
        if (linkUserInfoCenterV2 == null) {
            strLJIIJ = "";
        } else {
            strLJIIJ = linkUserInfoCenterV2.LJIIJ(str);
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV22 = this.r;
        if (linkUserInfoCenterV22 != null) {
            iLIZLLL = linkUserInfoCenterV22.LIZLLL(strLJIIJ);
        } else {
            iLIZLLL = -1;
        }
        InterfaceC641520OzD interfaceC641520OzD = this.v;
        C1989507k2 c1989507k2 = null;
        if (interfaceC641520OzD instanceof C645060PBt) {
            c645060PBt = (C645060PBt) interfaceC641520OzD;
        } else {
            c645060PBt = null;
        }
        if (c645060PBt != null && (i3 = iLIZLLL - 1) >= 0) {
            int i4 = i3 + 1;
            double d = 1.0d - c645060PBt.LIZLLL;
            double d2 = c645060PBt.LIZIZ;
            double d3 = d - (i4 * d2);
            if (i4 > 1) {
                d3 -= (i4 - 1) * c645060PBt.LJ;
            }
            double d4 = c645060PBt.LIZJ;
            c1989507k2 = new C1989507k2(d4, d4 + c645060PBt.LIZ, d3, d3 + d2);
        }
        if (iLayer != null && c1989507k2 != null) {
            C309580By5 c309580By5 = new C309580By5(c1989507k2, iLayer);
            C309570By4 c309570By4 = this.s;
            if (c309570By4 != null && !c309570By4.D && c309570By4.A && !TextUtils.equals(str, C0C58.LJIIL().LJ)) {
                ((HashMap) c309570By4.f1427O).put(str, c309580By5);
                InteractAudienceGuestWindow interactAudienceGuestWindowLJIIIZ = c309570By4.LJIIIZ("", str);
                if (interactAudienceGuestWindowLJIIIZ != null) {
                    c309570By4.LJIL(str);
                    c309570By4.LJJI(interactAudienceGuestWindowLJIIIZ);
                }
                InteractAudienceGuestWindow interactAudienceGuestWindowLJI = c309570By4.LJI(str);
                if (interactAudienceGuestWindowLJI != null) {
                    if (!c309570By4.B && TextUtils.equals(str, C0C58.LJIIL().LJFF)) {
                        c309570By4.n = interactAudienceGuestWindowLJI;
                    }
                    IBaseUser iBaseUserO = c309570By4.o.O(str);
                    Iterator it = ((ArrayList) c309570By4.g).iterator();
                    while (it.hasNext()) {
                        C294510BZm c294510BZm = (C294510BZm) it.next();
                        if (iBaseUserO != null && c294510BZm.getUser() != null && c294510BZm.getUser().getIdString().equals(iBaseUserO.getIdString())) {
                            it.remove();
                            c294510BZm.LIZIZ();
                        }
                    }
                    c309570By4.LJIJJLI(str, interactAudienceGuestWindowLJI);
                    c309570By4.LIZ(interactAudienceGuestWindowLJI);
                    if (c309570By4.B && C295830Bbu.LIZ()) {
                        interactAudienceGuestWindowLJI.LIZJ();
                    }
                    c309570By4.LJIIJ(c309570By4.o.getOnlineUserList());
                    c309570By4.LIZLLL(true);
                }
            }
        }
    }

    @Override // X.InterfaceC295540BbR
    public void invite(long j, String uid, String secUid, int i, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        AdminLinkManager.LIZLLL(Bh(), j, uid, secUid, i, -1, j2, 320);
    }
}
