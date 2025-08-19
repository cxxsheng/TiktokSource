package com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel;

import X.C04YG;
import X.C059H;
import X.C059N;
import X.C06VI;
import X.C1127204Mh;
import X.C1560805x5;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1674706aM;
import X.C1683606bn;
import X.C1875507Gc;
import X.C2359291HGy;
import X.C289860BHp;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1616790s4A;
import X.InterfaceC1683706bo;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.multicamera.CameraInfo;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceControlDialog;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceControlDialogLandscape;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class LiveVrContext extends C1627510sLS implements C06VI {
    public static final /* synthetic */ KProperty<Object>[] A;
    public static final C1560805x5 z;
    public final DataCenter b;
    public final CompositeDisposable c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1162204Zt<? extends Boolean> f6342m;
    public final C951570alE n;
    public final InterfaceC1162204Zt<? extends Boolean> o;
    public final InterfaceC1162204Zt<Boolean> p;
    public final C951570alE q;
    public final InterfaceC1616790s4A<MotionEvent> r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1616790s4A<Unit> f6343t;
    public VrAudienceControlDialog u;
    public VrAudienceControlDialogLandscape v;
    public boolean w;
    public final AObjectS143S0100000_3 x;
    public final C1683606bn y;

    @Override // X.C06VI
    public final InterfaceC1162204Zt<Boolean> IP0() {
        return this.p;
    }

    @Override // X.C06VI
    public final InterfaceC1616790s4A<Unit> Ln() {
        return this.f6343t;
    }

    @Override // X.C06VI
    public final InterfaceC1616790s4A<MotionEvent> Yq() {
        return this.r;
    }

    @Override // X.C06VI
    public final InterfaceC1162204Zt<? extends Boolean> aw0() {
        return this.o;
    }

    @Override // X.C06VI
    public final InterfaceC1162204Zt<? extends Boolean> kh0() {
        return this.f6342m;
    }

    @Override // X.C06VI
    public final boolean JG() {
        return this.f6342m.getValue().booleanValue();
    }

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, A[0]);
    }

    @Override // X.C06VI
    public final void EW() {
        this.k = 1;
        ((C289860BHp) this.g.getValue()).LIZIZ(Integer.valueOf(this.k));
    }

    @Override // X.C06VI
    public final void GV0() {
        ILivePlayerClient currentClient;
        IRoomEventHub eventHub;
        MutableLiveData<List<Float>> vrViewAngleChange;
        AObjectS143S0100000_3 aObjectS143S0100000_3 = this.x;
        if (aObjectS143S0100000_3 != null && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (eventHub = currentClient.getEventHub()) != null && (vrViewAngleChange = eventHub.getVrViewAngleChange()) != null) {
            vrViewAngleChange.removeObserver(aObjectS143S0100000_3);
        }
    }

    @Override // X.C06VI
    public final void Z50() {
        this.j = 1;
        ((C289860BHp) this.f.getValue()).LIZIZ(Integer.valueOf(this.j));
    }

    @Override // X.C06VI
    public final void dismissLandscapeControlDialog() {
        VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape = this.v;
        if (vrAudienceControlDialogLandscape != null && vrAudienceControlDialogLandscape.isShowing()) {
            VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape2 = this.v;
            if (vrAudienceControlDialogLandscape2 != null) {
                vrAudienceControlDialogLandscape2.dismiss();
            }
            this.v = null;
        }
    }

    @Override // X.C06VI
    public final void exitVrMode() {
        if (Zk1().getValue().booleanValue()) {
            Zk1().setValue(Boolean.FALSE);
        }
    }

    @Override // X.C06VI
    public final void jA() {
        if (!VrUtils.LJJI() || !this.o.getValue().booleanValue()) {
            return;
        }
        openVrSensor(false);
        ToastUtil.centerToast("视角已固定，点击VR-旋转视角再次开启");
    }

    @Override // X.C06VI
    public final void zY() {
        ((InterfaceC1616790s4A) this.s.LIZ(this, A[4])).LIZ(Unit.INSTANCE);
    }

    @Override // X.C06VI
    public final void zw() {
        if (!Zk1().getValue().booleanValue()) {
            Zk1().setValue(Boolean.TRUE);
        }
    }

    public final void al1() {
        InterfaceC1162704Zy<C059N> interfaceC1162704ZyG5;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.b, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162704ZyG5 = interfaceC1583400rCJLIZ.g5()) != null) {
            C059N value = interfaceC1162704ZyG5.getValue();
            if (value != null) {
                value.w4(this.y);
            }
            RxUtilKt.LIZIZ(interfaceC1162704ZyG5.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 443), 237)), this.c);
        }
    }

    @Override // X.C06VI
    public final void cC0() {
        String str;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            ILivePlayerVRController.DefaultImpls.recenter$default(currentClient, false, 1, null);
        }
        if (VrUtils.LJIILLIIL(this.b, false) && !JG()) {
            RxBus.LIZJ().LIZ(new C1127204Mh(C1875507Gc.LIZ, 0, 5, 0));
        }
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            str = "已恢复最佳视角";
        } else {
            str = "视角已复位";
        }
        ToastUtil.centerToast(str);
    }

    @Override // X.C06VI
    public final boolean oI() {
        if (this.j < 0) {
            Object objLIZ = ((C289860BHp) this.f.getValue()).LIZ();
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
            this.j = ((Number) objLIZ).intValue();
        }
        if (this.j < 1) {
            return true;
        }
        return false;
    }

    @Override // X.C06VI
    public final boolean u01() {
        if (this.k < 0) {
            Object objLIZ = ((C289860BHp) this.g.getValue()).LIZ();
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
            this.k = ((Number) objLIZ).intValue();
        }
        if (this.k < 1) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveVrContext.class, "_isVrMode", "get_isVrMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveVrContext.class, "_isVrSensorOpen", "get_isVrSensorOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveVrContext.class, "_shouldShowBreathForReset", "get_shouldShowBreathForReset()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LiveVrContext.class, "_directionIndicatorTouchEvent", "get_directionIndicatorTouchEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LiveVrContext.class, "_showRecenterGuide", "get_showRecenterGuide()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        z = new C1560805x5();
    }

    @Override // X.C06VI
    public final void ok(boolean z2) {
        this.w = z2;
    }

    @Override // X.C06VI
    public final void fi1(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.onTouchEvent(event);
        }
    }

    @Override // X.C06VI
    public final void Uk(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((InterfaceC1616790s4A) this.q.LIZ(this, A[3])).LIZ(event);
    }

    @Override // X.C06VI
    public final void openVrSensor(boolean z2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMn1;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.gyroEnable(z2);
        }
        ((InterfaceC1162304Zu) this.n.LIZ(this, A[1])).setValue(Boolean.valueOf(z2));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtMn1 = roomContextLIZLLL.mn1()) != null) {
            interfaceC1162204ZtMn1.setValue(Boolean.valueOf(z2));
        }
    }

    public final void bl1(Context context) {
        VrAudienceControlDialog vrAudienceControlDialog = this.u;
        if (vrAudienceControlDialog == null) {
            vrAudienceControlDialog = new VrAudienceControlDialog(context);
        }
        vrAudienceControlDialog.setDataCenter(this.b);
        vrAudienceControlDialog.setVrContext(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(vrAudienceControlDialog);
        if (this.p.getValue().booleanValue() && SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            if (this.i < 0) {
                Object objLIZ = ((C289860BHp) this.e.getValue()).LIZ();
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
                this.i = ((Number) objLIZ).intValue();
            }
            if (this.i < 1) {
                this.i = 1;
                ((C289860BHp) this.e.getValue()).LIZIZ(Integer.valueOf(this.i));
                vrAudienceControlDialog.showRecenterGuideAnim();
            }
        }
        this.u = vrAudienceControlDialog;
        VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape = this.v;
        if (vrAudienceControlDialogLandscape != null) {
            vrAudienceControlDialogLandscape.dismiss();
        }
        this.v = null;
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.06bn] */
    public LiveVrContext(DataCenter dataCenter) {
        this.b = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(171));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(170));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(169));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(168));
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        Boolean bool = Boolean.FALSE;
        this.l = C1606420rnR.LIZ(this, bool, AFLambdaS355S0000000_3.get$arr$(234));
        this.f6342m = Zk1();
        C951570alE c951570alELIZ = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS355S0000000_3.get$arr$(235));
        this.n = c951570alELIZ;
        KProperty<?>[] kPropertyArr = A;
        this.o = (InterfaceC1162204Zt) c951570alELIZ.LIZ(this, kPropertyArr[1]);
        this.p = (InterfaceC1162204Zt) C1606420rnR.LIZ(this, bool, AFLambdaS355S0000000_3.get$arr$(236)).LIZ(this, kPropertyArr[2]);
        C951570alE c951570alELIZ2 = C1606450rnU.LIZ(this, AFLambdaS355S0000000_3.get$arr$(233));
        this.q = c951570alELIZ2;
        this.r = (InterfaceC1616790s4A) c951570alELIZ2.LIZ(this, kPropertyArr[3]);
        C951570alE c951570alELIZ3 = C1606450rnU.LIZ(this, AFLambdaS355S0000000_3.get$arr$(237));
        this.s = c951570alELIZ3;
        this.f6343t = (InterfaceC1616790s4A) c951570alELIZ3.LIZ(this, kPropertyArr[4]);
        this.y = new InterfaceC1683706bo() { // from class: X.06bn
            @Override // X.InterfaceC1683706bo
            public final boolean LIZ(boolean z2, CameraInfo currCameraInfo, CameraInfo newCameraInfo, Context context) {
                String idString;
                IRoom iRoomLJ;
                IRoom iRoomLJ2;
                IBaseUser owner;
                Intrinsics.checkNotNullParameter(currCameraInfo, "currCameraInfo");
                Intrinsics.checkNotNullParameter(newCameraInfo, "newCameraInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                if (!z2) {
                    return false;
                }
                this.LIZ.Na1(context);
                LiveVrContext liveVrContext = this.LIZ;
                liveVrContext.getClass();
                System.currentTimeMillis();
                String strValueOf = String.valueOf(VrUtils.LJIIIZ(liveVrContext.b));
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Pair[] pairArr = new Pair[7];
                DataCenter dataCenter2 = liveVrContext.b;
                String idStr = null;
                if (dataCenter2 != null && (iRoomLJ2 = C1883907Ji.LJ(dataCenter2)) != null && (owner = iRoomLJ2.getOwner()) != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                pairArr[0] = TuplesKt.to("anchor_id", idString);
                DataCenter dataCenter3 = liveVrContext.b;
                if (dataCenter3 != null && (iRoomLJ = C1883907Ji.LJ(dataCenter3)) != null) {
                    idStr = iRoomLJ.getIdStr();
                }
                pairArr[1] = TuplesKt.to("room_id", idStr);
                pairArr[2] = TuplesKt.to("is_vr_machine", ProfileManager.VERSION);
                pairArr[3] = TuplesKt.to("is_switch_model", ProfileManager.VERSION);
                pairArr[4] = TuplesKt.to("is_original_vr", "0");
                pairArr[5] = TuplesKt.to("bubble_show", "0");
                pairArr[6] = TuplesKt.to("screen_direction", strValueOf);
                middlewareLiveLoggerInst.sendLog("livesdk_live_vr_label_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
                return true;
            }
        };
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS571S0100000_3(this, 11)), compositeDisposable);
        AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 83);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.getEventHub().getVrViewAngleChange().observeForever(aObjectS143S0100000_3);
        }
        this.x = aObjectS143S0100000_3;
    }

    @Override // X.C06VI
    public final void Na1(Context context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (context == null) {
            return;
        }
        if (VrUtils.LJJI()) {
            DataCenter dataCenter = this.b;
            if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                bl1(context);
            } else {
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape = new VrAudienceControlDialogLandscape(context);
                    vrAudienceControlDialogLandscape.setVrContext(this);
                    vrAudienceControlDialogLandscape.setDataCenter(this.b);
                    this.v = vrAudienceControlDialogLandscape;
                    vrAudienceControlDialogLandscape.show(supportFragmentManager, "VrAudienceControlDialogLandscape");
                    if (this.p.getValue().booleanValue() && SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                        if (this.i < 0) {
                            Object objLIZ = ((C289860BHp) this.e.getValue()).LIZ();
                            Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
                            this.i = ((Number) objLIZ).intValue();
                        }
                        if (this.i < 1) {
                            this.i = 1;
                            ((C289860BHp) this.e.getValue()).LIZIZ(Integer.valueOf(this.i));
                            VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape2 = this.v;
                            if (vrAudienceControlDialogLandscape2 != null) {
                                vrAudienceControlDialogLandscape2.showRecenterGuideAnim();
                            }
                        }
                    }
                }
                VrAudienceControlDialog vrAudienceControlDialog = this.u;
                if (vrAudienceControlDialog != null) {
                    vrAudienceControlDialog.dismiss();
                }
                this.u = null;
            }
        } else {
            bl1(context);
        }
        HashMap map = new HashMap();
        C059H.LIZ(null, map, true);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_toolbar_show", map, new Object[0]);
    }
}
