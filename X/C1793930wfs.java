package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793930wfs extends AbstractC1793920wfr implements BackgroundAudioService.ResultLessCallback {
    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
    public final void onSucceed() {
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1793930wfs(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0wfr
            public final BdpAppContext LIZ;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C1793910wfq c1793910wfq = new C1793910wfq(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1793910wfq.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                }
                C1793930wfs c1793930wfs = (C1793930wfs) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                BackgroundAudioService backgroundAudioService = (BackgroundAudioService) c1793930wfs.LIZ.getService(BackgroundAudioService.class);
                String str = c1793910wfq.LIZIZ;
                switch (str.hashCode()) {
                    case 3443508:
                        if (str.equals("play")) {
                            backgroundAudioService.operateBackgroundAudio(BackgroundAudioService.Companion.getCOMMAND_PLAY(), c1793930wfs, new Object[0]);
                            break;
                        }
                        break;
                    case 3526264:
                        if (str.equals("seek")) {
                            backgroundAudioService.operateBackgroundAudio(BackgroundAudioService.Companion.getCOMMAND_SEEK(), c1793930wfs, c1793910wfq.LIZJ);
                            break;
                        }
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            backgroundAudioService.operateBackgroundAudio(BackgroundAudioService.Companion.getCOMMAND_STOP(), c1793930wfs, new Object[0]);
                            break;
                        }
                        break;
                    case 106440182:
                        if (str.equals("pause")) {
                            backgroundAudioService.operateBackgroundAudio(BackgroundAudioService.Companion.getCOMMAND_PAUSE(), c1793930wfs, new Object[0]);
                            break;
                        }
                        break;
                }
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
    public final void onFailed(int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        BackgroundAudioService.Companion companion = BackgroundAudioService.Companion;
        if (i == companion.getCAUSE_UNKNOWN_COMMAND()) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Unknown command", 20000, 99, "D").build());
            return;
        }
        if (i == companion.getCAUSE_INTERNAL_ERROR()) {
            callbackInternalError(extraMsg);
        } else if (i == companion.getCAUSE_DEVELOPER_ERROR()) {
            callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), extraMsg, 21203, 4, "D").build());
        } else {
            callbackUnknownError("operateBackgroundAudio");
        }
    }
}
