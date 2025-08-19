package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208230hRC {
    public static final String LIZ(C0Z4V c0z4v, String searchId) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(searchId, true)) != null && interfaceC1203780hK1LJ.LJIILJJIL(aiCardClientDataHolderLLLLLJIL, true)) {
            if (!aiCardClientDataHolderLLLLLJIL.B) {
                return "typing";
            }
            return "typing_completed";
        }
        return "history";
    }
}
