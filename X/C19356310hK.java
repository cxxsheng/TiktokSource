package X;

import android.app.Application;
import androidx.core.content.ContextCompat;
import com.bytedance.contactsKit.service.param.ContactsInitParams;

/* renamed from: X.10hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19356310hK {
    public static final boolean LIZ() {
        Application application;
        ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
        if (contactsInitParamsLIZ != null) {
            application = contactsInitParamsLIZ.LIZIZ;
        } else {
            application = null;
        }
        if (application == null) {
            C194855115e.LIZIZ("checkDidPermission: application is null!");
            return false;
        }
        if (ContextCompat.checkSelfPermission(application, "android.permission.READ_CONTACTS") != 0) {
            return false;
        }
        return true;
    }
}
