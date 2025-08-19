package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterPriseChangeKeva;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbEnterPriseChangeExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingEnterPriseChangeNotification;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS92S1000000_41;

/* renamed from: X.155o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205057155o {
    public static boolean LIZ;

    public static void LIZ() {
        User userLIZ;
        int iIntValue;
        int iIntValue2;
        String strLJFF;
        String strLJ;
        Integer numLIZLLL;
        Integer numLIZ;
        Keva keva = EnterPriseChangeKeva.LIZ;
        String strLIZJ = null;
        if (((Boolean) AbEnterPriseChangeExp.LIZ.getValue()).booleanValue() && (userLIZ = C1857550yKU.LIZ()) != null && userLIZ.isNewBusinessAccount()) {
            Keva keva2 = EnterPriseChangeKeva.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1857550yKU.LIZIZ());
            sb.append("_exit_deadline");
            if (TimeUtils.getServerTimeMillis() > keva2.getLong(StringBuilderCache.release(sb), 0L)) {
                Lazy lazy = EnterPriseChangeKeva.LIZIZ;
                C205056155n c205056155n = (C205056155n) lazy.getValue();
                if (c205056155n != null && (numLIZ = c205056155n.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 1;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1857550yKU.LIZIZ());
                sb2.append("_click_count_");
                if (keva2.getInt(StringBuilderCache.release(sb2), 0) < iIntValue) {
                    C205056155n c205056155n2 = (C205056155n) lazy.getValue();
                    if (c205056155n2 != null && (numLIZLLL = c205056155n2.LIZLLL()) != null) {
                        iIntValue2 = numLIZLLL.intValue();
                    } else {
                        iIntValue2 = 5;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1857550yKU.LIZIZ());
                    sb3.append("_show_count_");
                    if (keva2.getInt(StringBuilderCache.release(sb3), 0) < iIntValue2) {
                        Lazy lazy2 = SettingEnterPriseChangeNotification.LIZIZ;
                        C205056155n c205056155n3 = (C205056155n) lazy2.getValue();
                        if (c205056155n3 == null || (strLJFF = c205056155n3.LJFF()) == null) {
                            strLJFF = "企业机构账号重要变更通知";
                        }
                        C205056155n c205056155n4 = (C205056155n) lazy2.getValue();
                        if (c205056155n4 == null || (strLJ = c205056155n4.LJ()) == null) {
                            strLJ = "查看对社交功能的影响说明";
                        }
                        C205056155n c205056155n5 = (C205056155n) lazy2.getValue();
                        if (c205056155n5 != null) {
                            strLIZJ = c205056155n5.LIZJ();
                        }
                        C1863720yUR c1863720yUR = new C1863720yUR(strLJFF, strLJ, AFLambdaS399S0000000_41.get$arr$(34), new ALambdaS92S1000000_41(strLIZJ, 6), AFLambdaS399S0000000_41.get$arr$(35));
                        InterfaceC503740JiT forceInsertSessionManager = IMInternalProxy.get().getMiscService().getForceInsertSessionManager();
                        if (forceInsertSessionManager != null) {
                            forceInsertSessionManager.LIZ(c1863720yUR, "EnterPriseChange", AFLambdaS417S0000000_4.get$arr$(63));
                            return;
                        }
                        return;
                    }
                }
            }
            IMLog2.LIZ(IMModuleTag.ENTERPRISE_CELL, "enterprise session need hide", null);
        }
    }
}
