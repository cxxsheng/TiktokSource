package X;

import Y.AComparatorS72S0000000_19;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCD {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Bundle bundle, C0VB8 c0vb8) {
        boolean zAreEqual;
        if (bundle != null) {
            zAreEqual = Intrinsics.areEqual(bundle.get("is_switching_account"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || ((c0vb8 != null && c0vb8.e) || bundle == null || !Intrinsics.areEqual(bundle.get("auto_fill_phone_number"), Boolean.TRUE))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static PhoneNumberUtil.PhoneNumber LIZ(C0VB8 c0vb8, FragmentActivity fragmentActivity) {
        ?? EmptyList;
        BaseLoginMethod baseLoginMethod;
        Object next;
        PhoneNumberUtil.PhoneNumber phoneNumberClone;
        Intent intent;
        LoginMethodManager.LIZ.getClass();
        if (LoginMethodManager.LJIIIIZZ()) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(LoginMethodManager.LIZJ, new AComparatorS72S0000000_19(21));
            EmptyList = new ArrayList();
            for (Object obj : listSortedWith) {
                BaseLoginMethod baseLoginMethod2 = (BaseLoginMethod) obj;
                if (!baseLoginMethod2.isExpiredWithExpirationDate(2, 0, 0) && baseLoginMethod2.getUid().length() > 0) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.isEmpty()) {
            baseLoginMethod = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
        } else {
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(EmptyList, new AComparatorS72S0000000_19(70));
            baseLoginMethod = (BaseLoginMethod) listSortedWith2.get(0);
            if (!(baseLoginMethod instanceof PhoneLoginMethod)) {
                String uid = baseLoginMethod.getUid();
                Iterator it = listSortedWith2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        BaseLoginMethod baseLoginMethod3 = (BaseLoginMethod) next;
                        if (Intrinsics.areEqual(baseLoginMethod3.getUid(), uid) && (baseLoginMethod3 instanceof PhoneLoginMethod)) {
                            PhoneLoginMethod phoneLoginMethod = (PhoneLoginMethod) baseLoginMethod3;
                            if (phoneLoginMethod.getPhoneNumber().getCountryCode() == 86 && PhoneNumberUtil.LJ(phoneLoginMethod.getPhoneNumber())) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                baseLoginMethod = (BaseLoginMethod) next;
                if (baseLoginMethod == null) {
                    baseLoginMethod = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
                }
            }
        }
        Intrinsics.checkNotNullParameter(baseLoginMethod, "baseLoginMethod");
        if (baseLoginMethod instanceof PhoneLoginMethod) {
            PhoneLoginMethod phoneLoginMethod2 = (PhoneLoginMethod) baseLoginMethod;
            if (phoneLoginMethod2.getPhoneNumber().getCountryCode() == 86 && PhoneNumberUtil.LJ(phoneLoginMethod2.getPhoneNumber()) && (phoneNumberClone = PhoneNumberUtil.PhoneNumber.clone(phoneLoginMethod2.getPhoneNumber())) != null) {
                if (phoneNumberClone.getNationalNumber() > 0) {
                    if (c0vb8 != null) {
                        c0vb8.c = BaseLoginMethod.isExpiredWithExpirationDate$default(baseLoginMethod, 0, 6, 0, 5, null);
                    }
                    if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
                        intent.putExtra("keep_last_login_method", true);
                    }
                }
                return phoneNumberClone;
            }
        }
        return null;
    }
}
