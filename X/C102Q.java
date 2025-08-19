package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.contact.service.ContactPermissionListenerManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.102Q, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102Q {
    public static final Keva LIZ = Keva.getRepo("uid_contact_permission_right");

    public static void LIZ(boolean z) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        if ((!StringsKt__StringsKt.isBlank(curUserId)) && z) {
            Keva.getRepo("contact_permission_grant_repo_kv").storeLong("grant_contact_permission_time", System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) ContactPermissionListenerManager.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C03V0) it.next()).b.onChanged(Boolean.valueOf(z));
        }
    }
}
