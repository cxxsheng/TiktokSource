package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1760206o9;
import X.AbstractC1760306oA;
import X.C04W5;
import X.C07IN;
import X.C1598210raC;
import X.C1598800rb9;
import X.C1601230rf4;
import X.C1602320rgp;
import X.C1603180riD;
import X.C1607310ros;
import X.C1760706oE;
import X.InterfaceC1092620eQj;
import X.InterfaceC1599400rc7;
import X.InterfaceC1674906aO;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.barrage.setting.LandscapeBarrageSettingDialog;
import com.bytedance.android.livesdk.interactivity.barrage.setting.vs.VSLiveLandscapeBarrageSettingDialog;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalManagerServiceWidget;
import com.bytedance.android.livesdk.interactivity.barrage.widget.VSLandscapeCarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.LandscapeZDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.PortraitZDanmakuWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class BarrageService implements IBarrageService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Class<? extends Widget> provideCarnivalManagerWidget() {
        return CarnivalManagerServiceWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public InterfaceC1092620eQj provideILivePreviewBarrageService() {
        return new InterfaceC1092620eQj() { // from class: X.0rgn
            @Override // X.InterfaceC1092620eQj
            public final boolean LIZJ() {
                PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
                return SimpleSettingManager.LIZIZ().LJFF();
            }

            @Override // X.InterfaceC1092620eQj
            public final void LIZIZ(ChangeSettingSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                PluginProperty<Integer> pluginProperty = SimpleSettingManager.LIZ;
                C1602310rgo c1602310rgoLIZIZ = SimpleSettingManager.LIZIZ();
                c1602310rgoLIZIZ.LJII(true);
                SimpleSettingManager.LJ(c1602310rgoLIZIZ, source);
                RxBus.LIZJ().LIZ(C1602370rgu.LIZ);
            }

            @Override // X.InterfaceC1092620eQj
            public final void LIZ(Context context, C04W5 params) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                IBarrageService iBarrageService = (IBarrageService) ServiceManager.getService(IBarrageService.class);
                if (iBarrageService != null) {
                    iBarrageService.openPortraitSimpleBarrageSettingDialog(context, params);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Class<? extends AbsMergeWidget> providePortraitSimpleBarrageWidgetClass() {
        return PortraitSimpleZDanmakuWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public InterfaceC1599400rc7 createBarrageContext() {
        return new BarrageWidgetContext();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public AbstractC1760206o9<C1607310ros, Object> createShowCarnivalRedPacketEggMethod() {
        return new C1601230rf4();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public AbstractC1760306oA<C07IN, Object> createShowCarnivalTrayContentMethod() {
        return new C1760706oE();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Widget provideChatCarnivalWidget() {
        return new CarnivalDanmakuWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Widget provideLandscapeBarrageWidget() {
        return new LandscapeZDanmakuWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Widget provideLandscapeCarnivalWidget() {
        return new VSLandscapeCarnivalDanmakuWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public Widget providePortraitBarrageWidget() {
        return new PortraitZDanmakuWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public AbsMergeWidget providePortraitSimpleBarrageWidget() {
        return new PortraitSimpleZDanmakuWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public void addBarrageToScreen(C1598800rb9 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RxBus.LIZJ().LIZ(new C1598210raC(msg));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public void openPortraitSimpleBarrageSettingDialog(Context context, C04W5 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        SimpleZDanmakuSettingDialogFragment.Companion.getClass();
        C1602320rgp.LIZ(context, params);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public InterfaceC1674906aO showLandscapeBarrageSettingDialog(Context context, DataCenter dataCenter, HashMap<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        return LandscapeBarrageSettingDialog.open(dataCenter, context, extraParams);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBarrageService
    public void showVSLandscapeBarrageSettingDialog(Context context, DataCenter dataCenter, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        VSLiveLandscapeBarrageSettingDialog.Companion.getClass();
        C1603180riD.LIZ(context, dataCenter, str);
    }
}
