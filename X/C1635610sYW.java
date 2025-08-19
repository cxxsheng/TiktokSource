package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: X.0sYW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635610sYW {
    public static void LIZ(Throwable th) {
        String str;
        String str2;
        if (th instanceof CustomApiServerException) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode != 4017139 && errorCode != 4017142 && errorCode != 4017141 && errorCode != 4017140) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (errorCode) {
                case 4017140:
                case 4017141:
                    str = "multi";
                    break;
                default:
                    str = "pair";
                    break;
            }
            linkedHashMap.put("pk_type", str);
            switch (errorCode) {
                case 4017139:
                case 4017141:
                    str2 = "promoter_limit";
                    break;
                case 4017140:
                default:
                    str2 = "recipient_limit";
                    break;
            }
            linkedHashMap.put("block_reason", str2);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_promote_fail_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
