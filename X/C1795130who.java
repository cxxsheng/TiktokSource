package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0who, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795130who extends AbstractC1795120whn implements AudioService.ResultLessCallback {
    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
    public final void onSucceed() {
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1795130who(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0whn
            public final BdpAppContext LIZ;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C1795110whm c1795110whm = new C1795110whm(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1795110whm.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C1795130who c1795130who = (C1795130who) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                AudioService audioService = (AudioService) c1795130who.LIZ.getService(AudioService.class);
                String str = c1795110whm.LIZJ;
                switch (str.hashCode()) {
                    case 3443508:
                        if (str.equals("play")) {
                            Integer num = c1795110whm.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(num, "paramParser.audioId");
                            audioService.operateAudio(num.intValue(), AudioService.Companion.getCOMMAND_PLAY(), c1795130who, new Object[0]);
                            return;
                        }
                        break;
                    case 3526264:
                        if (str.equals("seek")) {
                            Integer num2 = c1795110whm.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.audioId");
                            audioService.operateAudio(num2.intValue(), AudioService.Companion.getCOMMAND_SEEK(), c1795130who, c1795110whm.LIZLLL);
                            return;
                        }
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            Integer num3 = c1795110whm.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(num3, "paramParser.audioId");
                            audioService.operateAudio(num3.intValue(), AudioService.Companion.getCOMMAND_STOP(), c1795130who, new Object[0]);
                            return;
                        }
                        break;
                    case 106440182:
                        if (str.equals("pause")) {
                            Integer num4 = c1795110whm.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(num4, "paramParser.audioId");
                            audioService.operateAudio(num4.intValue(), AudioService.Companion.getCOMMAND_PAUSE(), c1795130who, new Object[0]);
                            return;
                        }
                        break;
                }
                c1795130who.callbackInternalError("unknown command");
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService.ResultLessCallback
    public final void onFailed(int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        AudioService.Companion companion = AudioService.Companion;
        if (i == companion.getCAUSE_INTERNAL_ERROR()) {
            callbackInternalError(extraMsg);
            return;
        }
        if (i == companion.getCAUSE_UNKNOWN_COMMAND()) {
            callbackInternalError("unknown command");
            return;
        }
        if (i == 4) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "operation not success", 2110, 2, "F").build());
        } else if (i == 3) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "audio does not exist", 21100, 1, "D").build());
        } else {
            callbackUnknownError("operateAudio");
        }
    }
}
