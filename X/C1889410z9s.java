package X;

import com.facebook.cache.common.CacheKey;

/* renamed from: X.0z9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1889410z9s implements InterfaceC1889430z9u<CacheKey> {
    public final /* synthetic */ C1889290z9g LIZ;

    public C1889410z9s(C1889290z9g c1889290z9g) {
        this.LIZ = c1889290z9g;
    }

    public void onExclusivityChanged(CacheKey cacheKey, boolean z) {
        this.LIZ.onReusabilityChange(cacheKey, z);
    }
}
