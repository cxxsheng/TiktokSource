package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856870yJO {
    public static void LIZ(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        C1754270vdu.LJI().LJJIJL(context);
        C1754050vdY.LJ().LIZ.storeBoolean("private_session_manage_guide_dot", false);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (EnterpriseModeManager.LIZLLL()) {
            if (EnterpriseModeManager.LIZJ()) {
                str = "企业版";
            } else {
                str = "个人版本";
            }
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("status_version", str);
        }
        C1866710yZG.LJFF("click_chat_manage", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
    }
}
