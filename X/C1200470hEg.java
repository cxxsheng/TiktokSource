package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;

/* renamed from: X.0hEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200470hEg {
    public static AiCardClientDataHolder LIZ(InterfaceC1203780hK1 interfaceC1203780hK1, C1197360h9f c1197360h9f, int i, int i2) {
        boolean z;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = C1189270gwc.LIZ.getAndIncrement();
        }
        return interfaceC1203780hK1.q0(c1197360h9f, z, i);
    }
}
