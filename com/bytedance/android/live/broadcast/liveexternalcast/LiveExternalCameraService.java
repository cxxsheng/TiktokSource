package com.bytedance.android.live.broadcast.liveexternalcast;

import X.C067E;
import X.C06K6;
import X.C06KB;
import X.C0PLK;
import X.C0PLN;
import X.C0PLR;
import X.C0PLW;
import X.C1567205y7;
import X.C297850BfA;
import Y.ACListenerS531S0100000_2;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveExternalCameraService implements C0PLK {
    public C0PLR a = new C0PLR(0);
    public final String b = "1028060930";

    @Override // X.C0PLK
    public final C0PLR LJJJLIIL() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06K6] */
    @Override // X.C0PLK
    public final C06K6 Q0() {
        return new C067E<C1567205y7>() { // from class: X.06K6
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C0PLL.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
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
                return MiddlewareBaseLayerContext.MiddlewareElements.LLZIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                InterfaceC312150C5i interfaceC312150C5i;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                DataCenter dataCenter = layerContext2.getDataCenter();
                if (dataCenter == null || (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) == null || !interfaceC312150C5i.isConnected()) {
                    return false;
                }
                int i = LiveExternalByteSinkManager.LJIILL;
                boolean zLIZLLL = C06KB.LIZ.getValue().LIZLLL();
                boolean zLIZ = NewStartLiveFragmentConfig.LIZ(null);
                if (!zLIZLLL || !zLIZ || !DataCenterExtensionsKt.isAnchor(dataCenter, false) || C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.VIDEO) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // X.C0PLK
    public final LiveExternalByteSinkManager W() {
        int i = LiveExternalByteSinkManager.LJIILL;
        return C0PLN.LIZ();
    }

    @Override // X.C0PLK
    public final void LLJ(C0PLR cameraConnectConfig) {
        Intrinsics.checkNotNullParameter(cameraConnectConfig, "cameraConnectConfig");
        this.a = cameraConnectConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r10, android.content.Intent r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.content.pm.PackageManager r7 = r10.getPackageManager()
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            r3 = 1
            r2 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L65
            r0 = 2
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r8[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r0 != 0) goto L65
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r10.<init>(r1, r0)
            r0 = 2025071442(0x78b42352, float:2.9229057E34)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r5 = "android/content/pm/PackageManager"
            java.lang.String r6 = "queryIntentActivities"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L59:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        L65:
            java.util.List r0 = r7.queryIntentActivities(r11, r2)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalCameraService.LIZIZ(android.content.Context, android.content.Intent):boolean");
    }

    @Override // X.C0PLK
    public final void M0(Context context, Function0 leftButtonOnClick, Function0 rightButtonOnClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(leftButtonOnClick, "leftButtonOnClick");
        Intrinsics.checkNotNullParameter(rightButtonOnClick, "rightButtonOnClick");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CameraDisconnectDialog(context, "取消", "重新连接", leftButtonOnClick, rightButtonOnClick));
    }

    @Override // X.C0PLK
    public final void LJLIL(Context context, Function0 firstButtonOnClick, Function0 secondButtonOnClick, Function0 thirdButtonOnClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(firstButtonOnClick, "firstButtonOnClick");
        Intrinsics.checkNotNullParameter(secondButtonOnClick, "secondButtonOnClick");
        Intrinsics.checkNotNullParameter(thirdButtonOnClick, "thirdButtonOnClick");
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 11);
        builder.LIZ.LIZJ = "相机设备已断开";
        builder.LJ(16.0f);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZLLL = "建议检查并重新连接设备";
        c297850BfA.LJIIJ = true;
        c297850BfA.LJIIJJI = false;
        builder.LIZJ(2, "重新连接", new ACListenerS531S0100000_2(firstButtonOnClick, 2));
        builder.LIZLLL(2, true);
        builder.LIZJ(3, "切换手机摄像头", new ACListenerS531S0100000_2(secondButtonOnClick, 3));
        builder.LIZJ(4, "结束直播", new ACListenerS531S0100000_2(thirdButtonOnClick, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.LIZ());
    }

    @Override // X.C0PLK
    public final void LLLIIIL(final Context context, final String str, final String str2, final Function1<? super Boolean, Unit> function1) {
        C0PLW liveByteCastSinkService;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str2 != null && str2.length() != 0) {
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService.G(new Function2<String, String, Unit>() { // from class: com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalCameraService$connectExternalCamera$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0140  */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r22, java.lang.String r23) throws java.io.UnsupportedEncodingException {
                        /*
                            Method dump skipped, instructions count: 360
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalCameraService$connectExternalCamera$1$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
                String strLIZIZ = C06KB.LIZ.getValue().LIZIZ();
                if (strLIZIZ != null) {
                    try {
                        string = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(strLIZIZ).get(str2).toString();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.liveexternalcast.LiveExternalCameraService", "connectExternalCamera", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (string == null) {
                        string = "";
                    }
                } else {
                    string = "";
                }
                liveByteCastSinkService.LLJZ("external_camera", string, false);
                return;
            }
            return;
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
