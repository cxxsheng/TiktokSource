package com.bytedance.android.livesdk.chatroom.widget;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C06XK;
import X.C07JV;
import X.C07NN;
import X.C1666406Xr;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1665506Xi;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayerShadowWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi, Observer<KVData> {
    public IVSPlayerService c;
    public C07JV e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 315));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 314));
    public CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4026;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View Jg() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View Kg() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final boolean Ig() {
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) == null || (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) == null || (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) == null || (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C06XK c06xkProvideVSPlayerViewControlService;
        this.dataCenter.removeObserver(this);
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowTop);
            c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowBottom);
        }
        this.e = null;
        this.d.dispose();
    }

    public final boolean th() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        IRoom iRoomLJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL2;
        IRoom iRoomLJ2;
        if (AnonymousClass0701.LIZLLL().LJIJ(this.dataCenter) && PadConfigUtils.LIZJ() && OrientationUtils.LJIIL()) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ2 = DataCenterExtensionsKt.LJ(dataCenter)) != null && VSRoomKt.isMergeVSLive(iRoomLJ2) && 1 != 0 && PadConfigUtils.LIZJ() && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 8}).contains(Integer.valueOf(OrientationUtils.LIZ()))) {
            return false;
        }
        C07JV c07jv = this.e;
        if (c07jv != null && (interfaceC1162204ZtLJJIL2 = c07jv.LJJIL()) != null && interfaceC1162204ZtLJJIL2.getValue().booleanValue()) {
            return Ig();
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 == null || (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter2)) == null || !iRoomLJ.isMergeFirstShow()) {
            if (!AnonymousClass0701.LIZLLL().LJIJ(this.dataCenter)) {
                return false;
            }
            C07JV c07jv2 = this.e;
            if ((c07jv2 != null && (interfaceC1162204ZtLJJIL = c07jv2.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue()) || !C07NN.LIZLLL(this.dataCenter).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean uh() {
        /*
            r5 = this;
            X.070u r1 = X.AnonymousClass0701.LIZLLL()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            boolean r0 = r1.LJIJ(r0)
            r4 = 0
            if (r0 == 0) goto L1a
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 == 0) goto L1a
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r0 == 0) goto L1a
            return r4
        L1a:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            r2 = 1
            if (r0 == 0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LJ(r0)
            if (r0 == 0) goto L58
            boolean r0 = com.bytedance.android.livesdk.vs.model.VSRoomKt.isMergeVSLive(r0)
            if (r0 != r2) goto L58
            r0 = 1
            r1 = 2
            if (r0 == 0) goto L58
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 == 0) goto L58
            java.lang.Integer[] r1 = new java.lang.Integer[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r4] = r0
            r0 = 8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r2] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            int r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L58
            return r4
        L58:
            X.07JV r0 = r5.e
            if (r0 == 0) goto L73
            X.04Zt r0 = r0.LJJIL()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L73
            boolean r0 = r5.Ig()
            return r0
        L73:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.07PA r3 = X.C07NN.LIZLLL(r0)
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r1 = com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum.PAID_ROOM
            r0 = 0
            boolean r0 = r3.Dg(r1, r0)
            if (r0 == 0) goto Lc8
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            if (r0 == 0) goto Lc8
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LJ(r0)
            if (r0 == 0) goto Lc8
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r0.getRoomAuthStatus()
            if (r0 == 0) goto Lc8
            int r0 = r0.getCastScreen()
            if (r0 != r2) goto Lc8
            X.070u r0 = X.AnonymousClass0701.LIZLLL()
            boolean r0 = r0.isSaas()
            if (r0 == 0) goto Lec
            X.06JK r0 = X.AnonymousClass0701.LJIJJLI()
            if (r0 == 0) goto Lc8
            boolean r0 = r0.LIZ()
            if (r0 != r2) goto Lc8
        Lae:
            X.06gt r1 = X.AnonymousClass0701.LIZIZ()
            if (r1 == 0) goto Ld5
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.04Zt r0 = r1.castScreenMode(r0)
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto Ld5
        Lc8:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZLLL(r1, r2)
            if (r0 != 0) goto Leb
        Ld5:
            X.07JV r0 = r5.e
            if (r0 == 0) goto Lf7
            X.04Zt r0 = r0.LJJIL()
            if (r0 == 0) goto Lf7
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto Lf7
        Leb:
            return r4
        Lec:
            X.06gt r0 = X.AnonymousClass0701.LIZIZ()
            boolean r0 = r0.LJFF()
            if (r0 != 0) goto Lae
            goto Lc8
        Lf7:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.PlayerShadowWidget.uh():boolean");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        IRoom iRoomLJ;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && VSRoomKt.isMergeVSLive(iRoomLJ) && PadConfigUtils.LIZJ() && newConfig.orientation == 2) {
            UtilityKotlinExtentionsKt.LJJIFFI(Kg(), false);
            UtilityKotlinExtentionsKt.LJJIFFI(Jg(), false);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IVSPlayerService iVSPlayerService;
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService;
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded") && (iVSPlayerService = this.c) != null && (interfaceC1665506XiProvideVSPlayerTipService = iVSPlayerService.provideVSPlayerTipService(this.dataCenter)) != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1665506XiProvideVSPlayerTipService.provideVSPlayTipsContext()) != null) {
                RxUtilKt.LIZIZ(c1666406XrProvideVSPlayTipsContext.al1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 701), 455)), this.d);
                RxUtilKt.LIZIZ(c1666406XrProvideVSPlayTipsContext.Zk1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 702), 455)), this.d);
            }
        }
    }

    public final void Lg(boolean z) {
        Boolean boolValueOf;
        Integer value;
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Integer value2;
        IVSPlayerService iVSPlayerService2;
        C06XK c06xkProvideVSPlayerViewControlService2;
        C06XK c06xkProvideVSPlayerViewControlService3;
        C06XK c06xkProvideVSPlayerViewControlService4;
        IVSPlayerService iVSPlayerService3 = this.c;
        NextLiveData<Integer> nextLiveDataLJI = null;
        if (iVSPlayerService3 != null && (c06xkProvideVSPlayerViewControlService4 = iVSPlayerService3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            boolValueOf = Boolean.valueOf(c06xkProvideVSPlayerViewControlService4.getVisibilityStatus());
        } else {
            boolValueOf = null;
        }
        IVSPlayerService iVSPlayerService4 = this.c;
        if (iVSPlayerService4 != null && (c06xkProvideVSPlayerViewControlService3 = iVSPlayerService4.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            nextLiveDataLJI = c06xkProvideVSPlayerViewControlService3.LJI(PlayerViewControl.KEY.PlayerShadowBottom);
        }
        if (!z) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value2 = nextLiveDataLJI.getValue()) != null && value2.intValue() == 0 && (iVSPlayerService2 = this.c) != null && (c06xkProvideVSPlayerViewControlService2 = iVSPlayerService2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                c06xkProvideVSPlayerViewControlService2.LIZ(PlayerViewControl.KEY.PlayerShadowBottom, false);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value = nextLiveDataLJI.getValue()) != null && value.intValue() == 1 && (iVSPlayerService = this.c) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.PlayerShadowBottom, true);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        boolean zBl1;
        Boolean boolValueOf;
        Integer value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06XK c06xkProvideVSPlayerViewControlService2;
        boolean z;
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService;
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        Intrinsics.checkNotNullParameter(key, "key");
        PlayerViewControl.KEY key2 = PlayerViewControl.KEY.PlayerShadowBottom;
        if (key == key2) {
            IVSPlayerService iVSPlayerService = this.c;
            if (iVSPlayerService != null && (interfaceC1665506XiProvideVSPlayerTipService = iVSPlayerService.provideVSPlayerTipService(this.dataCenter)) != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1665506XiProvideVSPlayerTipService.provideVSPlayTipsContext()) != null) {
                zBl1 = c1666406XrProvideVSPlayTipsContext.bl1();
            } else {
                zBl1 = false;
            }
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                View viewJg = Jg();
                if (!th() && !zBl1) {
                    z = false;
                } else {
                    z = true;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(viewJg, z);
            }
            IVSPlayerService iVSPlayerService2 = this.c;
            NextLiveData<Integer> nextLiveDataLJI = null;
            if (iVSPlayerService2 != null && (c06xkProvideVSPlayerViewControlService2 = iVSPlayerService2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                boolValueOf = Boolean.valueOf(c06xkProvideVSPlayerViewControlService2.getVisibilityStatus());
            } else {
                boolValueOf = null;
            }
            IVSPlayerService iVSPlayerService3 = this.c;
            if (iVSPlayerService3 != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                nextLiveDataLJI = c06xkProvideVSPlayerViewControlService.LJI(key2);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                if (!DataCenterExtensionsKt.LIZLLL(dataCenter2, true) || (interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter)) == null || !interfaceC1162204ZtCastScreenMode.getValue().booleanValue() || zBl1) {
                    return true;
                }
                return false;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value = nextLiveDataLJI.getValue()) != null && value.intValue() == 0) {
                return !zBl1;
            }
        } else if (key == PlayerViewControl.KEY.PlayerShadowTop) {
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            if (DataCenterExtensionsKt.LIZLLL(dataCenter3, true)) {
                UtilityKotlinExtentionsKt.LJJIFFI(Kg(), uh());
            }
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int i;
        InterfaceC1702406ep<Unit> interfaceC1702406epLJJIJIIJI;
        Maybe<AbstractC1443570nYm<Unit>> maybeLIZIZ;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<Unit> interfaceC1702406epLJJIJIIJI2;
        DataCenter dataCenter;
        IRoom iRoomLJ;
        C06XK c06xkProvideVSPlayerViewControlService;
        C07JV c07jv;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe2;
        this.d = new CompositeDisposable();
        this.e = AnonymousClass0701.LJIJI(this.dataCenter, null);
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        IRoom iRoom = DataCenterExtensionsKt.LIZ;
        dataCenter2.get("data_room");
        Object obj = dataCenter2.get("data_is_portrait");
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter2.get("data_is_anchor");
        if (obj2 == null) {
            obj2 = Boolean.FALSE;
        }
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            i = 80;
        } else {
            i = 140;
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(i);
        LayoutParamExtensionsKt.LJIIJ(Jg(), iLJIIJ);
        LayoutParamExtensionsKt.LJIIJ(Kg(), iLJIIJ);
        if (AnonymousClass0701.LIZLLL().LJIJ(this.dataCenter)) {
            Kg().setBackgroundResource(R.drawable.__res_0x7f087312);
            Jg().setBackgroundResource(R.drawable.__res_0x7f087312);
            if (PadConfigUtils.LIZJ() && (c07jv = this.e) != null && (interfaceC1162704ZyLJII = c07jv.LJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 703), 455))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
            }
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        this.c = iVSPlayerService;
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.PlayerShadowTop;
            PlayerViewControl.Type type = PlayerViewControl.Type.TOP;
            PlayerViewControl.Style style = PlayerViewControl.Style.HIDE;
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, Kg(), this, key, style, type, true, false, false);
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, Jg(), this, PlayerViewControl.KEY.PlayerShadowBottom, style, PlayerViewControl.Type.BOTTOM, true, false, false);
        }
        if (!uh()) {
            UtilityKotlinExtentionsKt.LJIJI(Kg());
        } else {
            UtilityKotlinExtentionsKt.LJIL(Kg());
        }
        if (!th()) {
            UtilityKotlinExtentionsKt.LJIJI(Jg());
        } else {
            UtilityKotlinExtentionsKt.LJIL(Jg());
        }
        if (AnonymousClass0701.LJJII().LIZ(this.dataCenter, false) && (dataCenter = this.dataCenter) != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && iRoomLJ.isMediaRoom()) {
            UtilityKotlinExtentionsKt.LJIJI(Kg());
            UtilityKotlinExtentionsKt.LJIJI(Jg());
        }
        this.dataCenter.observe("cmd_widget_loaded", this);
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        if (DataCenterExtensionsKt.LIZLLL(dataCenter3, true)) {
            C07JV c07jv2 = this.e;
            if (c07jv2 != null && (interfaceC1702406epLJJIJIIJI2 = c07jv2.LJJIJIIJI()) != null && interfaceC1702406epLJJIJIIJI2.hasValue()) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
            }
            C07JV c07jv3 = this.e;
            if (c07jv3 == null || (interfaceC1702406epLJJIJIIJI = c07jv3.LJJIJIIJI()) == null || (maybeLIZIZ = interfaceC1702406epLJJIJIIJI.LIZIZ()) == null || (disposableSubscribe = maybeLIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 704), 455))) == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            return;
        }
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup3);
    }
}
