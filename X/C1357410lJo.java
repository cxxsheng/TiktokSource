package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357410lJo extends AbstractC1357690lKG<Effect, C318960CVn> implements InterfaceC1357540lK1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357410lJo(final Function0<? extends C0GDR> effectPlatform) {
        new InterfaceC1357700lKH<Effect, RESULT, INFO>(effectPlatform) { // from class: X.0lKG
            public final Function0<C0GDR> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                this.LIZ = effectPlatform;
            }

            @Override // X.InterfaceC1357700lKH
            public final void LIZIZ(Effect effect, InterfaceC1357730lKK callback) {
                final Effect key = effect;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final C1358060lKr c1358060lKr = (C1358060lKr) callback;
                this.LIZ.invoke().LJJJLZIJ(key, new IEffectDownloadProgressListener() { // from class: X.0lKP
                    public long LIZ = System.currentTimeMillis();

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                        this.LIZ = System.currentTimeMillis();
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) {
                        Effect effect3 = effect2;
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<Effect, Object, Object> interfaceC1357730lKK = c1358060lKr;
                        Effect key2 = key;
                        getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        if (effect3 == null) {
                            effect3 = key2;
                        }
                        AbstractC1357690lKG<Object, Object> abstractC1357690lKG = this;
                        Effect key3 = key;
                        abstractC1357690lKG.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        interfaceC1357730lKK.LIZIZ(key2, effect3, new C318960CVn(null, null), jCurrentTimeMillis);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                        InterfaceC1357730lKK<Effect, Object, Object> interfaceC1357730lKK = c1358060lKr;
                        Effect key2 = key;
                        getClass();
                        Intrinsics.checkNotNullParameter(key2, "key");
                        Exception exception = e.getException();
                        AbstractC1357690lKG<Object, Object> abstractC1357690lKG = this;
                        Effect key3 = key;
                        abstractC1357690lKG.getClass();
                        Intrinsics.checkNotNullParameter(key3, "key");
                        interfaceC1357730lKK.LIZJ(key2, exception, new C318960CVn(Integer.valueOf(e.getErrorCode()), e.getMsg()), jCurrentTimeMillis);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                    public final void onProgress(Effect effect2, int i, long j) {
                        c1358060lKr.LIZ(i, key);
                    }
                });
            }
        };
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
    }
}
