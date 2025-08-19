package X;

import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357420lJp extends AbstractC1357670lKE<String, C318960CVn> implements InterfaceC1357530lK0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357420lJp(final Function0<? extends C0GDR> effectPlatform) {
        new InterfaceC1357700lKH<InfoStickerEffect, RESULT, INFO>(effectPlatform) { // from class: X.0lKE
            public final Function0<C0GDR> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
            }

            @Override // X.InterfaceC1357700lKH
            public final void LIZIZ(InfoStickerEffect infoStickerEffect, InterfaceC1357730lKK callback) {
                final InfoStickerEffect key = infoStickerEffect;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final C1357720lKJ c1357720lKJ = (C1357720lKJ) callback;
                this.LIZ.invoke().LJJJJ(new InterfaceC1379040lsh() { // from class: X.0lKO
                    public final long LIZ = System.currentTimeMillis();

                    @Override // X.InterfaceC1379040lsh
                    public final void onProgress(int i) {
                        c1357720lKJ.LIZ(i, key);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(InfoStickerEffect response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<InfoStickerEffect, Object, Object> interfaceC1357730lKK = c1357720lKJ;
                        InfoStickerEffect key2 = key;
                        getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        AbstractC1357670lKE<Object, Object> abstractC1357670lKE = this;
                        InfoStickerEffect key3 = key;
                        abstractC1357670lKE.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        interfaceC1357730lKK.LIZIZ(key2, null, new C318960CVn(null, null), jCurrentTimeMillis);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(InfoStickerEffect infoStickerEffect2, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<InfoStickerEffect, Object, Object> interfaceC1357730lKK = c1357720lKJ;
                        InfoStickerEffect key2 = key;
                        AbstractC1357670lKE<Object, Object> abstractC1357670lKE = this;
                        com.ss.android.ugc.effectmanager.common.task.ExceptionResult e = ListenerAdaptExtKt.toOldExceptionResult(exception);
                        abstractC1357670lKE.getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        Intrinsics.checkNotNullParameter(e, "e");
                        Exception exception2 = e.getException();
                        AbstractC1357670lKE<Object, Object> abstractC1357670lKE2 = this;
                        InfoStickerEffect key3 = key;
                        com.ss.android.ugc.effectmanager.common.task.ExceptionResult e2 = ListenerAdaptExtKt.toOldExceptionResult(exception);
                        abstractC1357670lKE2.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        Intrinsics.checkNotNullParameter(e2, "e");
                        interfaceC1357730lKK.LIZJ(key2, exception2, new C318960CVn(Integer.valueOf(e2.getErrorCode()), e2.getMsg()), jCurrentTimeMillis);
                    }
                }, key);
            }
        };
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
    }
}
