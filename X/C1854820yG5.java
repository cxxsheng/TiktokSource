package X;

import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854820yG5 {
    public static final C1854820yG5 LIZ = new C1854820yG5();

    public static C1860800yPj LIZ(String conversationId, boolean z) {
        C1855070yGU c1855070yGU;
        InterfaceC1854960yGJ interfaceC1854960yGJLJI;
        C1855180yGf c1855180yGfLJIL;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Boolean boolLJIIZILJ = IncentiveChatEntranceSetting.LIZ().LJIIZILJ();
        Boolean bool = Boolean.TRUE;
        AppImageUri appImageUri = null;
        if (!Intrinsics.areEqual(boolLJIIZILJ, bool) || (c1855180yGfLJIL = (interfaceC1854960yGJLJI = (c1855070yGU = C1855070yGU.LIZIZ).LJI()).LJIL(z, false)) == null || !c1855180yGfLJIL.LIZJ()) {
            return null;
        }
        ChatRelation chatRelationLJJIJIL = interfaceC1854960yGJLJI.LJJIJIL(conversationId);
        if (chatRelationLJJIJIL != null) {
            boolValueOf = Boolean.valueOf(C1855640yHP.LIZLLL(chatRelationLJJIJIL));
        } else {
            boolValueOf = null;
        }
        if (z) {
            if (!c1855070yGU.LIZJ().LJIILL(conversationId, false)) {
                return null;
            }
        } else if (!Intrinsics.areEqual(boolValueOf, bool)) {
            return null;
        }
        InterfaceC1854850yG8 interfaceC1854850yG8LIZ = C1854790yG2.LIZ(conversationId, z);
        c1855070yGU.LJI().LJIJJLI(conversationId, z);
        Pair<String, Integer> pairLIZIZ = interfaceC1854850yG8LIZ.LIZIZ();
        if (pairLIZIZ != null) {
            String first = pairLIZIZ.getFirst();
            int iIntValue = pairLIZIZ.getSecond().intValue();
            appImageUri = AppImageUri.parse(first);
            if (appImageUri == null) {
                appImageUri = AppImageUri.parse(iIntValue);
            }
        }
        return new C1860800yPj(true, appImageUri, interfaceC1854850yG8LIZ.getText());
    }
}
