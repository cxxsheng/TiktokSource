package com.bytedance.android.live.broadcast.preview;

import X.C0B9B;
import X.C1420850my8;
import X.C1443250nYG;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C289870BHq;
import X.C303170Bnk;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewWidgetContext extends PreviewDataContext {
    public static final C303170Bnk H;
    public static final /* synthetic */ KProperty<Object>[] I;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE e = C1606420rnR.LIZ(this, LiveMode.VIDEO, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5611m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5612t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    public final InterfaceC1162204Zt<Integer> cl1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, I[11]);
    }

    public final InterfaceC1162204Zt<PreviewStatusInfo> dl1() {
        return (InterfaceC1162204Zt) this.f5611m.LIZ(this, I[9]);
    }

    public final InterfaceC1162704Zy<Sticker> el1() {
        return (InterfaceC1162704Zy) this.l.LIZ(this, I[8]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, I[22]);
    }

    public final InterfaceC1162204Zt<LiveMode> gl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, I[0]);
    }

    public final InterfaceC1616790s4A<C0B9B> hl1() {
        return (InterfaceC1616790s4A) this.z.LIZ(this, I[23]);
    }

    public final InterfaceC1162704Zy<OpenPlatformMgInfoModel> il1() {
        return (InterfaceC1162704Zy) this.G.LIZ(this, I[30]);
    }

    public final InterfaceC1162704Zy<PreCreateInfoResponse> jl1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, I[6]);
    }

    public final InterfaceC1162704Zy<RoomCreateInfo> kl1() {
        return (InterfaceC1162704Zy) this.i.LIZ(this, I[5]);
    }

    public final InterfaceC1162204Zt<Boolean> ll1() {
        return (InterfaceC1162204Zt) this.E.LIZ(this, I[28]);
    }

    public final InterfaceC1162704Zy<Boolean> ml1() {
        return (InterfaceC1162704Zy) this.r.LIZ(this, I[14]);
    }

    public final InterfaceC1616790s4A<C1443250nYG> nl1() {
        return (InterfaceC1616790s4A) this.u.LIZ(this, I[18]);
    }

    public final InterfaceC1162204Zt<PermissionResult> ol1() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, I[10]);
    }

    public final InterfaceC1162204Zt<Boolean> pl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, I[3]);
    }

    public final InterfaceC1162204Zt<Boolean> ql1() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, I[20]);
    }

    public final InterfaceC1162204Zt<Boolean> rl1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, I[21]);
    }

    public final InterfaceC1162204Zt<Boolean> sl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, I[2]);
    }

    public final InterfaceC1162204Zt<Boolean> tl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, I[1]);
    }

    public PreviewWidgetContext() {
        Boolean bool = Boolean.FALSE;
        this.f = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.i = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(17));
        this.f5611m = C1606420rnR.LIZ(this, new PreviewStatusInfo(), AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, new PermissionResult(), AFLambdaS390S0000000_32.get$arr$(332));
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
        this.o = C1606420rnR.LIZ(this, objLIZIZ, AFLambdaS390S0000000_32.get$arr$(332));
        DouPlusEntry douPlusEntryDefaultOne = DouPlusEntry.defaultOne();
        Intrinsics.checkNotNullExpressionValue(douPlusEntryDefaultOne, "defaultOne(...)");
        this.p = C1606420rnR.LIZ(this, douPlusEntryDefaultOne, AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.r = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.s = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f5612t = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.u = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.z = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.A = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.B = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.D = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        this.F = C1606420rnR.LIZ(this, new C1420850my8(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.G = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewWidgetContext.class, "liveMode", "getLiveMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewWidgetContext.class, "isQuickStartMode", "isQuickStartMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreviewWidgetContext.class, "isNewStartLiveFragment", "isNewStartLiveFragment()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PreviewWidgetContext.class, "isAllInOneStartLive", "isAllInOneStartLive()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PreviewWidgetContext.class, "startLiveStatusListener", "getStartLiveStatusListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PreviewWidgetContext.class, "roomCreateInfo", "getRoomCreateInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PreviewWidgetContext.class, "preRoomCreateInfo", "getPreRoomCreateInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PreviewWidgetContext.class, "isFragmentStarted", "isFragmentStarted()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PreviewWidgetContext.class, "currentSticker", "getCurrentSticker()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PreviewWidgetContext.class, "commerceMiniAppStatus", "getCommerceMiniAppStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PreviewWidgetContext.class, "userPermission", "getUserPermission()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(PreviewWidgetContext.class, "cameraType", "getCameraType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(PreviewWidgetContext.class, "douPlus", "getDouPlus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(PreviewWidgetContext.class, "liveParamsListener", "getLiveParamsListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(PreviewWidgetContext.class, "startLiveFragmentShowOrHide", "getStartLiveFragmentShowOrHide()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(PreviewWidgetContext.class, "previewReverseCameraWidgetEnable", "getPreviewReverseCameraWidgetEnable()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(PreviewWidgetContext.class, "challengeCreationId", "getChallengeCreationId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(PreviewWidgetContext.class, "previewNotifyEffect", "getPreviewNotifyEffect()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(PreviewWidgetContext.class, "startLiveToolAreaPopupEvent", "getStartLiveToolAreaPopupEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(PreviewWidgetContext.class, "gameDetailCameraOperation", "getGameDetailCameraOperation()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(PreviewWidgetContext.class, "isBroadcastActivityStart", "isBroadcastActivityStart()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(PreviewWidgetContext.class, "isMediaRoomLikeEnable", "isMediaRoomLikeEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(PreviewWidgetContext.class, "hasToolbarInit", "getHasToolbarInit()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(PreviewWidgetContext.class, "openPaidLivePanelEvent", "getOpenPaidLivePanelEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(PreviewWidgetContext.class, "previewContainerViewState", "getPreviewContainerViewState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(PreviewWidgetContext.class, "mainAreaTopBoundaryMargin", "getMainAreaTopBoundaryMargin()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(PreviewWidgetContext.class, "previewStickerPanelOpenEvent", "getPreviewStickerPanelOpenEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(PreviewWidgetContext.class, "previewStickerPanelOpenEventValid", "getPreviewStickerPanelOpenEventValid()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(PreviewWidgetContext.class, "roomMemberCountLimitEnable", "getRoomMemberCountLimitEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(PreviewWidgetContext.class, "roomMemberCountConfig", "getRoomMemberCountConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(PreviewWidgetContext.class, "openPlatformMg", "getOpenPlatformMg()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl31);
        I = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31};
        H = new C303170Bnk();
    }

    public final Disposable al1(Function1<? super PreCreateInfoResponse, Unit> notify) {
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(jl1().getValue());
        Disposable disposableSubscribe = jl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(notify, (Function1<? super String, Unit>) 56), 110));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final Disposable bl1(Function1<? super RoomCreateInfo, Unit> notify) {
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(kl1().getValue());
        Disposable disposableSubscribe = kl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(notify, (Function1<? super RoomCreateInfo, Unit>) 28), 110));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
