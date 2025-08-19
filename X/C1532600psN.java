package X;

import android.app.Application;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.lynx.init.LynxKitBase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kit.nglynx.image.LynxFrescoImageConfig;
import com.bytedance.lynx.service.LynxServiceInitializer;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.canvas.LynxHeliumCanvas;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.impl.LynxServiceImpl;
import m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider;

/* renamed from: X.0psN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532600psN {
    public static final LynxConfig LIZ(Application app2) {
        FontMode fontMode;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(app2, "app");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        Float fValueOf2 = null;
        if (iLargeFontModeServiceLIZ != null) {
            fontMode = iLargeFontModeServiceLIZ.getFontMode();
        } else {
            fontMode = null;
        }
        LynxConfig.Builder builder = new LynxConfig.Builder(app2);
        builder.LIZ(new C1148290fsW());
        builder.lynxCanvasConfig(new C1792760wdz(app2));
        builder.lynxImageConfig(new LynxFrescoImageConfig(app2));
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0aXu
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxHeliumCanvas(lynxContext);
            }
        });
        listMutableListOf.addAll(LynxBehaviorProvider.LIZ(null));
        builder.getClass();
        ((ArrayList) builder.LIZLLL).addAll(listMutableListOf);
        builder.setOuterDevtoolControl(false);
        builder.setDebug(false);
        builder.setCheckPropsSetter(false);
        if (fontMode != null) {
            fValueOf = Float.valueOf(fontMode.getFontScale());
        } else {
            fValueOf = null;
        }
        builder.setFontScale(fValueOf);
        if (fontMode != null) {
            fValueOf2 = Float.valueOf(fontMode.getViewZoom());
        }
        builder.getClass();
        LynxKitBase.INSTANCE.getClass();
        LynxKitBase.LJ = fValueOf2;
        return builder.build();
    }

    public static final void LIZIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AnnieX.INSTANCE.getClass();
        if (!AnnieX.LIZLLL() || !ProcessUtils.isMainProcess(application) || !LynxServiceImpl.LIZIZ.compareAndSet(false, true)) {
            return;
        }
        ALog.i("LynxServiceImpl", "init Lynx service in host");
        LynxServiceConfig.Builder builder = new LynxServiceConfig.Builder(application);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String appId = String.valueOf(appContextManager.getAppId());
        Intrinsics.checkNotNullParameter(appId, "appId");
        builder.LJ = appId;
        String appVersion = appContextManager.getVersionName();
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        builder.LJFF = appVersion;
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        builder.LIZIZ(serverDeviceId);
        builder.LIZLLL = "CN";
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        String str = C1532120prb.LIZ;
        builder.LIZIZ = "gecko.zijieapi.com";
        Intrinsics.checkNotNullExpressionValue(c1532150pre.LIZ(), "getGeckoAccessKey(...)");
        builder.LIZJ = "offlineX";
        builder.LJIIIZ = "https://mon.zijieapi.com";
        String channel = appContextManager.getChannel();
        Intrinsics.checkNotNullParameter(channel, "channel");
        builder.LJI = channel;
        String updateVersionCode = String.valueOf(appContextManager.getUpdateVersionCode());
        Intrinsics.checkNotNullParameter(updateVersionCode, "updateVersionCode");
        builder.LJII = updateVersionCode;
        builder.LJIIJJI = "https://is.snssdk.com/service/settings/v3/";
        LynxServiceInitializer.INSTANCE.initialize(builder.LIZ());
    }
}
