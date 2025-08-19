package X;

import android.graphics.Typeface;
import androidx.core.provider.FontsContractCompat;

/* renamed from: X.1A1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2176981A1t extends FontsContractCompat.FontRequestCallback {
    public final AbstractC2177011A1w LIZ;

    public C2176981A1t(AbstractC2177011A1w abstractC2177011A1w) {
        this.LIZ = abstractC2177011A1w;
    }

    @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
    public final void onTypefaceRequestFailed(int i) {
        AbstractC2177011A1w abstractC2177011A1w = this.LIZ;
        if (abstractC2177011A1w != null) {
            abstractC2177011A1w.lambda$callbackFailAsync$1(i);
        }
    }

    @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
    public final void onTypefaceRetrieved(Typeface typeface) {
        AbstractC2177011A1w abstractC2177011A1w = this.LIZ;
        if (abstractC2177011A1w != null) {
            abstractC2177011A1w.lambda$callbackSuccessAsync$0(typeface);
        }
    }
}
