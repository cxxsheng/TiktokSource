package com.byted.mgl.merge.ext.engine.krypton.effect;

import X.C485420Iu1;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.lynx.canvas.KryptonEffectConfigService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonEffectConfigServiceImpl extends KryptonEffectConfigService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public static final class Companion {
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String appID() {
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId == null) {
            return "";
        }
        return appId;
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String accessKey() {
        this.appContext.getApplicationContext();
        String strLJIIIZ = C485420Iu1.LJIIIZ(null, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_EFFECT_ACCESS_KEY);
        if (strLJIIIZ == null) {
            return "68d32050064f11e891efe7cc07299bc5";
        }
        return strLJIIIZ;
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String effectHost() {
        this.appContext.getApplicationContext();
        String strLJIIIZ = C485420Iu1.LJIIIZ(null, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_EFFECT_HOST);
        if (strLJIIIZ == null) {
            return "https://effect.snssdk.com/";
        }
        return strLJIIIZ;
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String effectResourcePath() {
        this.appContext.getApplicationContext();
        String strLJIIIZ = C485420Iu1.LJIIIZ(null, GameSettings.MG_ENGINE_CONFIG, GameSettings.MgEngineConfig.KRYPTON_EFFECT_FACE_RESOURCE_URL);
        if (strLJIIIZ == null) {
            return "https://lf3-developer.bytemastatic.com/obj/developer/misc/EffectFaceResource.zip";
        }
        return strLJIIIZ;
    }

    public LynxKryptonEffectConfigServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
