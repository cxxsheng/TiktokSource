package com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C06YM;
import X.C1666406Xr;
import X.C1669306Yu;
import X.C1704406f9;
import X.C1704906fE;
import X.C1706906fY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1668106Yi;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1734406jz;
import X.InterfaceC18375071m;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayerBackgroundWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi, Observer<KVData>, InterfaceC18375071m {
    public InterfaceC1669606Yx e;
    public ReplayDataContext g;
    public VideoViewParams h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 173));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 172));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 174));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 171));
    public CompositeDisposable f = new CompositeDisposable();

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40f1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View Ig() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        C06YM c06ymProvideVSPlayerViewControlService;
        this.dataCenter.removeObserver(this);
        InterfaceC1669606Yx interfaceC1669606Yx = this.e;
        if (interfaceC1669606Yx != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadow);
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowTop);
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowBottom);
        }
        InterfaceC1669606Yx interfaceC1669606Yx2 = this.e;
        if (interfaceC1669606Yx2 != null && (interfaceC1679906bCLIZ = interfaceC1669606Yx2.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
        this.e = null;
        this.g = null;
        this.f.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerBackgroundWidget.Kg():void");
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        C06YM c06ymProvideVSPlayerViewControlService;
        InterfaceC1669606Yx interfaceC1669606Yx = this.e;
        if (interfaceC1669606Yx != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadow);
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowTop);
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayerShadowBottom);
        }
        Kg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        this.f = new CompositeDisposable();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        this.g = C1704406f9.LIZIZ(dataCenter);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        this.e = interfaceC1669606YxLJ;
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
        Kg();
        this.dataCenter.observe("cmd_widget_loaded", this);
        this.dataCenter.observe("vs_link_room_data", this, true);
        this.dataCenter.observe("vs_data_update_link_room_info", this, true);
        this.dataCenter.observe("live_render_view_params", this, true);
    }

    public final void Jg(boolean z) {
        Boolean boolValueOf;
        Integer value;
        InterfaceC1669606Yx interfaceC1669606Yx;
        C06YM c06ymProvideVSPlayerViewControlService;
        Integer value2;
        InterfaceC1669606Yx interfaceC1669606Yx2;
        C06YM c06ymProvideVSPlayerViewControlService2;
        C06YM c06ymProvideVSPlayerViewControlService3;
        C06YM c06ymProvideVSPlayerViewControlService4;
        InterfaceC1669606Yx interfaceC1669606Yx3 = this.e;
        NextLiveData<Integer> nextLiveDataLJI = null;
        if (interfaceC1669606Yx3 != null && (c06ymProvideVSPlayerViewControlService4 = interfaceC1669606Yx3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            boolValueOf = Boolean.valueOf(c06ymProvideVSPlayerViewControlService4.getVisibilityStatus());
        } else {
            boolValueOf = null;
        }
        InterfaceC1669606Yx interfaceC1669606Yx4 = this.e;
        if (interfaceC1669606Yx4 != null && (c06ymProvideVSPlayerViewControlService3 = interfaceC1669606Yx4.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            nextLiveDataLJI = c06ymProvideVSPlayerViewControlService3.LJI(PlayerViewControl.KEY.PlayerShadowBottom);
        }
        if (!z) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value2 = nextLiveDataLJI.getValue()) != null && value2.intValue() == 0 && (interfaceC1669606Yx2 = this.e) != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606Yx2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                c06ymProvideVSPlayerViewControlService2.LIZ(PlayerViewControl.KEY.PlayerShadowBottom, false);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value = nextLiveDataLJI.getValue()) != null && value.intValue() == 1 && (interfaceC1669606Yx = this.e) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LIZ(PlayerViewControl.KEY.PlayerShadowBottom, true);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        boolean zBl1;
        Boolean boolValueOf;
        Integer value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode;
        C06YM c06ymProvideVSPlayerViewControlService;
        C06YM c06ymProvideVSPlayerViewControlService2;
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        Intrinsics.checkNotNullParameter(key, "key");
        PlayerViewControl.KEY key2 = PlayerViewControl.KEY.PlayerShadowBottom;
        if (key == key2) {
            InterfaceC1669606Yx interfaceC1669606Yx = this.e;
            if (interfaceC1669606Yx != null && (interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606Yx.provideVSPlayerTipService(this.dataCenter)) != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1734406jzProvideVSPlayerTipService.provideVSPlayTipsContext()) != null) {
                zBl1 = c1666406XrProvideVSPlayTipsContext.bl1();
            } else {
                zBl1 = false;
            }
            InterfaceC1669606Yx interfaceC1669606Yx2 = this.e;
            NextLiveData<Integer> nextLiveDataLJI = null;
            if (interfaceC1669606Yx2 != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606Yx2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                boolValueOf = Boolean.valueOf(c06ymProvideVSPlayerViewControlService2.getVisibilityStatus());
            } else {
                boolValueOf = null;
            }
            InterfaceC1669606Yx interfaceC1669606Yx3 = this.e;
            if (interfaceC1669606Yx3 != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606Yx3.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                nextLiveDataLJI = c06ymProvideVSPlayerViewControlService.LJI(key2);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                if (!DataCenterExtensionsKt.LIZLLL(dataCenter, true) || this.g == null || (interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter)) == null || !interfaceC1162204ZtCastScreenMode.getValue().booleanValue() || zBl1) {
                    return true;
                }
                return false;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && nextLiveDataLJI != null && (value = nextLiveDataLJI.getValue()) != null && value.intValue() == 0) {
                return !zBl1;
            }
        } else if (key == PlayerViewControl.KEY.PlayerShadowTop) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1669306Yu.class);
            if ((!abstractC1711206gFLIZ.LJIIL() || abstractC1711206gFLIZ.LJII()) && !abstractC1711206gFLIZ.LJ()) {
                UtilityKotlinExtentionsKt.LJIIJ(Ig(), false);
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoViewParams videoViewParams;
        InterfaceC1669606Yx interfaceC1669606Yx;
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1882223254) {
                if (iHashCode == -1836833765 && key.equals("cmd_widget_loaded") && (interfaceC1669606Yx = this.e) != null && (interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606Yx.provideVSPlayerTipService(this.dataCenter)) != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1734406jzProvideVSPlayerTipService.provideVSPlayTipsContext()) != null) {
                    RxUtilKt.LIZIZ(c1666406XrProvideVSPlayTipsContext.al1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrProvideVSPlayTipsContext, 49), 187)), this.f);
                    RxUtilKt.LIZIZ(c1666406XrProvideVSPlayTipsContext.Zk1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c1666406XrProvideVSPlayTipsContext, 50), 187)), this.f);
                    return;
                }
                return;
            }
            if (!key.equals("live_render_view_params") || (videoViewParams = (VideoViewParams) kVData.getData()) == null) {
                return;
            }
            this.h = videoViewParams;
            Kg();
        }
    }
}
