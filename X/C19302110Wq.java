package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.friendlist.RelationType;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19302110Wq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(User user, Integer num) {
        if (user != null && num != null) {
            num.intValue();
            if (num.intValue() == RelationType.USER_NOT_SEE.getValue()) {
                user.userNotSee = 1;
                return;
            }
            if (num.intValue() == RelationType.USER_NOT_SHOW.getValue()) {
                user.userNotShow = 2;
                return;
            }
            if (num.intValue() == RelationType.NOT_SEE_DAILY.getValue()) {
                C192188100p.LIZIZ(user, 2, 1);
                return;
            }
            if (num.intValue() != RelationType.NOT_SHOW_DAILY.getValue()) {
                return;
            }
            C192188100p.LIZIZ(user, 1, 1);
        }
    }

    public static String LIZ(Context context, User user, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (user == null) {
            return "";
        }
        if (z && C19362310iI.LIZIZ.LJJII()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (user.userNotShow == 2) {
            if (z2 && C192188100p.LIZ(1, user) == 1) {
                String string = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LJIILIIL(user));
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user));
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (z2 && C192188100p.LIZ(1, user) == 1) {
            String string3 = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user));
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (user.userNotSee == 1) {
            if (z2 && C192188100p.LIZ(2, user) == 1) {
                String string4 = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LJIIJ(user));
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            String string5 = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user));
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (!z2 || C192188100p.LIZ(2, user) != 1) {
            return "";
        }
        String string6 = context.getString(R.string.__res_0x7f113361, AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user));
        Intrinsics.checkNotNull(string6);
        return string6;
    }
}
