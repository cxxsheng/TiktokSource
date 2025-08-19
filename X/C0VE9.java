package X;

import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.shared.AccountExtraData;
import com.ss.android.ugc.aweme.account.shared.writer.PhoneInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VE9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE9 {
    public static final ShareInfo LIZ(C0VE7 c0ve7) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(c0ve7, "<this>");
        C0VED c0ved = c0ve7.LIZ;
        int i2 = 0;
        if (c0ved != null) {
            i = c0ved.LJ;
            i2 = c0ved.LJFF;
        } else {
            i = 0;
        }
        String str5 = c0ve7.LIZIZ;
        PhoneInfo phoneInfo = null;
        if (c0ved != null) {
            str = c0ved.LIZLLL;
            str2 = c0ved.LJI;
            str3 = c0ved.LJIIIIZZ;
            str4 = c0ved.LJII;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        AccountExtraData accountExtraData = c0ve7.LIZJ;
        if (accountExtraData != null) {
            phoneInfo = accountExtraData.getPhoneInfo();
        }
        return new ShareInfo(i, i2, str5, str, str2, str3, str4, phoneInfo);
    }
}
