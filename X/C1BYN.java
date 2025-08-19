package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.1BYN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYN {
    public static final C1BYN LIZ = new C1BYN();

    public static UrlModel LIZ(String str) {
        if (!(!TextUtils.isEmpty(str)) || str == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
        return urlModel;
    }

    public static boolean LIZIZ(AbstractC2210941BYj abstractC2210941BYj) {
        String str;
        CharSequence charSequence;
        String str2;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        if (abstractC2210941BYj == null) {
            return false;
        }
        if (abstractC2210941BYj instanceof C1BYS) {
            C1BYS c1bys = (C1BYS) abstractC2210941BYj;
            String str3 = c1bys.LIZ;
            if (str3 != null && str3.length() != 0 && (charSequence4 = c1bys.LIZIZ) != null && charSequence4.length() != 0) {
                return true;
            }
        } else if (abstractC2210941BYj instanceof C1BYR) {
            C1BYR c1byr = (C1BYR) abstractC2210941BYj;
            String str4 = c1byr.LIZ;
            if (str4 != null && str4.length() != 0 && (charSequence3 = c1byr.LIZIZ) != null && charSequence3.length() != 0 && (c1byr.LIZJ != null || c1byr.LIZLLL != null)) {
                return true;
            }
        } else if (abstractC2210941BYj instanceof C1BYQ) {
            C1BYQ c1byq = (C1BYQ) abstractC2210941BYj;
            String str5 = c1byq.LIZ;
            if (str5 != null && str5.length() != 0 && (str2 = c1byq.LIZIZ) != null && str2.length() != 0 && (charSequence2 = c1byq.LIZJ) != null && charSequence2.length() != 0 && (c1byq.LIZLLL != null || c1byq.LJ != null)) {
                return true;
            }
        } else if (abstractC2210941BYj instanceof C1BYP) {
            C1BYP c1byp = (C1BYP) abstractC2210941BYj;
            String str6 = c1byp.LIZ;
            if (str6 != null && str6.length() != 0 && (str = c1byp.LIZIZ) != null && str.length() != 0 && (charSequence = c1byp.LIZJ) != null && charSequence.length() != 0 && (c1byp.LJ != null || c1byp.LJFF != null)) {
                return true;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return false;
    }
}
