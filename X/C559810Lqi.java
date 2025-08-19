package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Lqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559810Lqi extends AbstractC559790Lqg {
    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        List list;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof IMUser) {
            Object obj = this.LIZ;
            if (TypeIntrinsics.isMutableList(obj) && (list = (List) obj) != null) {
                IMUser iMUser = (IMUser) item;
                if (CollectionsKt___CollectionsKt.contains(list, iMUser.getUid()) || CollectionsKt___CollectionsKt.contains(list, iMUser.getSecUid())) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
