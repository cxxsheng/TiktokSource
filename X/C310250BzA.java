package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310250BzA {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r3, java.lang.String r4, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r5) {
        /*
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r3)
            r2 = 0
            if (r0 == 0) goto Le
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Le
            return r2
        Le:
            r1 = 0
            if (r5 == 0) goto L3e
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L3e
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L2d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getIdString()
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto L3d
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L3e
            java.lang.String r0 = r5.getInteractId()
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 == 0) goto L3e
        L3d:
            r2 = 1
        L3e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310250BzA.LIZ(java.lang.String, java.lang.String, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):boolean");
    }

    public static void LIZIZ(ILinkUserInfoCenter iLinkUserInfoCenter, String targetUserId, String str, int i) {
        List onlineUserList;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = null;
        int i2 = -1;
        if (iLinkUserInfoCenter != null && (onlineUserList = iLinkUserInfoCenter.getOnlineUserList()) != null) {
            boolean z = false;
            int i3 = 0;
            for (Object obj : onlineUserList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
                if (LIZ(targetUserId, str, iLinkPlayerInfoBridge)) {
                    Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
                    iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(iLinkPlayerInfoBridge);
                    if (iLinkPlayerInfoBridgeCopy != null) {
                        if (iLinkPlayerInfoBridgeCopy.getSilenceStatus() != i) {
                            iLinkPlayerInfoBridgeCopy.setSilenceStatus(i);
                            z = true;
                        }
                        i2 = i3;
                    } else {
                        z = true;
                        i2 = i3;
                    }
                }
                i3 = i4;
            }
            if (z) {
                if (i2 >= 0 && iLinkPlayerInfoBridgeCopy != null) {
                    if (iLinkUserInfoCenter != null) {
                        List onlineUserList2 = iLinkUserInfoCenter.getOnlineUserList();
                        if (onlineUserList2 != null) {
                            onlineUserList2.set(i2, iLinkPlayerInfoBridgeCopy);
                        }
                    } else {
                        return;
                    }
                } else if (iLinkUserInfoCenter == null) {
                    return;
                }
                iLinkUserInfoCenter.D();
                return;
            }
        }
        ALogger.w("UpdateLinkUserInfoUtil", "updateUserSilenceStatusAndNotify: not need refresh list");
    }
}
