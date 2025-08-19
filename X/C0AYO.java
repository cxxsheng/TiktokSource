package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYO {
    public static final List<IAnchorLinkUser> LIZ(List<? extends IAnchorLinkUser> list, List<? extends IAnchorLinkUser> target) {
        IBaseUser user;
        String idString;
        IBaseUser user2;
        String idString2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(target, 10));
        Iterator<? extends IAnchorLinkUser> it = target.iterator();
        while (it.hasNext()) {
            IBaseUser user3 = it.next().getUser();
            if (user3 == null || (idString2 = user3.getIdString()) == null) {
                idString2 = "";
            }
            arrayList.add(idString2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (IAnchorLinkUser iAnchorLinkUser : list) {
            IAnchorLinkUser iAnchorLinkUser2 = iAnchorLinkUser;
            String idString3 = null;
            if (iAnchorLinkUser2 != null && (user = iAnchorLinkUser2.getUser()) != null && (idString = user.getIdString()) != null && idString.length() != 0) {
                if (iAnchorLinkUser2 != null && (user2 = iAnchorLinkUser2.getUser()) != null) {
                    idString3 = user2.getIdString();
                }
                if (!CollectionsKt___CollectionsKt.contains(arrayList, idString3)) {
                    arrayList2.add(iAnchorLinkUser);
                }
            }
        }
        return arrayList2;
    }
}
