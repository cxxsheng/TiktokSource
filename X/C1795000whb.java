package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.media.StreamAudioService;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0whb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795000whb extends AbstractC1795020whd implements InterfaceC1795250wi0 {
    @Override // X.InterfaceC1795250wi0
    public final void onSucceed() {
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1795000whb(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0whd
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                byte[] dataFromArrayBuffer;
                C1795010whc c1795010whc = new C1795010whc(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1795010whc.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C1795000whb c1795000whb = (C1795000whb) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                StreamAudioService streamAudioService = (StreamAudioService) c1795000whb.LIZ.getService(StreamAudioService.class);
                String str = c1795010whc.LIZJ;
                int iHashCode = str.hashCode();
                if (iHashCode != 3443508) {
                    if (iHashCode != 49803519) {
                        if (iHashCode == 106440182 && str.equals("pause")) {
                            Integer num = c1795010whc.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                            streamAudioService.operateAudio(num.intValue(), "pause", c1795000whb, new Object[0]);
                            return;
                        }
                    } else if (str.equals("addAudioData")) {
                        Integer num2 = c1795010whc.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.audioId");
                        int iIntValue = num2.intValue();
                        Object[] objArr = new Object[1];
                        JSONArray jSONArray = c1795010whc.LIZLLL;
                        if (jSONArray != null) {
                            dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
                        } else {
                            dataFromArrayBuffer = null;
                        }
                        objArr[0] = dataFromArrayBuffer;
                        streamAudioService.operateAudio(iIntValue, "addAudioData", c1795000whb, objArr);
                        return;
                    }
                } else if (str.equals("play")) {
                    Integer num3 = c1795010whc.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(num3, "paramParser.audioId");
                    streamAudioService.operateAudio(num3.intValue(), "play", c1795000whb, new Object[0]);
                    return;
                }
                c1795000whb.callbackInternalError("unknown command");
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.InterfaceC1795250wi0
    public final void onFailed(int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                callbackUnknownError(getApiName());
                                return;
                            } else {
                                callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("total audio data buffer limit exceeded %s", extraMsg), 21103, 4, "D").build());
                                return;
                            }
                        }
                        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("audio data size limit exceeded %s", extraMsg), 21102, 3, "D").build());
                        return;
                    }
                    callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "audioData"));
                    return;
                }
                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "operation not success", 2110, 2, "F").build());
                return;
            }
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "audio does not exist", 21100, 1, "D").build());
            return;
        }
        callbackInternalError(extraMsg);
    }
}
