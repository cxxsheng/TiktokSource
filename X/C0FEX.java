package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0FEX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEX {
    public final String LIZ;
    public CoroutineScope LIZIZ;
    public final MutableStateFlow<Boolean> LIZJ;

    public C0FEX(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZJ = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    public final void LIZ(boolean z, IMContact iMContact, String str) {
        String str2;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "group_management_page");
        c1849320y7D.LJJIFFI("to_user_id", iMContact.getUidS());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_success", str2);
        c1849320y7D.LJJIFFI("failure_reason", str);
        C561120Lsp.LIZ(c1849320y7D, this.LIZ);
        C561100Lsn.LIZ(c1849320y7D, "confirm_transfer_group_owner");
    }
}
