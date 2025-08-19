package X;

import Y.AObjectS138S0000000_48;
import android.app.Activity;
import android.app.Application;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.core.TechType;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809890x5c implements IMglHostAppService {
    public final JSONObject a;

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final JSONObject getSpecialConfig() {
        return this.a;
    }

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final Activity getHostActivity() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final boolean isFoldDevice() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final Application getHostApplication() {
        return (Application) AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final BdpHostInfo getHostInfo() {
        return (BdpHostInfo) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(0));
    }

    public C1809890x5c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.a = jSONObject;
        try {
            jSONObject.put("host.privacy.token.media", "bpea-mgl_media_com").put("host.privacy.token.audio", "bpea-mgl_audio_com").put("host.privacy.token.camera", "bpea-mgl_camera_com").put("host.privacy.token.clipboard", "bpea-mgl_clip_com").put("host.privacy.token.device", "bpea-mgl_dev_com").put("host.privacy.token.location", "bpea-mgl_loc_com").put("host.privacy.token.location_aweme", "bpea-minigame_continue_loacte").put("host.privacy.token.location.cache", "bpea-minigame_get_location").put("host.privacy.token.permit", "bpea-mgl_permit_com").put("host.privacy.token.installer", "bpea-mgl_inst_com").put("host.privacy.token.storage", "bpea-mgl_storage_com");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.inf7.bdp106", "<i", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.byted.mgl.merge.service.api.host.IMglHostAppService
    public final String getMglPluginPkg(TechType techType) {
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_GAME;
        miniAppPluginSelector.getClass();
        return MiniAppPluginSelector.LIZ(bizType).LIZJ();
    }
}
