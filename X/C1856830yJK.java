package X;

import android.content.Context;
import com.bytedance.dux.tools.ContextExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856830yJK {
    public static void LIZ(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
        PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJLJLI();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        iLegacyServiceLJFF.LJJIL(context, "message_tab", "", false);
        C1754050vdY.LJ().LIZ.storeBoolean("fans_group_assistant_guide_dot", false);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (EnterpriseModeManager.LIZLLL()) {
            if (EnterpriseModeManager.LIZJ()) {
                str = "企业版";
            } else {
                str = "个人版本";
            }
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("status_version", str);
        }
        C1866710yZG.LJFF("message_fans_group_click", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
    }
}
