package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210115174c {
    public final Long LIZ;
    public final List<C210116174d> LIZIZ;
    public final List<C210116174d> LIZJ;

    public final boolean LIZIZ() {
        C210116174d c210116174d;
        C210116174d c210116174d2;
        if (((ArrayList) this.LIZIZ).size() == 1 && (c210116174d2 = (C210116174d) ((ArrayList) this.LIZIZ).get(0)) != null && c210116174d2.LJIIIIZZ) {
            return false;
        }
        if (((ArrayList) this.LIZJ).size() == 1 && (c210116174d = (C210116174d) ((ArrayList) this.LIZJ).get(0)) != null && c210116174d.LJIIIIZZ) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Long l) {
        boolean z;
        if (l != null && l.longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static void LIZ(List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((C210116174d) list.get(i)).LJIIIIZZ) {
                if (i != 0) {
                    Collections.swap(list, 0, i);
                    return;
                }
                return;
            }
        }
    }

    public static boolean LIZLLL(String str, List list) {
        if (str == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1639270seQ.LIZ((IBaseUser) it.next()), str)) {
                return true;
            }
        }
        return false;
    }

    public final void LJII(String str, List inviteeList) {
        boolean z;
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        for (C210116174d c210116174d : CollectionsKt___CollectionsKt.plus((Collection) this.LIZIZ, (Iterable) this.LIZJ)) {
            c210116174d.LJ = LIZLLL(C1639270seQ.LIZ(c210116174d.LJII), inviteeList);
            if (UserIdCompat.Companion.isValidUid(str) && Intrinsics.areEqual(str, C1639270seQ.LIZ(c210116174d.LJII))) {
                z = true;
            } else {
                z = false;
            }
            c210116174d.LJFF = z;
        }
    }

    public static Pair LJFF(List list, Map map) {
        String strLIZ;
        Long l;
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) it.next();
            IBaseUser user = iPkLinkUserInfo.getUser();
            if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null && (l = (Long) map.get(strLIZ)) != null) {
                long jLongValue = l.longValue();
                if (jLongValue != 0) {
                    ArrayList arrayList = (ArrayList) map2.get(Long.valueOf(jLongValue));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map2.put(Long.valueOf(jLongValue), arrayList);
                    }
                    arrayList.add(iPkLinkUserInfo);
                }
            }
        }
        if (map2.entrySet().size() == 1) {
            return TuplesKt.to(CollectionsKt___CollectionsKt.toList(map2.values()).get(0), CollectionsKt__CollectionsKt.emptyList());
        }
        if (map2.entrySet().size() == 2) {
            return TuplesKt.to(CollectionsKt___CollectionsKt.toList(map2.values()).get(0), CollectionsKt___CollectionsKt.toList(map2.values()).get(1));
        }
        return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static List LIZJ(String str, List list, List list2) {
        TeamPkMatchView.Gender gender;
        boolean z;
        String strLIZ = C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser());
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it.next();
            IBaseUser user = iAnchorLinkUser.getUser();
            if (user != null) {
                int gender2 = user.getGender();
                if (gender2 != 1) {
                    if (gender2 != 2) {
                        gender = TeamPkMatchView.Gender.UNKNOWN;
                    } else {
                        gender = TeamPkMatchView.Gender.FEMALE;
                    }
                } else {
                    gender = TeamPkMatchView.Gender.MALE;
                }
                IImageModel avatarThumb = user.getAvatarThumb();
                if (avatarThumb == null) {
                    avatarThumb = IImageModel.CC.instantiate();
                }
                Intrinsics.checkNotNull(avatarThumb);
                String nickName = user.getNickName();
                if (nickName == null) {
                    nickName = "";
                }
                int roleType = iAnchorLinkUser.getRoleType();
                boolean zLIZLLL = LIZLLL(C1639270seQ.LIZ(user), list2);
                if (UserIdCompat.Companion.isValidUid(str) && Intrinsics.areEqual(str, C1639270seQ.LIZ(user))) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new C210116174d(avatarThumb, nickName, gender, roleType, zLIZLLL, z, iAnchorLinkUser.getStatus(), user, Intrinsics.areEqual(C1639270seQ.LIZ(user), strLIZ)));
            }
        }
        return arrayList;
    }

    public C210115174c(String str, List users, List inviteeList, Map userIdToTeamId) {
        String idString;
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        Pair pairLJFF = LJFF(users, userIdToTeamId);
        List list = (List) pairLJFF.getFirst();
        List list2 = (List) pairLJFF.getSecond();
        String strLIZ = C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser());
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, strLIZ)) {
                list = list2;
                list2 = list;
                break;
            }
        }
        Pair pair = TuplesKt.to(LIZJ(str, list, inviteeList), LIZJ(str, list2, inviteeList));
        List list3 = (List) pair.getFirst();
        List list4 = (List) pair.getSecond();
        LIZ(list3);
        LIZ(list4);
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(list3);
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(list4);
        this.LIZ = list3.isEmpty() ^ true ? (Long) userIdToTeamId.get(C1639270seQ.LIZ(((C210116174d) list3.get(0)).LJII)) : null;
    }

    public final void LJI(String str, List anchorList, List inviteeList, Map userIdToTeamId) {
        Long l;
        boolean zAreEqual;
        String strLIZ;
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Pair pairLJFF = LJFF(anchorList, userIdToTeamId);
        List list = (List) pairLJFF.getFirst();
        List list2 = (List) pairLJFF.getSecond();
        Long l2 = null;
        String strLIZ2 = null;
        if (!list.isEmpty()) {
            IBaseUser user = ((IPkLinkUserInfo) list.get(0)).getUser();
            if (user != null) {
                strLIZ = C1639270seQ.LIZ(user);
            } else {
                strLIZ = null;
            }
            l = (Long) userIdToTeamId.get(strLIZ);
        } else {
            l = null;
        }
        if (!list2.isEmpty()) {
            IBaseUser user2 = ((IPkLinkUserInfo) list2.get(0)).getUser();
            if (user2 != null) {
                strLIZ2 = C1639270seQ.LIZ(user2);
            }
            l2 = (Long) userIdToTeamId.get(strLIZ2);
        }
        Long l3 = this.LIZ;
        if (!LJ(l3) && (!LJ(l) || !LJ(l2))) {
            if (l != null) {
                zAreEqual = !Intrinsics.areEqual(l3, l);
            } else {
                zAreEqual = Intrinsics.areEqual(l3, l2);
            }
            if (zAreEqual) {
                list = list2;
                list2 = list;
            }
        }
        Pair pair = TuplesKt.to(LIZJ(str, list, inviteeList), LIZJ(str, list2, inviteeList));
        List list3 = (List) pair.getFirst();
        List list4 = (List) pair.getSecond();
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(list3);
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(list4);
    }
}
