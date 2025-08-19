package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210112173z {
    public final List<IAnchorLinkUser> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C210112173z(List<? extends IAnchorLinkUser> anchorList) {
        String idString;
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        this.LIZ = anchorList;
        String strLIZ = C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser());
        int size = anchorList.size();
        for (int i = 0; i < size; i++) {
            IBaseUser user = this.LIZ.get(i).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, strLIZ)) {
                if (i != 0 && (!this.LIZ.isEmpty())) {
                    Collections.swap(this.LIZ, 0, i);
                    return;
                }
                return;
            }
        }
    }
}
