package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647230srG {
    public static final List LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = 3;
        if (3 > list.size()) {
            size = list.size();
        }
        return list.subList(0, size);
    }

    public static final boolean LIZ(List<C1647260srJ> lastReceiverList, List<C1647260srJ> currentReceiverList) {
        String idString;
        String label;
        GiftPanelUserExtraInfo giftPanelUserExtraInfo;
        GiftPanelUserExtraInfo giftPanelUserExtraInfo2;
        IBaseUser iBaseUser;
        Intrinsics.checkNotNullParameter(lastReceiverList, "lastReceiverList");
        Intrinsics.checkNotNullParameter(currentReceiverList, "currentReceiverList");
        List listLIZIZ = LIZIZ(lastReceiverList);
        List listLIZIZ2 = LIZIZ(currentReceiverList);
        if (listLIZIZ.size() != listLIZIZ2.size()) {
            return true;
        }
        int i = 0;
        for (Object obj : LIZIZ(lastReceiverList)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1647260srJ c1647260srJ = (C1647260srJ) obj;
            C1647260srJ c1647260srJ2 = (C1647260srJ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ2, i);
            String idString2 = c1647260srJ.LIZ.getIdString();
            String label2 = null;
            if (c1647260srJ2 != null && (iBaseUser = c1647260srJ2.LIZ) != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString2, idString)) {
                return true;
            }
            NewGroupMemberInfo newGroupMemberInfo = c1647260srJ.LIZIZ;
            if (newGroupMemberInfo != null && (giftPanelUserExtraInfo2 = newGroupMemberInfo.d) != null) {
                label = giftPanelUserExtraInfo2.getLabel();
            } else {
                label = null;
            }
            NewGroupMemberInfo newGroupMemberInfo2 = c1647260srJ2.LIZIZ;
            if (newGroupMemberInfo2 != null && (giftPanelUserExtraInfo = newGroupMemberInfo2.d) != null) {
                label2 = giftPanelUserExtraInfo.getLabel();
            }
            if (!Intrinsics.areEqual(label, label2)) {
                return true;
            }
            i = i2;
        }
        return false;
    }
}
