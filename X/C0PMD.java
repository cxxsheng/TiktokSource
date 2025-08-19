package X;

import Y.ACListenerS531S0100000_2;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.ui.ConnectDeviceInfoDialog;
import com.bytedance.android.live.broadcast.liveprocast.ui.DualDeviceConnectDialog;
import com.bytedance.android.live.broadcast.liveprocast.ui.DualDeviceSelectConnectTypeDialog;
import com.bytedance.android.live.broadcast.liveprocast.ui.GameConnectDeviceInfoDialog;
import com.bytedance.android.live.broadcast.liveprocast.ui.LiveProDualDeviceStatusWidget;
import com.bytedance.android.live.broadcast.liveprocast.ui.LiveProMultiDeviceStatusWidget;
import com.bytedance.android.live.broadcast.liveprocast.ui.MultiDeviceConnectDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMD implements InterfaceC647480PLb {
    public final List<String> a = CollectionsKt__CollectionsKt.mutableListOf("restart", "reverse");

    @Override // X.InterfaceC647480PLb
    public final boolean LJJIJIIJIL() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OpY
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.InterfaceC647480PLb
    public final void y0(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        new DualDeviceSelectConnectTypeDialog().show(fragmentManager, "PreviewDualDeviceToolbarItem_DualDeviceSelectConnectTypeDialog");
    }

    @Override // X.InterfaceC647480PLb
    public final InterfaceC647670PLu LLLF(String liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if ("game".equals(liveMode)) {
            CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
            return C0PLU.LIZIZ(liveMode);
        }
        CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList2 = LiveProByteSinkManager.LJIIIIZZ;
        return C0PLS.LIZIZ(liveMode);
    }

    @Override // X.InterfaceC647480PLb
    public final C067E LLLILZLLLI(String liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if ("game".equals(liveMode)) {
            return new C067E<C1567205y7>() { // from class: X.06Ga
                @Override // X.C06LK
                public final boolean loadAsync() {
                    return true;
                }

                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return LiveProMultiDeviceStatusWidget.class;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_2;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
                public final double anchorPriority(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return 0.1d;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    C1567205y7 layerContext2 = (C1567205y7) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    if (C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.SCREEN_RECORD) {
                        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
                        if (C0PLU.LIZ()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    layerContext2.getElementList().getClass();
                    return MiddlewareBaseLayerContext.MiddlewareElements.LLZ;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    boolean z;
                    float f;
                    C1567205y7 layerContext2 = (C1567205y7) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ALogger.i("LiveProMultiDeviceStatusWidgetDescriptor", "generateConstraint");
                    DataCenter dataCenter = layerContext2.getDataCenter();
                    boolean z2 = true;
                    if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && C1797806uD.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!C06AF.LIZ(layerContext2) || C1797806uD.LIZ() || (C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.VIDEO && C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.SCREEN_RECORD && C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.MEDIA)) {
                        z2 = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canLoad: ");
                    sb.append(z);
                    sb.append(", ");
                    sb.append(z2);
                    ALogger.i("LiveProMultiDeviceStatusWidgetDescriptor", StringBuilderCache.release(sb));
                    if (!z && z2) {
                        f = 90.0f;
                    } else {
                        f = 0.0f;
                    }
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                    elementConstraint.LJ(side, side, f);
                    elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                    if (z) {
                        elementConstraint.LJIIIIZZ(layerContext2.getElementList().getAnchorStatusPanelEntrance(), AFLambdaS355S0000000_3.get$arr$(7));
                    }
                    return elementConstraint;
                }
            };
        }
        return new C067E<C1567205y7>() { // from class: X.06GY
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LiveProDualDeviceStatusWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLZ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                InterfaceC647480PLb interfaceC647480PLb;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                DataCenter dataCenter = layerContext2.getDataCenter();
                if (dataCenter == null || (interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class)) == null || interfaceC647480PLb.LLLF(UGCMonitor.TYPE_VIDEO) == null) {
                    return false;
                }
                CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList = LiveProByteSinkManager.LJIIIIZZ;
                if (!C0PLS.LIZ() || !DataCenterExtensionsKt.isAnchor(dataCenter, false) || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.VIDEO) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                boolean z;
                float f;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ALogger.i("LiveProDualDeviceStatusWidgetDescriptor", "generateConstraint");
                DataCenter dataCenter = layerContext2.getDataCenter();
                boolean z2 = true;
                if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && C1797806uD.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!C06AF.LIZ(layerContext2) || C1797806uD.LIZ() || (C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.VIDEO && C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.SCREEN_RECORD && C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.MEDIA)) {
                    z2 = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canLoad: ");
                sb.append(z);
                sb.append(", ");
                sb.append(z2);
                ALogger.i("LiveProDualDeviceStatusWidgetDescriptor", StringBuilderCache.release(sb));
                if (!z && z2) {
                    f = 90.0f;
                } else {
                    f = 0.0f;
                }
                ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side, side, f);
                elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                if (z) {
                    elementConstraint.LJIIIIZZ(layerContext2.getElementList().getAnchorStatusPanelEntrance(), AFLambdaS355S0000000_3.get$arr$(6));
                }
                return elementConstraint;
            }
        };
    }

    @Override // X.InterfaceC647480PLb
    public final boolean LJJIIJ(String str) {
        Object objCreateFailure;
        if (str.length() == 0) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveDualDeviceService", "needDisableAbility", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (this.a.contains(str)) {
            return true;
        }
        List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.01jR
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        if (value != null) {
            if (value.isEmpty()) {
                return false;
            }
            if (value.contains(str)) {
                return true;
            }
            objCreateFailure = Unit.INSTANCE;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return false;
    }

    @Override // X.InterfaceC647480PLb
    public final void LLLFZ(FragmentManager fragmentManager, String str, String scene) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ("douyin_camera".equals(scene)) {
            new DualDeviceConnectDialog(null).show(fragmentManager, str);
        } else {
            if (!"douyin_screencast".equals(scene)) {
                return;
            }
            new MultiDeviceConnectDialog(null).show(fragmentManager, str);
        }
    }

    @Override // X.InterfaceC647480PLb
    public final void LLL(FragmentManager fragmentManager, String str, C647710PLy connectDeviceInfo, String scene) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(connectDeviceInfo, "connectDeviceInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ("douyin_camera".equals(scene)) {
            new ConnectDeviceInfoDialog(connectDeviceInfo).show(fragmentManager, str);
        } else {
            if (!"douyin_screencast".equals(scene)) {
                return;
            }
            new GameConnectDeviceInfoDialog(connectDeviceInfo).show(fragmentManager, str);
        }
    }

    @Override // X.InterfaceC647480PLb
    public final void LLIIZ(Context context, String leftButton, String content, Function0 leftButtonOnClick, Function0 rightButtonOnClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(leftButton, "leftButton");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(leftButtonOnClick, "leftButtonOnClick");
        Intrinsics.checkNotNullParameter(rightButtonOnClick, "rightButtonOnClick");
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZJ = "连接已断开";
        c297850BfA.LIZLLL = content;
        c297850BfA.LJIIJ = true;
        c297850BfA.LJIIJJI = false;
        builder.LIZJ(0, "重新连接", new ACListenerS531S0100000_2(rightButtonOnClick, 5));
        builder.LIZLLL(0, true);
        builder.LIZJ(1, leftButton, new ACListenerS531S0100000_2(leftButtonOnClick, 6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.LIZ());
    }
}
