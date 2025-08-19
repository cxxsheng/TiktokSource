package com.bytedance.android.livesdk.interactivity.interactive.episode;

import X.AnonymousClass0701;
import X.C06R3;
import X.C07F3;
import X.C07JV;
import X.C1636530sa0;
import X.C1673506aA;
import X.C1704906fE;
import X.C1709406fx;
import X.C1709906g2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1636660saD;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractivePresenter;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EpisodeInteractiveAnnieXWidget extends C1636530sa0 {
    public Disposable i;
    public Disposable j;
    public Disposable k;

    /* renamed from: m, reason: collision with root package name */
    public C06R3 f6621m;
    public final AObjectS169S0100000_32 g = new AObjectS169S0100000_32(this, 55);
    public final AObjectS169S0100000_32 h = new AObjectS169S0100000_32(this, 54);
    public final Function1<Integer, Unit> l = new ALambdaS916S0100000_32(this, 745);

    @Override // X.C1636530sa0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1636530sa0
    public final LiveInteractiveAnnieXHelper Ig() {
        final boolean zIsScreenPortrait = isScreenPortrait();
        final DataCenter dataCenter = this.dataCenter;
        final Context context = this.context;
        return new LiveInteractiveAnnieXHelper(zIsScreenPortrait, dataCenter, context, this) { // from class: X.07Yf
            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            public final String LJIIIZ() {
                return "episode_";
            }

            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            public final C1922307Yc LIZLLL() {
                return new EpisodeInteractivePresenter();
            }

            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            public final C1618990s7i LJII() {
                ViewModel viewModelLIZ;
                EpisodeInteractiveContext episodeInteractiveContext;
                InterfaceC1162304Zu interfaceC1162304Zu;
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null);
                if (c07jvLJIJI != null) {
                    viewModelLIZ = c07jvLJIJI.LIZ();
                } else {
                    viewModelLIZ = null;
                }
                if (!(viewModelLIZ instanceof EpisodeInteractiveContext) || (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) episodeInteractiveContext.f.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[4])) == null) {
                    return null;
                }
                return (C1618990s7i) interfaceC1162304Zu.getValue();
            }

            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            public final boolean LIZIZ() {
                EpisodeInteractiveContext episodeInteractiveContext;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
                C07JV c07jvLJIJI;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
                DataCenter dataCenter2;
                long jLongValue;
                Long lValueOf;
                Room roomLJIJI;
                boolean z;
                Room roomLJIJI2;
                IEpisodeExtraInfo episodeComponentData;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
                boolean z2 = false;
                if (FoldScreenUtils.LJFF()) {
                    C1636640saB.LIZ("canInteractiveComponentShow false, this device is fold screen");
                    return false;
                }
                InterfaceC1876707Go interfaceC1876707GoLJI = C1704906fE.LJI();
                ViewModel viewModelLIZ = null;
                if (interfaceC1876707GoLJI != null) {
                    C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.b, null);
                    if (c07jvLJIJI2 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI2.cameraId()) != null) {
                        jLongValue = interfaceC1162204ZtCameraId.getValue().longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(this.b, null);
                    if (c07jvLJIJI3 != null && (roomLJIJI2 = c07jvLJIJI3.LJIJI()) != null && (episodeComponentData = roomLJIJI2.getEpisodeComponentData()) != null) {
                        lValueOf = Long.valueOf(episodeComponentData.getDefaultCameraId());
                    } else {
                        lValueOf = null;
                    }
                    C07JV c07jvLJIJI4 = AnonymousClass0701.LJIJI(this.b, null);
                    if (c07jvLJIJI4 != null) {
                        roomLJIJI = c07jvLJIJI4.LJIJI();
                    } else {
                        roomLJIJI = null;
                    }
                    C07JV c07jvLJIJI5 = AnonymousClass0701.LJIJI(this.b, null);
                    if (c07jvLJIJI5 != null && c07jvLJIJI5.LJIJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (interfaceC1876707GoLJI.LJIIIIZZ(jLongValue, lValueOf, roomLJIJI, z)) {
                        C1636640saB.LIZ("canInteractiveComponentShow false, cuz interactive component should not show in current camera.");
                        return false;
                    }
                }
                DataCenter dataCenter3 = this.b;
                if (dataCenter3 != null && DataCenterExtensionsKt.LIZLLL(dataCenter3, true) && (dataCenter2 = this.b) != null && Intrinsics.areEqual(dataCenter2.get("match_is_public_interact_tab", (String) Boolean.TRUE), Boolean.FALSE)) {
                    C1636640saB.LIZ("canInteractiveComponentShow false, cuz matchRoom tab is not Chat");
                    return false;
                }
                DataCenter dataCenter4 = this.b;
                if (dataCenter4 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter4, true) && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null)) != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null && interfaceC1162204ZtHa.getValue().booleanValue()) {
                    C1636640saB.LIZ("canInteractiveComponentShow false, cuz matchRoom landscape MultiCameraPanelShowing true");
                    return false;
                }
                DataCenter dataCenter5 = this.b;
                if (dataCenter5 == null || !DataCenterExtensionsKt.LIZLLL(dataCenter5, true)) {
                    C1704906fE.LJIIIIZZ().LIZ();
                    if (MultiTabManagerImpl.LIZ.LJII(this.b) && Intrinsics.areEqual(C07F3.LIZLLL().LIZ.getValue(), Boolean.TRUE)) {
                        return false;
                    }
                }
                DataCenter dataCenter6 = this.b;
                if ((dataCenter6 == null || !DataCenterExtensionsKt.LIZLLL(dataCenter6, true)) && this.r) {
                    return false;
                }
                C07JV c07jvLJIJI6 = AnonymousClass0701.LJIJI(this.b, null);
                if (c07jvLJIJI6 != null) {
                    viewModelLIZ = c07jvLJIJI6.LIZ();
                }
                if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) != null && (interfaceC1162204ZtZk1 = episodeInteractiveContext.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
                    z2 = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canInteractiveComponentShow by switch:");
                sb.append(z2);
                C1636640saB.LIZ(StringBuilderCache.release(sb));
                return z2;
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0112  */
            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LJI() {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1922607Yf.LJI():java.util.Map");
            }

            @Override // com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper
            public final void LJIILLIIL(C1618990s7i interactiveInfo) {
                EpisodeInteractiveContext episodeInteractiveContext;
                InterfaceC1162304Zu interfaceC1162304Zu;
                Intrinsics.checkNotNullParameter(interactiveInfo, "interactiveInfo");
                ViewModel viewModelLIZ = null;
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null);
                if (c07jvLJIJI != null) {
                    viewModelLIZ = c07jvLJIJI.LIZ();
                }
                if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) episodeInteractiveContext.f.LIZ(episodeInteractiveContext, EpisodeInteractiveContext.j[4])) != null) {
                    interfaceC1162304Zu.setValue(interactiveInfo);
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "callback");
            }
        };
    }

    @Override // X.C1636530sa0
    public final int Jg() {
        Integer value = VSSettingKeys.VS_LIVE_INTERACTIVE_CONTAINER_SHOW_TYPE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @Override // X.C1636530sa0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        C07F3.LIZLLL().LIZ.removeObserver(this.h);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.g);
        }
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.k;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public final void th() {
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && ((Boolean) dataCenter.get("match_is_public_interact_tab", (String) Boolean.TRUE)).booleanValue() && (liveInteractiveAnnieXHelper = this.b) != null && liveInteractiveAnnieXHelper.LIZIZ()) {
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = this.b;
            if (liveInteractiveAnnieXHelper2.q == 1 && liveInteractiveAnnieXHelper2.p == 0) {
                liveInteractiveAnnieXHelper2.LJIILL(true);
            }
        }
    }

    @Override // X.C1636530sa0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        Observable<Long> observableOnValueChanged;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        Observable<Long> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH2;
        Observable<Boolean> observableOnValueChanged3;
        DataCenter dataCenter;
        Disposable disposableLJII;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLJIILL;
        Observable<Integer> observableOnValueChanged4;
        super.onLoad(objArr);
        this.f6621m = new C06R3();
        if (isScreenPortrait()) {
            C1673506aA.LIZJ().LIZJ(this.f6621m, ToolbarButton.VS_INTERACTIVE);
        } else {
            C1673506aA.LIZLLL().LIZJ(this.f6621m, ToolbarButton.VS_INTERACTIVE);
        }
        Disposable disposableSubscribe2 = null;
        if (Jg() == 1) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1162204ZtLJIILL = c07jvLJIJI.LJIILL()) != null && (observableOnValueChanged4 = interfaceC1162204ZtLJIILL.onValueChanged()) != null) {
                disposableLJII = RxUtilKt.LJII(observableOnValueChanged4, this.l);
            } else {
                disposableLJII = null;
            }
            this.i = disposableLJII;
        }
        C1704906fE.LJIIIIZZ().LIZ();
        if (MultiTabManagerImpl.LIZ.LJII(this.dataCenter)) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            if (DataCenterExtensionsKt.LIZLLL(dataCenter2, true) && (dataCenter = this.dataCenter) != null) {
                dataCenter.observe("match_is_channel_chat_or_public_interact_tab", this.g);
            }
        }
        C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI2 != null && (interfaceC1162204ZtH2 = c07jvLJIJI2.H2()) != null && (observableOnValueChanged3 = interfaceC1162204ZtH2.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 742), 340));
        } else {
            disposableSubscribe = null;
        }
        this.j = disposableSubscribe;
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        if (!DataCenterExtensionsKt.LIZLLL(dataCenter3, true)) {
            C07F3.LIZLLL().LIZ.observe(this, this.h);
        }
        C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI3 != null && (interfaceC1162204ZtCameraId = c07jvLJIJI3.cameraId()) != null && (observableOnValueChanged2 = interfaceC1162204ZtCameraId.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 743), 340));
        }
        this.f = new InterfaceC1636660saD() { // from class: X.0sa2
            @Override // X.InterfaceC1636660saD
            public final void onDegrade() {
                LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.LIZ.b;
                if (liveInteractiveAnnieXHelper != null) {
                    liveInteractiveAnnieXHelper.LJIILJJIL(false);
                    C1636640saB.LIZ("liveRefinedDegrade: set gone cuzz of auth interactiveComponent hide");
                }
                if (this.LIZ.isScreenPortrait()) {
                    C1673506aA.LIZJ().LJJIIJZLJL(ToolbarButton.VS_INTERACTIVE.extended(), this.LIZ.f6621m);
                } else {
                    C1673506aA.LIZLLL().LJJIIJZLJL(ToolbarButton.VS_INTERACTIVE.extended(), this.LIZ.f6621m);
                }
            }
        };
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter4 = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter4);
        if (c1709906g2LIZIZ != null && (interfaceC1162204ZtZk1 = c1709906g2LIZIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null) {
            disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 744), 340));
        }
        this.k = disposableSubscribe2;
    }
}
