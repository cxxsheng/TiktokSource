package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZ9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZ9 {
    public static final int LIZ(LinkPkUserInfoCenter linkPkUserInfoCenter) {
        String idString;
        Intrinsics.checkNotNullParameter(linkPkUserInfoCenter, "<this>");
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList = linkPkUserInfoCenter.d;
        ArrayList arrayList = new ArrayList();
        Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            LinkPlayerInfo linkPlayerInfo = next;
            IBaseUser user = linkPlayerInfo.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, C267220ASn.LJ()) && linkPlayerInfo.getRoleType() != 1) {
                arrayList.add(next);
            }
        }
        return arrayList.size();
    }
}
