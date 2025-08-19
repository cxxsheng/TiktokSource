package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoublePermissionSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247641CrP {
    @JvmStatic
    public static AIDoublePermissionSettingDialog LIZ(C0FXT params, boolean z, InterfaceC2247651CrQ callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AIDoublePermissionSettingDialog aIDoublePermissionSettingDialog = new AIDoublePermissionSettingDialog();
        aIDoublePermissionSettingDialog.setEnterParams(params);
        aIDoublePermissionSettingDialog.setMActionType(params.LIZJ);
        aIDoublePermissionSettingDialog.setMAiUser(params.LIZ);
        aIDoublePermissionSettingDialog.setMConversation(C1723450uqC.LIZ().LJII(params.LIZIZ));
        aIDoublePermissionSettingDialog.setMCallback(callback);
        aIDoublePermissionSettingDialog.setOriginStatus(z);
        aIDoublePermissionSettingDialog.setArguments(new Bundle());
        return aIDoublePermissionSettingDialog;
    }
}
