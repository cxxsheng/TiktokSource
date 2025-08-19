package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664400Pv1 {
    public List<? extends AbstractC664820Pvh> LIZ = new ArrayList();
    public final List<C849740XEz> LIZIZ = new ArrayList();

    public final int LIZ(String userId, String str) {
        C664550PvG c664550PvG;
        Intrinsics.checkNotNullParameter(userId, "userId");
        List<? extends AbstractC664820Pvh> list = this.LIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC664820Pvh abstractC664820Pvh = list.get(i);
            String idString = null;
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(userId)) {
                    IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    }
                    if (Intrinsics.areEqual(idString, userId)) {
                        return i;
                    }
                }
                if (!TextUtils.isEmpty(str) && Intrinsics.areEqual(c664550PvG.LJIIJ.LIZ.getInteractId(), str)) {
                    return i;
                }
            }
        }
        return -1;
    }
}
