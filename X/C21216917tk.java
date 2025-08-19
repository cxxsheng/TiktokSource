package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21216917tk extends C21214017tH {
    @Override // X.C21214017tH, X.InterfaceC21214417tL
    public final InterfaceC21216217td<String> LIZIZ(InterfaceC21216617th interfaceC21216617th) {
        int iIntValue = ((Number) C1640800sgt.LJ.getValue(null, C1640800sgt.LIZ[3])).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[createTTDownloadProducer]- policy : ");
        sb.append(iIntValue);
        C21223317um.LIZ("DouyinAssetsDownloadPolicyFactory", StringBuilderCache.release(sb));
        if ((iIntValue & 1) == 1) {
            if (C1641000shD.LIZJ()) {
                return new C1HQL(interfaceC21216617th);
            }
            return new C1HQK(interfaceC21216617th);
        }
        if (C1646440spz.LJFF() && C1645870sp4.LIZ() && C1HKA.LIZ()) {
            C21223317um.LIZ("DouyinAssetsDownloadPolicyFactory", "[createTTDownloadProducer] use PcdnDownloadProducer");
            return new C1HQI(interfaceC21216617th);
        }
        return new C1HQJ(interfaceC21216617th);
    }
}
