package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.contact.experiment.ContactsDialogClickRefuseMaxTimes;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19350910gS {
    public static final Keva LIZ = Keva.getRepo("keva_confirm_upload_contacts");
    public static final Keva LIZIZ = Keva.getRepo("keva_upload_contacts_notice_last_show_time");
    public static final Keva LIZJ = Keva.getRepo("keva_upload_contact_show_count");
    public static final Keva LIZLLL = Keva.getRepo("keva_refuse_upload_contact_times");
    public static final Keva LJ = Keva.getRepo("keva_max_refuse_times");

    public static String LIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    public static long LIZIZ() {
        String strLIZ = LIZ();
        if (!StringsKt__StringsKt.isBlank(strLIZ)) {
            return LIZIZ.getLong(strLIZ, 0L);
        }
        return LIZIZ.getLong("keva_upload_contacts_notice_last_show_time_did", 0L);
    }

    public static int LIZJ() {
        if (TextUtils.isEmpty(LIZ())) {
            return 0;
        }
        int iLIZ = ContactsDialogClickRefuseMaxTimes.LIZ();
        Keva keva = LJ;
        if (iLIZ != keva.getInt(LIZ(), -1)) {
            keva.storeInt(LIZ(), ContactsDialogClickRefuseMaxTimes.LIZ());
            LIZLLL.clear();
        }
        return LIZLLL.getInt(LIZ(), 0);
    }
}
