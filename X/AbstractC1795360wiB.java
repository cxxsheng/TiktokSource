package X;

import android.util.SparseArray;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnAudioStateChangeApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0wiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1795360wiB {
    public static boolean LIZJ;
    public final SparseArray<C1795480wiN> LIZ = new SparseArray<>();
    public final BdpAppContext LIZIZ;

    public AbstractC1795360wiB(BdpAppContext bdpAppContext) {
        this.LIZIZ = bdpAppContext;
    }

    public final void LIZ(int i, String str, Map<String, Object> map) {
        try {
            OnAudioStateChangeApiInvokeParamBuilder onAudioStateChangeApiInvokeParamBuilderCreate = OnAudioStateChangeApiInvokeParamBuilder.create();
            onAudioStateChangeApiInvokeParamBuilderCreate.audioId(Integer.valueOf(i));
            onAudioStateChangeApiInvokeParamBuilderCreate.state(str);
            if (map != null) {
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    if ("errCode".equals(entry.getKey()) && (entry.getValue() instanceof Integer)) {
                        onAudioStateChangeApiInvokeParamBuilderCreate.errCode(Integer.valueOf(((Integer) entry.getValue()).intValue()));
                    } else if (BgAudioManagerClient.API_CALLBACK_ERRMSG.equals(entry.getKey()) && (entry.getValue() instanceof String)) {
                        onAudioStateChangeApiInvokeParamBuilderCreate.errMsg((String) entry.getValue());
                    }
                }
            }
            AppBrandLogger.d("tmg_AudioManager", "sendMsgState ", str);
            ((JsRuntimeService) this.LIZIZ.getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.create(((CpApiService) this.LIZIZ.getService(CpApiService.class)).getApiRuntime(), "onAudioStateChange", onAudioStateChangeApiInvokeParamBuilderCreate.build()).build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.au.aud62", "senmssta1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_AudioManager", "", e);
        }
    }
}
