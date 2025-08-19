package X;

import Y.AComparatorS817S0100000_38;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.115P, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115P {
    public static boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static List LIZJ(String keyWord, List users) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(keyWord) && (!users.isEmpty())) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = keyWord.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int length = keyWord.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = keyWord.charAt(i);
                if (Character.isUpperCase(cCharAt) || Character.isLowerCase(cCharAt)) {
                    String strLIZ = C115F.LIZ(keyWord);
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    keyWord = strLIZ.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(keyWord, "toLowerCase(...)");
                    break;
                }
            }
            Iterator it = users.iterator();
            while (it.hasNext()) {
                LocalBasicUser localBasicUser = (LocalBasicUser) it.next();
                if (!TextUtils.isEmpty(localBasicUser.getRemarkName()) && (LIZ(localBasicUser.getRemarkName(), lowerCase) || LIZ(localBasicUser.getRemarkNamePinYinInitial(), lowerCase) || LIZIZ(localBasicUser.getRemarkName(), localBasicUser.getRemarkNamePinYin(), lowerCase, keyWord))) {
                    localBasicUser.setSearchType(3);
                    arrayList.add(localBasicUser);
                } else if (!TextUtils.isEmpty(localBasicUser.getNickName()) && (LIZ(localBasicUser.getNickName(), lowerCase) || LIZ(localBasicUser.getNickNamePinYinInitial(), lowerCase) || LIZIZ(localBasicUser.getNickName(), localBasicUser.getNickNamePinYin(), lowerCase, keyWord))) {
                    localBasicUser.setSearchType(2);
                    arrayList.add(localBasicUser);
                } else if (!TextUtils.isEmpty(localBasicUser.getUniqueId())) {
                    if (LIZ(localBasicUser.getUniqueId(), lowerCase)) {
                        localBasicUser.setSearchType(1);
                        arrayList.add(localBasicUser);
                    }
                } else if (!TextUtils.isEmpty(localBasicUser.getShortId()) && LIZ(localBasicUser.getShortId(), lowerCase)) {
                    localBasicUser.setSearchType(1);
                    arrayList.add(localBasicUser);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList, new AComparatorS817S0100000_38(AFLambdaS451S0000000_38.get$arr$(12), 1));
        }
        return arrayList;
    }

    public static boolean LIZIZ(String str, String str2, String str3, String str4) {
        boolean z;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3.length() == 0 || TextUtils.isEmpty(str4)) {
            return false;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str3, false, 2, (Object) null)) {
            return true;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str4, false, 2, (Object) null)) {
            char[] charArray = str3.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            int i = 0;
            int i2 = 0;
            for (char c : charArray) {
                if (!Character.isUpperCase(c) && !Character.isLowerCase(c)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (i > i2) {
                        String strSubstring = str3.substring(i2, i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strSubstring, false, 2, (Object) null)) {
                            return false;
                        }
                    }
                    i++;
                    i2 = i;
                } else if (i == str3.length() - 1) {
                    String strSubstring2 = str3.substring(i2, i + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strSubstring2, false, 2, (Object) null)) {
                        return false;
                    }
                } else {
                    i++;
                }
            }
            return true;
        }
        return false;
    }
}
