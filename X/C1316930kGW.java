package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316930kGW {
    public static final String LIZIZ() {
        if (C501500Jer.LIZ) {
            return AccountProxyService.userService().getFastLocalUser().LJ();
        }
        return AccountProxyService.userService().getCurUser().getUid();
    }

    public static final String LIZJ() {
        String strLIZIZ;
        if (C501500Jer.LIZ) {
            C0VVW fastLocalUser = AccountProxyService.userService().getFastLocalUser();
            if (fastLocalUser != null) {
                strLIZIZ = fastLocalUser.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            return LIZ(strLIZIZ);
        }
        return LJII(AccountProxyService.userService().getCurUser());
    }

    public static final void LJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static final void LJFF(Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static final String LJII(User user) {
        String secUid;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        return LIZ(secUid);
    }

    public static final String LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("##");
            sb.append(str);
            sb.append("##");
            return StringBuilderCache.release(sb);
        }
        return "##null##";
    }

    public static final long LJI(Integer num) {
        if (num != null) {
            num.intValue();
            return TimeUnit.MILLISECONDS.convert(num.intValue(), TimeUnit.MINUTES);
        }
        return 0L;
    }

    public static final boolean LIZLLL(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Calendar.getInstance().setTime(date);
        return !SetsKt__SetsKt.setOf((Object[]) new Integer[]{7, 1}).contains(Integer.valueOf(r4.get(7)));
    }
}
