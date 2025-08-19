package X;

import com.lynx.animax.loader.AnimaXLoaderCompletionHandler;
import com.lynx.animax.loader.AnimaXLoaderResponse;

/* renamed from: X.1GqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final /* synthetic */ class C2348981GqT implements InterfaceC2349001GqV {
    public final /* synthetic */ InterfaceC2348971GqS LIZ;

    public final void LIZ(InterfaceC2348991GqU interfaceC2348991GqU, String str) {
        AnimaXLoaderResponse<Throwable> animaXLoaderResponseLIZ;
        InterfaceC2348971GqS interfaceC2348971GqS = this.LIZ;
        if (interfaceC2348991GqU != null && str.isEmpty()) {
            animaXLoaderResponseLIZ = new AnimaXLoaderResponse<>(AnimaXLoaderResponse.Type.BITMAP, interfaceC2348991GqU);
        } else {
            animaXLoaderResponseLIZ = AnimaXLoaderResponse.LIZ(new Throwable(str));
        }
        ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(animaXLoaderResponseLIZ);
    }
}
