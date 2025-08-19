package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21128817fX extends C21215217tT {
    public C21128117fQ LJIIJJI;
    public Map<String, String> LJIIL;
    public int LJIILIIL;

    @Override // X.C21215217tT
    public final int LIZ() {
        InterfaceC21128917fY interfaceC21128917fYLJIIJ;
        C21128117fQ c21128117fQ;
        if (this.LJIIJJI == null) {
            this.LJIIJJI = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
        }
        C21128117fQ c21128117fQ2 = this.LJIIJJI;
        if (c21128117fQ2 == null || (interfaceC21128917fYLJIIJ = c21128117fQ2.LJIIJ()) == null || !interfaceC21128917fYLJIIJ.getEnable() || (c21128117fQ = this.LJIIJJI) == null) {
            return 0;
        }
        String str = this.LIZJ;
        ConcurrentHashMap<String, String> concurrentHashMap = c21128117fQ.c;
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            String str2 = c21128117fQ.c.get(str);
            if (str2 != null && str2.length() != 0) {
                return 1;
            }
            if (!c21128117fQ.LJIIJ().getEnableReCheck() && c21128117fQ.f) {
                return 2;
            }
            if (!c21128117fQ.f) {
                long j = c21128117fQ.l;
                if (j < 100000) {
                    c21128117fQ.l = j + 1;
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21128817fX(long j, String[] urls, String md5, long j2, C21128117fQ c21128117fQ) {
        super(j, urls, md5, j2);
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LJIIJJI = c21128117fQ;
    }
}
