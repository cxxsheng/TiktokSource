package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0BuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307240BuJ {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        ReadOnlyProperty readOnlyProperty = C0Q6W.D3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        LIZ = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[468])).booleanValue();
        LIZIZ = ((Boolean) C0Q6W.C3.getValue(null, kPropertyArr[467])).booleanValue();
    }

    public static boolean LIZ(boolean z, boolean z2) {
        IBaseUser currentUser;
        String idString;
        IBaseUser user;
        if (z) {
            return false;
        }
        if (z2 && !LIZIZ) {
            return false;
        }
        TeamFightContext.j.getClass();
        if (!C306630BtK.LJIIIIZZ() && !C309430Bxq.LJJIJIIJIL() && !C309430Bxq.LJIILIIL()) {
            if (!z2) {
                if (!LIZ) {
                    return false;
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLIZIZ = C309430Bxq.LIZIZ();
                if (iLinkPlayerInfoBridgeLIZIZ != null && (user = iLinkPlayerInfoBridgeLIZIZ.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                    return false;
                }
            }
            if (TextUtils.equals(((IMiddlewarePageFilter) MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class)).getAutoLinkMic(), "true") || (currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser()) == null || TextUtils.isEmpty(currentUser.getIdString()) || currentUser.getSecret() == 1) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LIZIZ(List<C0CI6> list, boolean z, boolean z2) {
        User user;
        int i;
        if (!LIZ(z, z2)) {
            return;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = null;
        if (interfaceC1591810rPsLJIIJ != null && (user = interfaceC1591810rPsLJIIJ.getUser()) != null) {
            Iterator<C0CI6> it = list.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = it.next().LIZ;
                if (iLinkPlayerInfoBridge2.isSelfPreOn()) {
                    iLinkPlayerInfoBridge2.setUser((IBaseUser) C21248617yr.LIZLLL(IBaseUser.class));
                } else if (iLinkPlayerInfoBridge2.getUser() != null && iLinkPlayerInfoBridge2.getUser().getIdString().equals(user.getIdString())) {
                    iLinkPlayerInfoBridge = iLinkPlayerInfoBridge2;
                }
                iLinkPlayerInfoBridge2.setSelfPreOn(false);
            }
            if (iLinkPlayerInfoBridge != null) {
                return;
            }
            Iterator<C0CI6> it2 = list.iterator();
            while (it2.hasNext()) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = it2.next().LIZ;
                if (iLinkPlayerInfoBridge3.getUser() != null && iLinkPlayerInfoBridge3.getUser().getIdString().equals(user.getIdString())) {
                    if (TextUtils.isEmpty(iLinkPlayerInfoBridge3.getInteractId())) {
                        iLinkPlayerInfoBridge3.setSelfPreOn(true);
                        return;
                    }
                    return;
                } else {
                    if (i != -1 && TextUtils.isEmpty(iLinkPlayerInfoBridge3.getInteractId()) && iLinkPlayerInfoBridge3.getStats() != LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
                        iLinkPlayerInfoBridge3.setUser(user);
                        iLinkPlayerInfoBridge3.setSelfPreOn(true);
                        return;
                    }
                    i++;
                }
            }
        }
    }
}
