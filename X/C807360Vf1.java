package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807360Vf1 {
    public static final C807410Vf6 LIZ = new C807410Vf6("side_bar_red_dot", CollectionsKt__CollectionsJVMKt.listOf(new C807410Vf6("setting_page_red_dot", CollectionsKt__CollectionsKt.emptyList())));

    public static void LJI() {
        String uid;
        Keva kevaLJFF;
        String strLJIIIIZZ = LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ != null) {
                uid = userLIZJ.getUid();
            } else {
                uid = null;
            }
            if (C807320Vex.LJII(uid) && (kevaLJFF = C807320Vex.LJFF()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_first_time_");
                sb.append(uid);
                sb.append('_');
                sb.append(strLJIIIIZZ);
                kevaLJFF.erase(StringBuilderCache.release(sb));
            }
        }
    }

    public static String LJIIIIZZ() {
        String strLJ;
        C807380Vf3 c807380Vf3LIZ = AccountCredentialPopManager.LIZ();
        String strLJ2 = null;
        if (c807380Vf3LIZ != null && (strLJ = c807380Vf3LIZ.LJ()) != null && strLJ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRedDotTaskId: redDotTask is ");
            C807380Vf3 c807380Vf3LIZ2 = AccountCredentialPopManager.LIZ();
            if (c807380Vf3LIZ2 != null) {
                strLJ2 = c807380Vf3LIZ2.LJ();
            }
            sb.append(strLJ2);
            LJIIIZ(StringBuilderCache.release(sb));
            return strLJ;
        }
        LJIIIZ("getRedDotTaskId: redDotTask is null");
        return null;
    }

    public static void LJIIJJI() {
        String uid;
        String uid2;
        Keva kevaLJFF;
        Keva kevaLJFF2;
        String strLJIIIIZZ = LJIIIIZZ();
        if (strLJIIIIZZ == null || C807320Vex.LIZJ(strLJIIIIZZ) > 0) {
            return;
        }
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null) {
            uid = userLIZJ.getUid();
        } else {
            uid = null;
        }
        if (C807320Vex.LJII(uid) && (kevaLJFF2 = C807320Vex.LJFF()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_first_time_");
            sb.append(uid);
            sb.append('_');
            sb.append(strLJIIIIZZ);
            kevaLJFF2.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        }
        int iLJ = C807320Vex.LJ(strLJIIIIZZ) + 1;
        User userLIZJ2 = C10W6.LIZJ();
        if (userLIZJ2 == null || (uid2 = userLIZJ2.getUid()) == null) {
            uid2 = "";
        }
        if (C807320Vex.LJII(uid2) && (kevaLJFF = C807320Vex.LJFF()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_red_dot_show_count_");
            sb2.append(uid2);
            sb2.append('_');
            sb2.append(strLJIIIIZZ);
            kevaLJFF.storeInt(StringBuilderCache.release(sb2), iLJ);
        }
    }

    public static void LJIIIZ(String str) {
        AccountLog.LIZJ("AccountCredentialRedDotManager", str);
    }

    public static boolean LIZLLL(C807380Vf3 c807380Vf3) {
        C0VWM c0vwmShouldShow;
        String strLJ = c807380Vf3.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        C0VWT c0vwtLIZ = C807340Vez.LIZ(strLJ, "red_dot_type");
        if (c0vwtLIZ != null && (c0vwmShouldShow = c0vwtLIZ.shouldShow()) != null && c0vwmShouldShow.LIZ) {
            return true;
        }
        return false;
    }

    public static void LJFF(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        C807410Vf6 c807410Vf6LJII = LJII(LIZ, nodeId);
        if (c807410Vf6LJII != null) {
            LJ(c807410Vf6LJII);
        }
    }

    public static boolean LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShow: nodeId is ");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
        C807410Vf6 c807410Vf6LJII = LJII(LIZ, str);
        if (c807410Vf6LJII == null) {
            return false;
        }
        return LIZ(c807410Vf6LJII);
    }

    public static void LJ(C807410Vf6 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String strLJIIIIZZ = LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            C807320Vex.LIZ(strLJIIIIZZ, node.LIZ);
            List<C807410Vf6> list = node.LIZIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    LJ((C807410Vf6) it.next());
                }
            }
        }
    }

    public static boolean LIZJ(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        C807380Vf3 c807380Vf3LIZ = AccountCredentialPopManager.LIZ();
        if (c807380Vf3LIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowRedDot: nodeId is ");
        sb.append(nodeId);
        sb.append(", redDotTask is ");
        sb.append(c807380Vf3LIZ);
        sb.append(", isAllPopTaskFinished is ");
        sb.append(AccountCredentialPopManager.LIZIZ());
        sb.append(",checkRedDotTask is ");
        sb.append(LIZLLL(c807380Vf3LIZ));
        sb.append(", canShow is ");
        sb.append(LIZIZ(nodeId));
        LJIIIZ(StringBuilderCache.release(sb));
        if (!AccountCredentialPopManager.LIZIZ() || !LIZLLL(c807380Vf3LIZ) || !LIZIZ(nodeId)) {
            return false;
        }
        return true;
    }

    public static void LJIIJ(String nodeId) {
        String uid;
        Keva kevaLJFF;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickRedDot: nodeId is ");
        sb.append(nodeId);
        LJIIIZ(StringBuilderCache.release(sb));
        String strLJIIIIZZ = LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
                uid = "";
            }
            if (C807320Vex.LJII(uid) && (kevaLJFF = C807320Vex.LJFF()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_red_dot_disappear_flag_");
                sb2.append(uid);
                sb2.append('_');
                sb2.append(strLJIIIIZZ);
                sb2.append('_');
                sb2.append(nodeId);
                kevaLJFF.storeBoolean(StringBuilderCache.release(sb2), true);
            }
        }
    }

    public static boolean LIZ(C807410Vf6 c807410Vf6) {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        boolean z3;
        List<C807410Vf6> list = c807410Vf6.LIZIZ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShow: current node is ");
            sb.append(c807410Vf6);
            sb.append(",res is ");
            sb.append(c807410Vf6.LIZ());
            LJIIIZ(StringBuilderCache.release(sb));
            return c807410Vf6.LIZ();
        }
        List<C807410Vf6> list2 = c807410Vf6.LIZIZ;
        if (list2 != null) {
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z3 = false;
                boolValueOf = Boolean.valueOf(z3);
            } else {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (LIZ((C807410Vf6) it.next())) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                boolValueOf = Boolean.valueOf(z3);
            }
        } else {
            boolValueOf = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canShow: current node is ");
        sb2.append(c807410Vf6);
        sb2.append(",res is ");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool) && c807410Vf6.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        LJIIIZ(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(boolValueOf, bool) && c807410Vf6.LIZ()) {
            return true;
        }
        return false;
    }

    public static C807410Vf6 LJII(C807410Vf6 c807410Vf6, String str) {
        if (Intrinsics.areEqual(c807410Vf6.LIZ, str)) {
            return c807410Vf6;
        }
        List<C807410Vf6> list = c807410Vf6.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C807410Vf6 c807410Vf6LJII = LJII((C807410Vf6) it.next(), str);
                if (c807410Vf6LJII != null) {
                    return c807410Vf6LJII;
                }
            }
            return null;
        }
        return null;
    }
}
