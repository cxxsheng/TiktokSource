package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHalfDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247661CrR {
    @JvmStatic
    public static AIDoubleHalfDialog LIZ(C0FXT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AIDoubleHalfDialog aIDoubleHalfDialog = new AIDoubleHalfDialog();
        aIDoubleHalfDialog.setEnterParams(params);
        aIDoubleHalfDialog.setMActionType(params.LIZJ);
        aIDoubleHalfDialog.setMAiUserModel(params.LIZ);
        aIDoubleHalfDialog.setMConversation(C1723450uqC.LIZ().LJII(params.LIZIZ));
        aIDoubleHalfDialog.setArguments(new Bundle());
        return aIDoubleHalfDialog;
    }
}
