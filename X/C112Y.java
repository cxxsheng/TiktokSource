package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112Y, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112Y {
    static {
        new Object() { // from class: X.112u
        };
    }

    public C112Y() {
        new ArrayList();
    }

    public final synchronized List<IMUser> LIZ(List<String> list) {
        return IMProxy.get().getContactService().LJIJI(list);
    }

    public static List LIZIZ(String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (TextUtils.isEmpty(keyWord)) {
            return new ArrayList();
        }
        if (TextUtils.isEmpty(keyWord)) {
            return new ArrayList();
        }
        return IMProxy.get().getContactService().LJJJJL(keyWord);
    }

    public static List LIZJ(String keyWord, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (TextUtils.isEmpty(keyWord)) {
            return new ArrayList();
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        PrivacySettingManager privacySettingManagerLJIIIIZZ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ();
        if (privacySettingManagerLJIIIIZZ.canBeSearchedByPhoneNumberEnable() && privacySettingManagerLJIIIIZZ.checkPhoneNumber(keyWord)) {
            z = true;
        } else {
            z = false;
        }
        return contactService.LIZIZ(keyWord, list, z);
    }
}
