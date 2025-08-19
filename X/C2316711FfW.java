package X;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.WriteUpdateTagTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316711FfW {
    public final EffectConfig LIZ;
    public final C2317631Fh0<C2316701FfV<String, String>> LIZIZ;

    public C2316711FfW(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = effectConfig;
        this.LIZIZ = new C2317631Fh0<>(null);
    }

    public final void LIZ(String str, String str2, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        if (this.LIZIZ.LIZ == null && iEffectPlatformBaseListener != null) {
            iEffectPlatformBaseListener.onSuccess(Boolean.TRUE);
        }
        C2316701FfV<String, String> c2316701FfV = this.LIZIZ.LIZ;
        if (c2316701FfV == null) {
            return;
        }
        if (c2316701FfV.containsKey(str)) {
            if (C01QQ.LIZ(str2) > C01QQ.LIZ(c2316701FfV.get(str))) {
                if (iEffectPlatformBaseListener != null) {
                    iEffectPlatformBaseListener.onSuccess(Boolean.TRUE);
                    return;
                }
                return;
            } else {
                if (iEffectPlatformBaseListener == null) {
                    return;
                }
                iEffectPlatformBaseListener.onSuccess(Boolean.FALSE);
                return;
            }
        }
        if (iEffectPlatformBaseListener == null) {
            return;
        }
        iEffectPlatformBaseListener.onSuccess(Boolean.TRUE);
    }

    public final void LIZIZ(String str, String str2, String str3, final InterfaceC2317111FgA interfaceC2317111FgA) {
        if (this.LIZIZ.LIZ == null && interfaceC2317111FgA != null) {
            interfaceC2317111FgA.onFinally();
        }
        C2316701FfV<String, String> c2316701FfV = this.LIZIZ.LIZ;
        if (c2316701FfV == null) {
            return;
        }
        c2316701FfV.put(str2, str3);
        this.LIZ.LJJJ.LIZIZ(str, new AbstractC2316941Fft() { // from class: X.1Ffs
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(String response) {
                Intrinsics.checkNotNullParameter(response, "response");
                InterfaceC2317111FgA interfaceC2317111FgA2 = interfaceC2317111FgA;
                if (interfaceC2317111FgA2 != null) {
                    interfaceC2317111FgA2.onFinally();
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(String str4, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }
        });
        WriteUpdateTagTask writeUpdateTagTask = new WriteUpdateTagTask(this.LIZ, str, c2316701FfV);
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(writeUpdateTagTask);
        }
    }
}
