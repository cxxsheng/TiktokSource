package X;

import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412910G0w implements IEffectPlatformBaseListener<Boolean> {
    public final /* synthetic */ C0GDR LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ IEffectPlatformBaseListener<QueryInfoStickerResponse> LIZJ;

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(Boolean bool) {
        if (bool.booleanValue()) {
            this.LIZ.LJJJLL(this.LIZIZ, 0, 0, null, this.LIZJ);
        } else {
            this.LIZ.LJJJJZI(this.LIZIZ, 0, 0, null, this.LIZJ);
        }
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(Boolean bool, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        final C0GDR c0gdr = this.LIZ;
        final String str = this.LIZIZ;
        final IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener = this.LIZJ;
        c0gdr.LJJJJZI(str, 0, 0, null, new IEffectPlatformBaseListener<QueryInfoStickerResponse>() { // from class: X.0G0v
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(QueryInfoStickerResponse queryInfoStickerResponse) {
                List<InfoStickerEffect> effects;
                QueryInfoStickerResponse response = queryInfoStickerResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                QueryInfoStickerListModel data = response.getData();
                if (data != null && (effects = data.getEffects()) != null && !effects.isEmpty()) {
                    iEffectPlatformBaseListener.onSuccess(response);
                } else {
                    c0gdr.LJJJLL(str, 0, 0, null, iEffectPlatformBaseListener);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(QueryInfoStickerResponse queryInfoStickerResponse, ExceptionResult exception2) {
                Intrinsics.checkNotNullParameter(exception2, "exception");
                c0gdr.LJJJLL(str, 0, 0, null, iEffectPlatformBaseListener);
            }
        });
    }

    public C412910G0w(C0GDR c0gdr, C412920G0x c412920G0x, String str) {
        this.LIZ = c0gdr;
        this.LIZIZ = str;
        this.LIZJ = c412920G0x;
    }
}
