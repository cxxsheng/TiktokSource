package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectData;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import io.reactivex.SingleEmitter;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238031Cbu implements IEffectPlatformUploadListener<AddCustomizedEffectResponse> {
    public final /* synthetic */ SingleEmitter<Long> LIZ;
    public final /* synthetic */ long LIZIZ;

    @Override // com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener
    public final void LIZ() {
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(Object obj) {
        long effect_id;
        AddCustomizedEffectResponse response = (AddCustomizedEffectResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1G59.LIZJ(C1901220zSv.LIZIZ, "create loki voice effect success");
        SingleEmitter<Long> singleEmitter = this.LIZ;
        Intrinsics.checkNotNull(singleEmitter);
        AddCustomizedEffectData data = response.getData();
        if (data != null) {
            effect_id = data.getEffect_id();
        } else {
            effect_id = 0;
        }
        C1881880yxj.LIZIZ(singleEmitter, Long.valueOf(effect_id));
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LJFF(0, -1, this.LIZIZ, "loki_create_voice_effect", "");
    }

    public C2238031Cbu(SingleEmitter<Long> singleEmitter, long j) {
        this.LIZ = singleEmitter;
        this.LIZIZ = j;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(Object obj, ExceptionResult exception) {
        String message;
        String strValueOf;
        AddCustomizedEffectResponse addCustomizedEffectResponse = (AddCustomizedEffectResponse) obj;
        Intrinsics.checkNotNullParameter(exception, "exception");
        SingleEmitter<Long> singleEmitter = this.LIZ;
        Intrinsics.checkNotNull(singleEmitter);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        String message2 = null;
        if (addCustomizedEffectResponse != null) {
            message = addCustomizedEffectResponse.getMessage();
        } else {
            message = null;
        }
        if (loaderUtil.isNotNullOrEmpty(message)) {
            if (addCustomizedEffectResponse != null) {
                message2 = addCustomizedEffectResponse.getMessage();
            }
            strValueOf = String.valueOf(message2);
        } else {
            strValueOf = exception.LIZIZ;
            if (strValueOf == null) {
                strValueOf = "";
            }
        }
        C1881880yxj.LIZ(singleEmitter, new VoiceCloneTaskError.LokiCreateEffectError(strValueOf, exception.LIZ, this.LIZIZ));
    }
}
