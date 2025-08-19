package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GU3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GU3 implements IEffectPlatformUploadListener<AddCustomizedEffectResponse> {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ CreationData LIZLLL;

    @Override // com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener
    public final void LIZ() {
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(Object response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadAIGCCustomizedProp.upload onSuccess:customizedPropId:");
        sb.append(this.LIZ);
        sb.append(";templatePropId:");
        sb.append(this.LIZIZ);
        sb.append(";effectZipPath:");
        sb.append(this.LIZJ);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        InfiniAIStickerMobExtKt.LJIIJJI(this.LIZLLL, null, 3);
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(Object obj, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadAIGCCustomizedProp.upload onFail:errorCode:");
        sb.append(exception.LIZ);
        sb.append(";errorMsg:");
        sb.append(exception.LIZIZ);
        sb.append(";customizedPropId:");
        sb.append(this.LIZ);
        sb.append(";templatePropId:");
        sb.append(this.LIZIZ);
        sb.append(";effectZipPath:");
        sb.append(this.LIZJ);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
    }

    public C0GU3(CreationData creationData, String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = creationData;
    }
}
