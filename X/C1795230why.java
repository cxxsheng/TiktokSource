package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpInnerAudioState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0why, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795230why extends AbstractC1795210whw {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1795230why(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsTwinApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0whw
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
                C1795220whx c1795220whx = new C1795220whx(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1795220whx.LIZ;
                if (apiCallbackData != null) {
                    return apiCallbackData;
                }
                C1795230why c1795230why = (C1795230why) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                AudioService audioService = (AudioService) c1795230why.LIZ.getService(AudioService.class);
                Integer num = c1795220whx.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                BdpAudioResult audioState = audioService.getAudioState(num.intValue());
                if (!audioState.getSuccess()) {
                    if (audioState.getErrCode() == 3) {
                        ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(c1795230why.getApiName(), "audio not exist", 21102, 1, "D").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildAudioNotExist()");
                        return apiCallbackDataBuild;
                    }
                    return c1795230why.buildInternalError("Failed to get audio state info.");
                }
                try {
                    BdpInnerAudioState bdpInnerAudioState = (BdpInnerAudioState) audioState.getResult();
                    if (bdpInnerAudioState == null) {
                        return c1795230why.buildInternalError("Failed to get audio state info.");
                    }
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(c1795230why.LIZIZ, "audioState.currentTime ", Long.valueOf(bdpInnerAudioState.getCurrentTime()));
                    }
                    C1795240whz c1795240whz = new C1795240whz();
                    c1795240whz.LIZ.put("paused", Boolean.valueOf(bdpInnerAudioState.getPaused()));
                    c1795240whz.LIZ.put("currentTime", Long.valueOf(bdpInnerAudioState.getCurrentTime()));
                    c1795240whz.LIZ.put("duration", Long.valueOf(bdpInnerAudioState.getDuration()));
                    c1795240whz.LIZ.put("buffered", Long.valueOf(bdpInnerAudioState.getBuffered()));
                    return c1795230why.buildOkResult(c1795240whz.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.med.au.GetAudioStateApiHandler", "hapi", "java/lang/Exception", ProfileManager.VERSION);
                    return c1795230why.buildInternalError("Failed to get audio state info.");
                }
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "GetAudioStateApiHandler";
    }
}
