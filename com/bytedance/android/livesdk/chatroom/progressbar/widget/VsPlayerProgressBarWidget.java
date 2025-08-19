package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.AbstractC1419370mvk;
import X.AnonymousClass0701;
import X.C06XK;
import X.C06YB;
import X.C06YQ;
import X.C07JV;
import X.C07NN;
import X.C1621630sBy;
import X.C1666406Xr;
import X.C1706406fT;
import X.C1714106gi;
import X.C1715106gs;
import X.C1718006hL;
import X.C1720406hj;
import X.C1827406yz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1665506Xi;
import X.InterfaceC1668106Yi;
import X.InterfaceC1716006h1;
import X.InterfaceC1716106h2;
import X.InterfaceC1831906zi;
import Y.AObjectS143S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public final class VsPlayerProgressBarWidget extends PlayerProgressBarWidget implements InterfaceC1668106Yi {
    public C06XK C;
    public C06YB D;
    public AObjectS143S0100000_3 E;
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(93));
    public C1714106gi G = new AbstractC1419370mvk() { // from class: X.06gi
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            final VsPlayerProgressBarWidget vsPlayerProgressBarWidget = this.LIZ;
            if (vsPlayerProgressBarWidget.context != null) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vsSeekHighLight", new BaseStatefulMethod.Provider() { // from class: X.06gh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        DataCenter dataCenter = vsPlayerProgressBarWidget.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                        return new C1715506gw(dataCenter);
                    }
                }));
            }
            ALogger.e("VSProgressBarWidget", "provideStatelessMethods: null context");
            return MapsKt__MapsKt.emptyMap();
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f38;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final IProgressCastService Kg() {
        return new C1715106gs();
    }

    public final C07JV Zh() {
        return AnonymousClass0701.LJIJI(this.dataCenter, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.G = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Jg() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || !DataCenterExtensionsKt.LIZJ(dataCenter)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Kh() {
        xh().setOnDrawOver(new ALambdaS834S0100000_3(this, 106));
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        AObjectS143S0100000_3 aObjectS143S0100000_3 = this.E;
        if (aObjectS143S0100000_3 != null) {
            this.dataCenter.removeObserver(aObjectS143S0100000_3);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Fh() {
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.dataCenter);
        if (interfaceC1665506XiProvideVSPlayerTipService != null) {
            interfaceC1665506XiProvideVSPlayerTipService.hidePlayerTip("from_highlight");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Mh() {
        C06XK c06xk = this.C;
        if (c06xk != null) {
            if (!this.s) {
                c06xk.LJIIIZ(false);
            } else {
                c06xk.LJIIIZ(true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Qh() {
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        C06XK c06xk = this.C;
        if (c06xk == null || (c06ybProvideContext = c06xk.provideContext()) == null || (interfaceC1162204ZtDl1 = c06ybProvideContext.dl1()) == null || !interfaceC1162204ZtDl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Sh() {
        C1714106gi c1714106gi = this.G;
        if (c1714106gi != null) {
            Disposable disposableSubscribe = C1706406fT.LIZ().registerExternalMethodFactory(c1714106gi).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bind(disposableSubscribe);
            ALogger.i("VSProgressBarWidget", "seekMethodFactory register");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final long th() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZJ(dataCenter)) {
            return ((Number) this.F.getValue()).longValue();
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Hh() {
        xh().i = ((VSOptimizeConfig) VSOptimizeUtils.LIZ.getValue()).getSeek();
        xh().setImportantForAccessibility(1);
        xh().setFocusable(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Uh() {
        C07JV c07jvZh;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        if (!PadConfigUtils.LIZJ() && ((c07jvZh = Zh()) == null || (interfaceC1162204ZtLJJIL = c07jvZh.LJJIL()) == null || !interfaceC1162204ZtLJJIL.getValue().booleanValue())) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Xh() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        super.Xh();
        C07JV c07jvZh = Zh();
        if (c07jvZh != null && (interfaceC1162204ZtLJJIL = c07jvZh.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue() && !PadConfigUtils.LIZJ()) {
            LayoutParamExtensionsKt.LJIILIIL(zh(), UtilityKotlinExtentionsKt.LJIIJ(24));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final String vh() {
        int i;
        IRoom iRoomLJ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && VSRoomKt.isMergeVSLive(iRoomLJ)) {
            i = R.string.__res_0x7f11a5c5;
        } else {
            i = R.string.__res_0x7f11b330;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Jh() {
        boolean z;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        Integer value;
        Integer value2;
        C06XK c06xk = this.C;
        if (c06xk != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.ProgressBar;
            NextLiveData<Integer> nextLiveDataLJI = c06xk.LJI(key);
            if (nextLiveDataLJI != null && (value2 = nextLiveDataLJI.getValue()) != null && value2.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            PlayerViewControl.KEY key2 = PlayerViewControl.KEY.PlayTip;
            NextLiveData<Integer> nextLiveDataLJI2 = c06xk.LJI(key2);
            if (nextLiveDataLJI2 != null && (value = nextLiveDataLJI2.getValue()) != null && value.intValue() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.s = z;
            C07JV c07jvZh = Zh();
            if (c07jvZh != null && (interfaceC1162204ZtLJJIL = c07jvZh.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue()) {
                c06xk.LIZJ(PlayerViewControl.KEY.LivePlayControl, false);
            } else if (z) {
                c06xk.LJIIIZ(false);
            } else {
                c06xk.LIZJ(key, true);
            }
            if (!z2) {
                c06xk.LIZJ(key2, true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final boolean Eh(float f) {
        boolean z;
        IRoom iRoomLJ;
        if (MathKt__MathJVMKt.roundToInt(f) == 100) {
            z = true;
        } else {
            z = false;
        }
        long jIntValue = VSSettingKeys.LIVE_MATCH_SEEK_MIN_LIMIT.getValue().intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needSeekProgressRoundToInt: ");
        sb.append(f);
        sb.append(", roundTo100:");
        sb.append(z);
        sb.append(", minLimit:");
        sb.append(jIntValue);
        ALogger.i("VSProgressBarWidget", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && VSRoomKt.isMergeVSLive(iRoomLJ)) {
            if (z && jIntValue >= 60) {
                return true;
            }
            return false;
        }
        return z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final void Oh(C1827406yz c1827406yz) {
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        super.Oh(c1827406yz);
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.dataCenter);
        if (interfaceC1665506XiProvideVSPlayerTipService != null && (c1666406XrProvideVSPlayTipsContext = interfaceC1665506XiProvideVSPlayerTipService.provideVSPlayTipsContext()) != null && (interfaceC1162204ZtCl1 = c1666406XrProvideVSPlayTipsContext.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue() && Intrinsics.areEqual(((LinkedHashMap) c1666406XrProvideVSPlayTipsContext.d).get("from_highlight"), Boolean.TRUE)) {
            return;
        }
        zh().setAlpha(1.0f);
    }

    public final void Yh(PadOrientation padOrientation) {
        PlayerViewControl.Type type;
        ViewGroup viewGroup;
        C07JV c07jvZh;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        if (padOrientation == null) {
            if (OrientationUtils.LJIIL()) {
                padOrientation = PadOrientation.LANDSCAPE;
            } else {
                padOrientation = PadOrientation.PORTRAIT;
            }
        }
        if (this.containerView != null && getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.ProgressBar;
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            if (padOrientation == PadOrientation.LANDSCAPE || ((c07jvZh = Zh()) != null && (interfaceC1162204ZtLJJIL = c07jvZh.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue())) {
                type = PlayerViewControl.Type.ALPHA;
            } else {
                type = PlayerViewControl.Type.BOTTOM;
            }
            C06YQ c06yq = new C06YQ(0.0f, containerView, this, key, PlayerViewControl.Style.HIDE, type, true, false, false);
            C06XK c06xk = this.C;
            if (c06xk != null) {
                c06xk.LJ(key);
            }
            C06XK c06xk2 = this.C;
            if (c06xk2 != null) {
                c06xk2.LIZIZ(c06yq);
            }
            if (padOrientation == PadOrientation.PORTRAIT && (viewGroup = this.containerView) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
            }
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZJ(dataCenter) && C07NN.LIZLLL(this.dataCenter).ug()) {
            C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter);
            if (c06xkProvideVSPlayerViewControlService != null) {
                boolValueOf = Boolean.valueOf(c06xkProvideVSPlayerViewControlService.getVisibilityStatus());
            } else {
                boolValueOf = null;
            }
            return !Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        return !this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0218  */
    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r10) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget.onLoad(java.lang.Object[]):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, X.InterfaceC1828106z6
    public final void i5(PlayerSeekBar seekBar, C1827406yz vsSeekBarMark) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
        super.i5(seekBar, vsSeekBarMark);
        C06XK c06xk = this.C;
        if (c06xk != null) {
            c06xk.resetHideTask();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final InterfaceC1716006h1 Lg(ConstraintLayout constraintLayout, View vsSeekToNow, PlayerSeekBar vsProgressSeekBar, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(vsSeekToNow, "vsSeekToNow");
        Intrinsics.checkNotNullParameter(vsProgressSeekBar, "vsProgressSeekBar");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C1720406hj(constraintLayout, vsSeekToNow, vsProgressSeekBar, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget
    public final InterfaceC1716106h2 uh(C1718006hL c1718006hL, final DataCenter dataCenter, long j, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new PlayerProgressBridge(c1718006hL, j, dataCenter, owner, new InterfaceC1831906zi() { // from class: X.06gp
            @Override // X.InterfaceC1831906zi
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1831906zi
            public final IQuality LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1831906zi
            public final long LIZJ() {
                if (DataCenterExtensionsKt.LJ(dataCenter).isMergeFirstShow()) {
                    return 60L;
                }
                return VSSettingKeys.LIVE_MATCH_SEEK_MIN_LIMIT.getValue().intValue();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget, X.InterfaceC1828106z6
    public final void P0(PlayerSeekBar seekBar, float f, boolean z, float f2) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        super.P0(seekBar, f, z, f2);
        PlayerSeekBar playerSeekBarXh = xh();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("百分之");
        sb.append(xh().getProgress());
        sb.append(", 进度条, 滑块, 向上滑动或向下滑动即可调整");
        LiveAccessibilityHelper.LIZ(playerSeekBarXh, StringBuilderCache.release(sb));
    }
}
