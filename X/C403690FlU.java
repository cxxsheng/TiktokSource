package X;

import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;

/* renamed from: X.0FlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403690FlU {
    public static final String LIZ(Object obj) {
        ProviderEffectModel providerEffectModel;
        String subtitle;
        if (!(obj instanceof ProviderEffectModel) || (providerEffectModel = (ProviderEffectModel) obj) == null || (subtitle = providerEffectModel.getSubtitle()) == null) {
            return "";
        }
        return subtitle;
    }
}
