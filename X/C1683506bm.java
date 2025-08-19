package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1683506bm {
    public static final ArrayList<String> LIZ(ArrayList<ILinkPlayerInfoBridge> arrayList) {
        String idString;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator<ILinkPlayerInfoBridge> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null && (idString = user.getIdString()) != null) {
                arrayList2.add(idString);
            }
        }
        return arrayList2;
    }
}
