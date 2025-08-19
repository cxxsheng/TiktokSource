package X;

import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GDJ implements IEffectPlatformBaseListener<InfoStickerListResponse> {
    public final /* synthetic */ SingleEmitter<C0D8K<InfoStickerListModel>> LIZ;

    public C0GDJ(SingleEmitter<C0D8K<InfoStickerListModel>> singleEmitter) {
        this.LIZ = singleEmitter;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
        InfoStickerListResponse response = infoStickerListResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.onSuccess(C0D8L.LIZ(response.getData()));
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ.tryOnError(C413780G4f.LJIIIIZZ(ListenerAdaptExtKt.toOldExceptionResult(exception)));
    }
}
