package X;

import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357440lJr extends AbstractC1357680lKF<String, Unit> implements InterfaceC1357560lK3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357440lJr(final Function0<? extends C0GDR> effectPlatform) {
        new InterfaceC1357700lKH<InfoStickerEffect, RESULT, INFO>(effectPlatform) { // from class: X.0lKF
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
                final C1357750lKM c1357750lKM = (C1357750lKM) callback;
                this.LIZ.invoke().LJJJJ(new InterfaceC1379040lsh() { // from class: X.0lKN
                    public final long LIZ = System.currentTimeMillis();

                    @Override // X.InterfaceC1379040lsh
                    public final void onProgress(int i) {
                        c1357750lKM.LIZ(i, key);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(InfoStickerEffect response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<InfoStickerEffect, Object, Object> interfaceC1357730lKK = c1357750lKM;
                        InfoStickerEffect key2 = key;
                        getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        AbstractC1357680lKF<Object, Object> abstractC1357680lKF = this;
                        InfoStickerEffect key3 = key;
                        abstractC1357680lKF.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        interfaceC1357730lKK.LIZIZ(key2, null, Unit.INSTANCE, jCurrentTimeMillis);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(InfoStickerEffect infoStickerEffect2, ExceptionResult exception) {
                        Exception exception2;
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<InfoStickerEffect, Object, Object> interfaceC1357730lKK = c1357750lKM;
                        InfoStickerEffect key2 = key;
                        AbstractC1357680lKF<Object, Object> abstractC1357680lKF = this;
                        com.ss.android.ugc.effectmanager.common.task.ExceptionResult oldExceptionResult = ListenerAdaptExtKt.toOldExceptionResult(exception);
                        abstractC1357680lKF.getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        if (oldExceptionResult != null) {
                            exception2 = oldExceptionResult.getException();
                        } else {
                            exception2 = null;
                        }
                        AbstractC1357680lKF<Object, Object> abstractC1357680lKF2 = this;
                        InfoStickerEffect key3 = key;
                        ListenerAdaptExtKt.toOldExceptionResult(exception);
                        abstractC1357680lKF2.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        interfaceC1357730lKK.LIZJ(key2, exception2, Unit.INSTANCE, jCurrentTimeMillis);
                    }
                }, key);
            }
        };
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
    }
}
