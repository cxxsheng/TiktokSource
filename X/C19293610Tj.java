package X;

import android.widget.TextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10Tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19293610Tj {
    public String LIZ = "";
    public boolean LIZIZ;

    public static int LIZ(Aweme aweme, User user) {
        if (user == null) {
            return 1;
        }
        if (IMProxy.get().isImReduction()) {
            return 2;
        }
        if (user.isGovMediaVip()) {
            return 3;
        }
        if (!C192374107t.LIZLLL(user) && !user.isBusinessAccount()) {
            if (ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "Employee") && SettingsManager.getInstance().getBooleanValue("is_enable_employee_chat_button", false)) {
                return 4;
            }
            if (aweme == null || !C1975207hj.LIZ(aweme)) {
                return 0;
            }
            return 5;
        }
        return 4;
    }

    public final void LIZIZ(TextView textView, String str) {
        String string = str;
        if (textView == null) {
            return;
        }
        this.LIZIZ = false;
        if (string == null) {
            string = "";
        }
        if (StringsKt__StringsKt.isBlank(string)) {
            string = textView.getContext().getString(R.string.__res_0x7f113c5c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        C10RI.LJJI(textView, R.drawable.__res_0x7f085043, string, string, true, 10.0f, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
    }

    public final void LIZJ(TextView textView, User user, String str) {
        if (textView != null) {
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            if ((!StringsKt__StringsKt.isBlank(this.LIZ)) && (!StringsKt__StringsKt.isBlank(uid)) && !Intrinsics.areEqual(this.LIZ, uid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trackUser uid change -> ");
                sb.append(this.LIZ);
                sb.append(" -> ");
                sb.append(uid);
                RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
                RelationLog.i("relation_interaction", "clearData");
                this.LIZIZ = false;
            }
            this.LIZ = uid;
            LIZIZ(textView, str);
        }
    }
}
