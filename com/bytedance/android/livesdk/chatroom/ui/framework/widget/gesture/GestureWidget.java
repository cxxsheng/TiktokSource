package com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture;

import X.C04WL;
import X.C060E;
import X.C06HF;
import X.C06TK;
import X.C06VI;
import X.C06YA;
import X.C06YG;
import X.C06ZT;
import X.C1141604Rv;
import X.C1141804Rx;
import X.C1520605qb;
import X.C1528905rw;
import X.C1533805sj;
import X.C1536305t8;
import X.C1536705tC;
import X.C1540505to;
import X.C1541905u2;
import X.C1542105u4;
import X.C1542205u5;
import X.C1542305u6;
import X.C1553705vw;
import X.C1556005wJ;
import X.C1560805x5;
import X.C1565105xm;
import X.C1567305y8;
import X.C1572805z1;
import X.C1575705zU;
import X.C1576005zX;
import X.C1576505zc;
import X.C15982067l;
import X.C1619506Fq;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1641106Ny;
import X.C1666506Xs;
import X.C1709406fx;
import X.C1709906g2;
import X.C1713006gX;
import X.C1756906nc;
import X.C307070Bu2;
import X.C951570alE;
import X.DialogInterfaceOnKeyListenerC1564805xj;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1439630nSQ;
import X.InterfaceC1532105sS;
import X.InterfaceC1540405tn;
import X.InterfaceC1551305vY;
import X.InterfaceC1551705vc;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1560405x1;
import X.InterfaceC1572905z2;
import X.InterfaceC1576105zY;
import X.InterfaceC1708806fr;
import X.InterfaceC1754706nG;
import X.InterfaceC918970Zue;
import X.ViewOnTouchListenerC1540605tp;
import Y.AActionS406S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public abstract class GestureWidget extends MiddlewareRoomWidget implements InterfaceC1560405x1, Observer<KVData> {
    public static final /* synthetic */ int x = 0;
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public InterfaceC1554905w8 c;
    public GestureDetectLayout d;
    public boolean e;
    public ViewOnTouchListenerC1540605tp f;
    public GestureDetector g;
    public C1540505to h;
    public C1542205u5 i;
    public C06TK j;
    public C1533805sj k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1541905u2 f6356m;
    public C15982067l n;
    public View.OnTouchListener p;
    public ATListenerS614S0100000_3 q;
    public Disposable r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6357t;
    public Disposable v;
    public Disposable w;
    public final DialogInterfaceOnKeyListenerC1564805xj o = new DialogInterfaceOnKeyListenerC1564805xj(new WeakReference(new DialogInterface.OnKeyListener() { // from class: X.05tm
        public boolean a;

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialog, int i, KeyEvent event) {
            boolean z;
            List<DialogInterface.OnKeyListener> listAk;
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(event, "event");
            InterfaceC1540405tn interfaceC1540405tn = this.b.a;
            if (interfaceC1540405tn != null && (listAk = interfaceC1540405tn.ak()) != null) {
                Iterator<DialogInterface.OnKeyListener> it = listAk.iterator();
                while (it.hasNext()) {
                    it.next().onKey(dialog, i, event);
                }
            }
            InterfaceC1554905w8 interfaceC1554905w8 = this.b.c;
            if (interfaceC1554905w8 != null) {
                C067O c067oTw0 = interfaceC1554905w8.Tw0();
                if ((c067oTw0 instanceof C067Q) && c067oTw0 != null) {
                    c067oTw0.LIZ(new C060F(dialog, i, event));
                }
            }
            if (i != 25 && i != 24) {
                z = false;
            } else {
                z = true;
            }
            if (LiveFlavorUtils.isDouyin && z) {
                this.b.getClass();
                IService service = ServiceManager.getService(IInteractGameService.class);
                Intrinsics.checkNotNull(service);
                if (!((IMiddlewareInteractGameService) service).isPlayingGame(InteractID.EffectGame)) {
                    IService service2 = ServiceManager.getService(IKtvService.class);
                    Intrinsics.checkNotNull(service2);
                    if (!((IKtvService) service2).isInKtvState(1) || !C1527205rf.LIZ.getValue().booleanValue()) {
                        RxBus.LIZJ().LIZ(new AnonymousClass0774(i, event));
                        return false;
                    }
                }
            }
            if (event.getAction() == 0) {
                this.a = true;
                return false;
            }
            if (4 != i || !this.a) {
                return false;
            }
            this.b.onBackPressed();
            this.a = false;
            return true;
        }
    }));
    public final CompositeDisposable u = new CompositeDisposable();

    public boolean Ah(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public boolean Dh() {
        return this instanceof C1575705zU;
    }

    public boolean Eh(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public void Lh(float f, float f2, float f3, float f4, float f5, float f6) {
    }

    public void Mh() {
    }

    public boolean Nh(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    public boolean Oh(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        return true;
    }

    public boolean Qh(MotionEvent e, boolean z) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    public void Rh(MotionEvent motionEvent) {
    }

    public void Sh(String str) {
    }

    public void Th() {
        this.p = null;
    }

    public void lh(boolean z, boolean z2) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public abstract void th(float f, float f2);

    public void onWidgetLoaded() {
        Ch();
    }

    public View.OnTouchListener wh() {
        return this.p;
    }

    public final boolean Jh() {
        RoomContext roomContextZh = zh();
        if (roomContextZh != null) {
            return roomContextZh.LLFZ();
        }
        return false;
    }

    public final Room getRoom() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return DataCenterExtensionsKt.room(dataCenter);
        }
        return null;
    }

    public final boolean isAnchor() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.LP0();
        }
        return false;
    }

    public final Activity uh() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.ii();
        }
        return null;
    }

    public final View xh() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.Sz();
        }
        return null;
    }

    public final RoomContext zh() {
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext instanceof RoomContext) {
            return (RoomContext) middlewareRoomContext;
        }
        return null;
    }

    public final boolean Bh() {
        if (Jg() || Ig()) {
            return true;
        }
        return false;
    }

    public final boolean Ig() {
        Integer num = (Integer) this.dataCenter.get("data_screen_orientation", (String) 1);
        if (num != null && num.intValue() == 1 && this.dataContext != null) {
            return true;
        }
        return false;
    }

    public final boolean isHideInteractLayout() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && ((Boolean) dataCenter.get("DATA_IS_HIDE_INTERACTION", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean isPortraitView() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            return true;
        }
        return false;
    }

    public final InterfaceC1576105zY vh() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            return (InterfaceC1576105zY) interfaceC1572905z2LIZ.getAbility(InterfaceC1576105zY.class);
        }
        return null;
    }

    public final boolean Hh() {
        Room room;
        RoomContext roomContextZh;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (roomContextZh = zh()) == null || !C1553705vw.LIZ(room, roomContextZh) || isAnchor() || !C1619506Fq.LIZ(room) || Jh()) {
            return false;
        }
        RoomContext roomContextZh2 = zh();
        if (roomContextZh2 != null && roomContextZh2.isMediaRoom()) {
            return false;
        }
        return true;
    }

    public final boolean Jg() {
        DataCenter dataCenter;
        C06YA c06yaLJI = C06HF.LJI(this.dataCenter);
        if (c06yaLJI == null || !c06yaLJI.al1() || (dataCenter = this.dataCenter) == null || !C06HF.LIZJ() || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || DataCenterExtensionsKt.isAnchor(dataCenter, false) || PadConfigUtils.LIZ() || FoldScreenUtils.LJ() || !C06HF.LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean Kg() {
        RoomContext roomContextZh = zh();
        if (roomContextZh == null) {
            return false;
        }
        if (!ClearScreenHelper.LJII()) {
            if (!ClearScreenHelper.LJ(this.dataCenter)) {
                return false;
            }
            if (!roomContextZh.LJI().getValue().booleanValue() && roomContextZh.getCleanMode().getValue().intValue() != ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
                return false;
            }
        }
        return true;
    }

    public final boolean Kh() {
        InterfaceC1162704Zy<C1520605qb> interfaceC1162704ZyRn1;
        C1520605qb value;
        C1536705tC c1536705tC;
        PropertyOwner<Boolean> propertyOwner;
        RoomContext roomContextZh = zh();
        if (roomContextZh != null && (interfaceC1162704ZyRn1 = roomContextZh.rn1()) != null && (value = interfaceC1162704ZyRn1.getValue()) != null && (c1536705tC = value.LIZLLL) != null && (propertyOwner = c1536705tC.LIZIZ) != null && propertyOwner.c.booleanValue()) {
            return true;
        }
        return false;
    }

    public final Observable<Unit> Wh() {
        InterfaceC1162204Zt<InterfaceC1551305vY> interfaceC1162204ZtAo1;
        InterfaceC1551305vY value;
        C06YA.p.getClass();
        if (C06YG.LIZ()) {
            ALogger.d("timerTag", "AbsInteractionFragment.java # startTimer # get common timer");
            IVisibilityControlService iVisibilityControlServiceLJII = C06HF.LJII(this.dataCenter);
            if (iVisibilityControlServiceLJII != null) {
                return iVisibilityControlServiceLJII.startVisibilityTimer();
            }
            return null;
        }
        ALogger.d("timerTag", "AbsInteractionFragment.java # startTimer # get dataContext timer");
        RoomContext roomContextZh = zh();
        if (roomContextZh != null && (interfaceC1162204ZtAo1 = roomContextZh.ao1()) != null && (value = interfaceC1162204ZtAo1.getValue()) != null) {
            return value.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1560405x1
    public final void disposePlayControlTimer() {
        InterfaceC1162204Zt<InterfaceC1551305vY> interfaceC1162204ZtAo1;
        InterfaceC1551305vY value;
        Disposable disposable;
        Disposable disposable2 = this.s;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.s) != null) {
            disposable.dispose();
        }
        C06YA.p.getClass();
        if (C06YG.LIZ()) {
            IVisibilityControlService iVisibilityControlServiceLJII = C06HF.LJII(this.dataCenter);
            if (iVisibilityControlServiceLJII != null) {
                iVisibilityControlServiceLJII.stopVisibilityTimer();
                return;
            }
            return;
        }
        RoomContext roomContextZh = zh();
        if (roomContextZh == null || (interfaceC1162204ZtAo1 = roomContextZh.ao1()) == null || (value = interfaceC1162204ZtAo1.getValue()) == null) {
            return;
        }
        value.release();
    }

    public final boolean Fh() {
        IUserService iUserService;
        boolean zLJJIII;
        boolean zT;
        boolean zLJJIJLIJ;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (iUserService = (IUserService) ServiceManager.getService(IUserService.class)) != null && iUserService.user() != null) {
            IService service = ServiceManager.getService(IUserService.class);
            Intrinsics.checkNotNull(service);
            IUser currentUser = ((IUserService) service).user().getCurrentUser();
            Intrinsics.checkNotNull(currentUser, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
            User user = (User) currentUser;
            if (user != null) {
                boolean zIsAnchor = isAnchor();
                if (iInteractService.getVideoTalkService() != null) {
                    zLJJIII = iInteractService.getVideoTalkService().LJJIII(user.getIdString(), zIsAnchor);
                } else {
                    zLJJIII = false;
                }
                if (iInteractService.getAudioTalkService() != null) {
                    zT = iInteractService.getAudioTalkService().T(user.getIdString(), zIsAnchor);
                } else {
                    zT = false;
                }
                if (iInteractService.getInteractAudienceService() != null) {
                    zLJJIJLIJ = ((C307070Bu2) iInteractService.getInteractAudienceService()).LJJIJLIJ(user, zIsAnchor);
                } else {
                    zLJJIJLIJ = false;
                }
                if (!zLJJIII && !zT && !zLJJIJLIJ) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean Uh() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDn1;
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null && c06viLIZ.JG()) {
            return true;
        }
        if (ClearScreenHelper.LIZ()) {
            return false;
        }
        C1666506Xs.i.getClass();
        C1666506Xs c1666506XsLIZ = C1556005wJ.LIZ();
        if (c1666506XsLIZ != null && c1666506XsLIZ.d.getValue().booleanValue()) {
            return true;
        }
        RoomContext roomContextZh = zh();
        if (roomContextZh != null && (interfaceC1162204ZtDn1 = roomContextZh.Dn1()) != null && interfaceC1162204ZtDn1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1560405x1
    public final boolean onBackPressed() {
        if (Ih(true)) {
            return true;
        }
        RoomContext roomContextZh = zh();
        if (roomContextZh != null && roomContextZh.bo1().getValue().LIZ) {
            RxBus.LIZJ().LIZ(new C1528905rw());
            return true;
        }
        LiveEvent liveEvent = new LiveEvent(8);
        Bundle bundle = new Bundle();
        bundle.putLong("time", System.currentTimeMillis());
        bundle.putString("action_type", "draw");
        liveEvent.setData(bundle);
        RxBus.LIZJ().LIZ(liveEvent);
        Sh("back_press_to_finish_live");
        C1141604Rv.LIZIZ = true;
        C04WL.LIZIZ = true;
        C1141804Rx.LIZIZ = true;
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        C1567305y8 c1567305y8;
        C1641106Ny c1641106Ny;
        InterfaceC1162704Zy<View.OnTouchListener> interfaceC1162704ZyAl1;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1560405x1.class);
        }
        this.u.dispose();
        disposePlayControlTimer();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
        this.b = null;
        this.c = null;
        GestureDetectLayout gestureDetectLayout = this.d;
        if (gestureDetectLayout != null) {
            gestureDetectLayout.setSlideAction(null);
        }
        Disposable disposable = this.f6357t;
        if (disposable != null) {
            disposable.dispose();
            this.f6357t = null;
        }
        Disposable disposable2 = this.r;
        if (disposable2 != null) {
            disposable2.dispose();
            this.r = null;
        }
        Disposable disposable3 = this.w;
        if (disposable3 != null) {
            disposable3.dispose();
            this.w = null;
        }
        Disposable disposable4 = this.v;
        if (disposable4 != null) {
            disposable4.dispose();
            this.v = null;
        }
        Th();
        LayerContext componentContext2 = getComponentContext();
        if ((componentContext2 instanceof C1567305y8) && (c1567305y8 = (C1567305y8) componentContext2) != null && (c1641106Ny = c1567305y8.LJIIJJI) != null && (interfaceC1162704ZyAl1 = c1641106Ny.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(null);
        }
        this.q = null;
        this.l = false;
    }

    public final void Ch() {
        Field declaredField;
        int iLJ;
        View rootView;
        if (!this.e) {
            this.h = new C1540505to(this);
            Context context = getContext();
            C1540505to c1540505to = this.h;
            Intrinsics.checkNotNull(c1540505to);
            this.g = new GestureDetector(context, c1540505to);
            C060E c060e = C1576505zc.LIZ;
            View rootView2 = null;
            if (c060e.LIZIZ()) {
                try {
                    GestureDetector gestureDetector = this.g;
                    if (gestureDetector != null && (declaredField = gestureDetector.getClass().getDeclaredField("mMinimumFlingVelocity")) != null) {
                        declaredField.setAccessible(true);
                        GestureDetector gestureDetector2 = this.g;
                        if (c060e.LIZIZ()) {
                            iLJ = c060e.LJ();
                        } else {
                            iLJ = 150;
                        }
                        declaredField.setInt(gestureDetector2, iLJ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ui.fra1.w.ges.GestureWidget", "conges", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            if (this.g != null && C1542305u6.LIZ.getValue().LIZIZ()) {
                GestureDetector gestureDetector3 = this.g;
                Intrinsics.checkNotNull(gestureDetector3);
                this.i = new C1542205u5(gestureDetector3);
            }
            if (isPortraitView() && ClearScreenHelper.LJ(this.dataCenter) && !isAnchor()) {
                if (this.j == null) {
                    InterfaceC1558805wl interfaceC1558805wl = this.b;
                    if (interfaceC1558805wl != null) {
                        rootView = interfaceC1558805wl.getRootView();
                    } else {
                        rootView = null;
                    }
                    Intrinsics.checkNotNull(rootView);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DataCenter dataCenter = getDataCenter();
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "getDataCenter(...)");
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    C06TK c06tk = new C06TK(context2, rootView);
                    C1576005zX.LIZ(dataCenter, c06tk);
                    this.j = c06tk;
                    this.r = Disposables.LIZ(new AActionS406S0200000_3(this, c06tk, 7));
                }
                if (this.n == null && ClearScreenHelper.LJIIL(getDataCenter()) && ClearScreenHelper.LJIIJ().LJIIIZ()) {
                    InterfaceC1558805wl interfaceC1558805wl2 = this.b;
                    if (interfaceC1558805wl2 != null) {
                        rootView2 = interfaceC1558805wl2.getRootView();
                    }
                    Intrinsics.checkNotNull(rootView2);
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    DataCenter dataCenter2 = getDataCenter();
                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "getDataCenter(...)");
                    Intrinsics.checkNotNullParameter(rootView2, "rootView");
                    C15982067l c15982067l = new C15982067l(context3, rootView2, dataCenter2);
                    C1576005zX.LIZ(dataCenter2, c15982067l);
                    this.n = c15982067l;
                    c15982067l.LIZJ = new InterfaceC1532105sS() { // from class: X.05tr
                        @Override // X.InterfaceC1532105sS
                        public final void LIZ(MotionEvent motionEvent) {
                            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                            C1540505to c1540505to2 = this.LIZ.h;
                            if (c1540505to2 != null) {
                                c1540505to2.LIZ(motionEvent);
                            }
                        }
                    };
                    this.w = Disposables.LIZ(new AActionS406S0200000_3(this, c15982067l, 8));
                }
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.k = new C1533805sj(context4);
            ViewOnTouchListenerC1540605tp viewOnTouchListenerC1540605tp = new ViewOnTouchListenerC1540605tp(this);
            this.f = viewOnTouchListenerC1540605tp;
            GestureDetectLayout gestureDetectLayout = this.d;
            if (gestureDetectLayout != null) {
                Intrinsics.checkNotNull(viewOnTouchListenerC1540605tp);
                gestureDetectLayout.LIZIZ(viewOnTouchListenerC1540605tp);
            }
            this.e = true;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        InterfaceC1558805wl interfaceC1558805wlLJI;
        InterfaceC1554905w8 interfaceC1554905w8LIZ;
        GestureDetectLayout gestureDetectLayoutXS;
        Fragment fragment;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1554905w8 interfaceC1554905w8;
        PropertyOwner loadState;
        Disposable disposableLIZ;
        PropertyOwner loadState2;
        Disposable disposableLIZ2;
        C1567305y8 c1567305y8;
        C1641106Ny c1641106Ny;
        InterfaceC1162704Zy<View.OnTouchListener> interfaceC1162704ZyAl1;
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL;
        DialogFragment dialogFragment;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        Dialog dialog = null;
        if (componentContext != null) {
            interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext);
        } else {
            interfaceC1540405tnLIZIZ = null;
        }
        this.a = interfaceC1540405tnLIZIZ;
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null) {
            interfaceC1558805wlLJI = C1572805z1.LJI(componentContext2);
        } else {
            interfaceC1558805wlLJI = null;
        }
        this.b = interfaceC1558805wlLJI;
        LayerContext componentContext3 = getComponentContext();
        if (componentContext3 != null) {
            interfaceC1554905w8LIZ = C1572805z1.LIZ(componentContext3);
        } else {
            interfaceC1554905w8LIZ = null;
        }
        this.c = interfaceC1554905w8LIZ;
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            gestureDetectLayoutXS = interfaceC1558805wl.XS();
        } else {
            gestureDetectLayoutXS = null;
        }
        if (!(gestureDetectLayoutXS instanceof GestureDetectLayout)) {
            gestureDetectLayoutXS = null;
        }
        this.d = gestureDetectLayoutXS;
        if (gestureDetectLayoutXS != null) {
            gestureDetectLayoutXS.setEnableSlide(Dh());
        }
        GestureDetectLayout gestureDetectLayout = this.d;
        if (gestureDetectLayout != null) {
            gestureDetectLayout.setSlideAction(new InterfaceC1551705vc() { // from class: X.05tv
                @Override // X.InterfaceC1551705vc
                public final void LIZ(int i) {
                    GestureWidget gestureWidget = this.LIZ;
                    float f = i;
                    View viewXh = gestureWidget.xh();
                    if (viewXh != null) {
                        gestureWidget.th(f, viewXh.getTranslationX());
                    }
                }
            });
        }
        this.dataCenter.lambda$put$1("data_text_message_widget_slide", Boolean.valueOf(Dh()));
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            fragment = interfaceC1540405tn.getFragment();
        } else {
            fragment = null;
        }
        if ((fragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
            dialog = dialogFragment.getDialog();
        }
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setSoftInputMode(50);
            }
            dialog.setOnKeyListener(this.o);
        }
        RoomContext roomContextZh = zh();
        if (roomContextZh != null && (interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL()) != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJII(this.dataCenter)) {
                C951570alE c951570alE = roomContextZh.K4;
                KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
                ((InterfaceC1162304Zu) c951570alE.LIZ(roomContextZh, kPropertyArr[105])).setValue(new InterfaceC1144304Sw() { // from class: X.05tu
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return this.LIZ.h;
                    }
                });
                ((InterfaceC1162304Zu) roomContextZh.L4.LIZ(roomContextZh, kPropertyArr[106])).setValue(new InterfaceC1144304Sw() { // from class: X.05tt
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        return new ALambdaS887S0100000_3(this.LIZ, 524);
                    }
                });
            }
        }
        this.q = new ATListenerS614S0100000_3(this, 10);
        LayerContext componentContext4 = getComponentContext();
        if ((componentContext4 instanceof C1567305y8) && (c1567305y8 = (C1567305y8) componentContext4) != null && (c1641106Ny = c1567305y8.LJIIJJI) != null && (interfaceC1162704ZyAl1 = c1641106Ny.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(this.q);
        }
        InterfaceC1554905w8 interfaceC1554905w82 = this.c;
        if (interfaceC1554905w82 != null && (loadState2 = interfaceC1554905w82.getLoadState()) != null && (disposableLIZ2 = IComponentAbilityKt.LIZ(loadState2, new ALambdaS834S0100000_3(this, 238))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ2, this.u);
        }
        if (Jh() && LiveComponentStrategySwitch.enableVSStrategy() && isPortraitView() && (interfaceC1554905w8 = this.c) != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLIZ = IComponentAbilityKt.LIZ(loadState, new ALambdaS834S0100000_3(this, 239))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.u);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1542105u4.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 300));
        LayerContext componentContext5 = getComponentContext();
        if (componentContext5 != null && (interfaceC1572905z2LIZ = componentContext5.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1560405x1.class, this);
        }
    }

    public final void onEvent(C1542105u4 c1542105u4) {
        if (ClearScreenHelper.LJI(zh(), this.dataCenter)) {
            return;
        }
        Lg(!isHideInteractLayout(), null);
    }

    public boolean C8(MotionEvent e) {
        InterfaceC1708806fr value;
        Intrinsics.checkNotNullParameter(e, "e");
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && c1709906g2LIZIZ.al1().getValue() != null && (value = c1709906g2LIZIZ.al1().getValue()) != null) {
            return value.C8(e);
        }
        return false;
    }

    public final boolean Ih(boolean z) {
        InterfaceC1439630nSQ interfaceC1439630nSQ = (InterfaceC1439630nSQ) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1439630nSQ.class);
        if (interfaceC1439630nSQ != null && interfaceC1439630nSQ.isShowStickerView()) {
            if (z) {
                interfaceC1439630nSQ.hideStickerView();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData)) {
            onWidgetLoaded();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r1 > ((java.lang.Number) r0).intValue()) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (Kg() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (Bh() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        r3 = new android.graphics.Rect();
        r0 = zh();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r0 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        r0 = r0.getRoom();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r0 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r0 = r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r0 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r1 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.curPlayer(r0.getRoomId(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r1 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        r0 = r1.getRenderView();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r0 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        if (r0.getSelfView() == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        r0 = r1.getRenderView();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r0.getSelfView().getGlobalVisibleRect(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        if (r8.getRawX() < r3.left) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        if (r8.getRawX() > r3.right) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r8.getRawY() < r3.top) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r8.getRawY() > r3.bottom) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        r1 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJ.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getValue(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        if (((java.lang.Boolean) r1).booleanValue() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        r0 = zh();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        if (r0 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        r0 = r0.LJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
    
        if (r0 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        if (r0.getValue().booleanValue() != true) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
    
        if (isAnchor() != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        Vh(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ed, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        if (Bh() != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f8, code lost:
    
        if (Kg() == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fa, code lost:
    
        Vh(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ff, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0104, code lost:
    
        if (Bh() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
    
        if (Kg() != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010c, code lost:
    
        Lg(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
    
        if (r1 > r0.getHeight()) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0140, code lost:
    
        Lg(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0145, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0146, code lost:
    
        Vh(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014c, code lost:
    
        Lg(!r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0151, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Xh(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget.Xh(android.view.MotionEvent):void");
    }

    public final void Vh(boolean z, MotionEvent motionEvent) {
        RoomContext roomContextZh = zh();
        if (roomContextZh == null) {
            return;
        }
        if (ClearScreenHelper.LJ(getDataCenter()) && isAnchor()) {
            return;
        }
        if (!ClearScreenHelper.LJII()) {
            if (ClearScreenHelper.LJ(this.dataCenter)) {
                if (!roomContextZh.LJI().getValue().booleanValue() && roomContextZh.getCleanMode().getValue().intValue() != ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
                    return;
                }
            } else {
                return;
            }
        }
        if (Fh() && CleanScreenABUtils.enableLinkGuestOptimize(Boolean.valueOf(isAnchor()))) {
            ToastUtil.centerToast(R.string.__res_0x7f1199d0);
            ALogger.e("GestureWidget", "rejected screen clean for pure clean mode");
            return;
        }
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            return;
        }
        C06ZT c06ztLIZ = C1565105xm.LIZ(this.d);
        if (c06ztLIZ != null) {
            boolean zLJJIIJZLJL = c06ztLIZ.LJJIIJZLJL(motionEvent);
            MotionEvent motionEvent2 = c06ztLIZ.LJJLIIIJ;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            c06ztLIZ.LJJLIIIJ = null;
            if (zLJJIIJZLJL) {
                ALogger.e("GestureWidget", "刚退出pinch放大模式，这里不消费了");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time is ");
        sb.append(System.currentTimeMillis());
        ALogger.d("clearscreen_tag", StringBuilderCache.release(sb));
        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(z, true));
        if (z) {
            ClearScreenLogUtils.Companion.LIZLLL(this.dataCenter, "click_button", null);
        } else {
            ClearScreenLogUtils.Companion.LJFF(this.dataCenter, "click_button", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(boolean r6, android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget.Lg(boolean, android.view.MotionEvent):void");
    }

    @Override // X.InterfaceC1560405x1
    public final void Gg0(boolean z, Integer num, Integer num2, Boolean bool) {
        GestureDetectLayout gestureDetectLayout = this.d;
        if (gestureDetectLayout == null) {
            return;
        }
        gestureDetectLayout.setIsInPk(z);
        if (num != null) {
            gestureDetectLayout.setPkTopY(num.intValue());
        }
        if (num2 != null) {
            gestureDetectLayout.setPkBottomY(num2.intValue());
        }
        if (bool != null) {
            gestureDetectLayout.setIsAnchor(Boolean.valueOf(bool.booleanValue()));
        }
    }

    @Override // X.InterfaceC1560405x1
    public final void zx0(boolean z, Integer num, Integer num2, Boolean bool) {
        GestureDetectLayout gestureDetectLayout = this.d;
        if (gestureDetectLayout == null) {
            return;
        }
        gestureDetectLayout.setIsInMultiAnchorLink(z);
        if (num != null) {
            gestureDetectLayout.setMultiAnchorTopY(num.intValue());
        }
        if (num2 != null) {
            gestureDetectLayout.setMultiAnchorBottomY(num2.intValue());
        }
        if (bool != null) {
            gestureDetectLayout.setIsAnchor(Boolean.valueOf(bool.booleanValue()));
        }
    }
}
