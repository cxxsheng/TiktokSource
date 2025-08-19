package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.115s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194869115s {
    public static final IUserService LIZ = UserService.LJJLIIIJ();
    public static final IExternalContactService LIZIZ;

    static {
        IExternalContactService contactService = IMProxy.get().getContactService();
        Intrinsics.checkNotNullExpressionValue(contactService, "<get-contactService>(...)");
        LIZIZ = contactService;
    }

    public static final boolean LIZIZ(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static List LIZ(String keyword, List users) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ArrayList arrayList = new ArrayList();
        if (!users.isEmpty() && !TextUtils.isEmpty(keyword)) {
            String lowerCase = keyword.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Iterator it = users.iterator();
            while (it.hasNext()) {
                SummonFriendItem summonFriendItem = (SummonFriendItem) it.next();
                User user = summonFriendItem.getUser();
                if (user != null) {
                    String remarkName = user.getRemarkName();
                    String str = "";
                    if (remarkName == null) {
                        remarkName = "";
                    }
                    IExternalContactService iExternalContactService = LIZIZ;
                    String strConvertChineseToPinyin = iExternalContactService.convertChineseToPinyin(remarkName);
                    String contactName = user.getContactName();
                    if (contactName == null) {
                        contactName = "";
                    }
                    String strConvertChineseToPinyin2 = iExternalContactService.convertChineseToPinyin(contactName);
                    String nickname = user.getNickname();
                    if (nickname == null) {
                        nickname = "";
                    }
                    String strConvertChineseToPinyin3 = iExternalContactService.convertChineseToPinyin(nickname);
                    if (!LIZIZ(remarkName, lowerCase) && !LIZIZ(strConvertChineseToPinyin, lowerCase)) {
                        if ((!TextUtils.isEmpty(contactName) && LIZIZ(contactName, lowerCase)) || (!TextUtils.isEmpty(strConvertChineseToPinyin2) && LIZIZ(strConvertChineseToPinyin2, lowerCase))) {
                            arrayList.add(summonFriendItem);
                        } else if ((!TextUtils.isEmpty(nickname) && LIZIZ(nickname, lowerCase)) || (!TextUtils.isEmpty(strConvertChineseToPinyin3) && LIZIZ(strConvertChineseToPinyin3, lowerCase))) {
                            arrayList.add(summonFriendItem);
                        } else {
                            if (!TextUtils.isEmpty(user.getUniqueId())) {
                                String uniqueId = user.getUniqueId();
                                if (uniqueId == null) {
                                    uniqueId = "";
                                }
                                if (LIZIZ(uniqueId, lowerCase)) {
                                    arrayList.add(summonFriendItem);
                                }
                            }
                            if (!TextUtils.isEmpty(user.getShortId())) {
                                String shortId = user.getShortId();
                                if (shortId != null) {
                                    str = shortId;
                                }
                                if (LIZIZ(str, lowerCase)) {
                                    arrayList.add(summonFriendItem);
                                }
                            }
                        }
                    } else {
                        arrayList.add(summonFriendItem);
                    }
                }
            }
        }
        return arrayList;
    }
}
