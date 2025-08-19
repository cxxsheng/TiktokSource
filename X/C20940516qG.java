package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20940516qG {
    public static final boolean LIZIZ(ILinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (((int) linkerMessage.getScene()) != 7 && ((int) linkerMessage.getScene()) != 2) {
            return false;
        }
        return true;
    }

    public static final String LIZ(ILinkInviteResult iLinkInviteResult, long j) {
        Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo;
        String linkmicIdStr;
        Intrinsics.checkNotNullParameter(iLinkInviteResult, "<this>");
        IPreRtcInfo preRtcInfo = iLinkInviteResult.getPreRtcInfo();
        if (preRtcInfo != null && (preRtcUserInfo = preRtcInfo.getPreRtcUserInfo()) != null && preRtcUserInfo.size() == 2 && C21000716zy.LIZ.LJIILL()) {
            Iterator it = CollectionsKt___CollectionsKt.toSet(preRtcUserInfo.keySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                long jLongValue = ((Number) it.next()).longValue();
                if (jLongValue != j) {
                    IPreRTCLinkUserInfo iPreRTCLinkUserInfo = preRtcUserInfo.get(Long.valueOf(jLongValue));
                    if (iPreRTCLinkUserInfo == null || (linkmicIdStr = iPreRTCLinkUserInfo.getLinkmicIdStr()) == null) {
                        break;
                    }
                    return linkmicIdStr;
                }
            }
        }
        return "";
    }

    public static final void LIZJ(int i, int i2) {
        String str;
        if (C20891516iM.LIZIZ(i2)) {
            str = "pk";
        } else {
            str = "anchor";
        }
        switch (i) {
            case 4004129:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("connection_type", str);
                linkedHashMap.put("control_user", "inviter");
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
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            case 4004130:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("connection_type", str);
                linkedHashMap2.put("control_user", "invitee");
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap2);
                C20936016pX c20936016pX2 = new C20936016pX();
                c20936016pX2.LIZIZ(LogCommon.ROOM);
                c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            default:
                return;
        }
    }
}
