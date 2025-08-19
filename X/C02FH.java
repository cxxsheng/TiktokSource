package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof User) && Intrinsics.areEqual(((User) next).getUid(), AccountProxyService.userService().getCurUserId())) {
                it.remove();
            }
        }
    }
}
