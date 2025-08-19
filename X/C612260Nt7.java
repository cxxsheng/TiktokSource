package X;

import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Nt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612260Nt7 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Integer num, String enterFrom, String authorId, String secAuthorId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        try {
            return LIZ(num, WindowSettingKeys.getPUBLIC_REPUTATION_SCHEMA(), enterFrom, authorId, secAuthorId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.set.WindowSettingKeys$PublicReputationSchema", "getPublicReputationSchema", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZ(Integer num, String schema, String enterFrom, String authorId, String secAuthorId) {
        String string;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(schema, "enter_from_placeholder", enterFrom, false, 4, (Object) null), "author_uid_placeholder", authorId, false, 4, (Object) null), "sec_author_id_placeholder", secAuthorId, false, 4, (Object) null);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        return StringsKt__StringsJVMKt.replace$default(strReplace$default, "follow_status_placeholder", string, false, 4, (Object) null);
    }
}
