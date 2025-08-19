package X;

import Y.AComparatorS62S0000000_8;
import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397360FbH {
    public static C397360FbH LIZ;

    public static C397360FbH LJFF() {
        if (LIZ == null) {
            synchronized (C397360FbH.class) {
                if (LIZ == null) {
                    LIZ = new C397360FbH();
                }
            }
        }
        return LIZ;
    }

    public static List LJ(String str) {
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ()) {
            C0FS5 c0fs5 = C0FS5.LIZ;
            List listLIZ = C381270EqQ.LIZ();
            c0fs5.getClass();
            return C0FS5.LIZJ(str, listLIZ, null);
        }
        C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
        String strLJIIIZ = C194974119t.LJIIIZ();
        c194974119tLJIILLIIL.getClass();
        return C194974119t.LJIJ(strLJIIIZ, str, null);
    }

    public static boolean LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(str2)) {
            return true;
        }
        return false;
    }

    public static IMUser LIZJ(IMContact iMContact, String str) {
        if (iMContact instanceof IMUser) {
            return (IMUser) iMContact;
        }
        if (iMContact instanceof IMConversation) {
            return LIZLLL((IMConversation) iMContact, str);
        }
        return null;
    }

    public static IMUser LIZLLL(IMConversation iMConversation, String source) {
        if (iMConversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            long jLJ = C1754620veT.LJ(iMConversation.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLJ);
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(iMConversation.getConversationId());
            Intrinsics.checkNotNullParameter(source, "source");
            c0ff8.LIZ.LJ = source;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            return IMUserRepository.LJJIFFI(c0ff8.LIZ);
        }
        return null;
    }

    public static boolean LIZIZ(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str4)) {
            if (str2.contains(str3)) {
                return true;
            }
            if (str2.contains(str4)) {
                int i = 0;
                int i2 = 0;
                for (char c : str3.toCharArray()) {
                    if (C194978119x.LJIIIZ(c)) {
                        if (i > i2 && !str.contains(str3.substring(i2, i))) {
                            return false;
                        }
                        i++;
                        i2 = i;
                    } else if (i == str3.length() - 1) {
                        if (!str.contains(str3.substring(i2, i + 1))) {
                            return false;
                        }
                    } else {
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static List LJI(String str, List list, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty() && !TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                if (C194978119x.LJIIIZ(str.charAt(i))) {
                    str = C194978119x.LJ(str).toLowerCase();
                    break;
                }
                i++;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMUser iMUser = (IMUser) it.next();
                if (z || iMUser.getType() == 0 || iMUser.getType() == 3) {
                    if (z3 && iMUser.isRedPhoneNumber()) {
                        iMUser.setSearchType(0);
                        arrayList.add(iMUser);
                    } else if (!TextUtils.isEmpty(UExKt.LIZJ(iMUser)) && (LIZ(UExKt.LIZJ(iMUser), lowerCase) || LIZ(iMUser.getRemarkInitial(), lowerCase) || LIZIZ(UExKt.LIZJ(iMUser), iMUser.getRemarkPinyin(), lowerCase, str))) {
                        iMUser.setSearchType(5);
                        arrayList.add(iMUser);
                    } else if (!TextUtils.isEmpty(iMUser.getContactName()) && (LIZ(iMUser.getContactName(), lowerCase) || LIZ(iMUser.getContactNameInitial(), lowerCase) || LIZIZ(iMUser.getContactName(), iMUser.getContactNamePinyin(), lowerCase, str))) {
                        iMUser.setSearchType(2);
                        arrayList.add(iMUser);
                    } else if (!TextUtils.isEmpty(iMUser.getNickName()) && (LIZ(iMUser.getNickName(), lowerCase) || LIZ(iMUser.getNickNameInitial(), lowerCase) || LIZIZ(iMUser.getNickName(), iMUser.getNickNamePinyin(), lowerCase, str))) {
                        iMUser.setSearchType(3);
                        arrayList.add(iMUser);
                    } else if (!TextUtils.isEmpty(iMUser.getUniqueId())) {
                        if (LIZ(iMUser.getUniqueId(), lowerCase)) {
                            iMUser.setSearchType(1);
                            arrayList.add(iMUser);
                        }
                    } else if (LIZ(iMUser.getShortId(), lowerCase)) {
                        iMUser.setSearchType(1);
                        arrayList.add(iMUser);
                    }
                }
            }
        }
        if (z2 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new AComparatorS62S0000000_8(15));
        }
        return arrayList;
    }
}
