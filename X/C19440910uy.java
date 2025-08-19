package X;

import com.bytedance.contactsKit.internal.bean.ContactUploadBean;
import com.bytedance.contactsKit.internal.cache.UserContactRelatedStorage;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19440910uy {
    public static UserContactRelatedStorage LIZ;
    public static final C19440910uy LIZIZ = new C19440910uy();

    public final synchronized void LIZ() {
        Boolean bool;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("closeUserDb: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            } else {
                throw new RuntimeException("closeUserDb: current in main thread!");
            }
        }
        C19441210v1.LIZIZ.LIZ();
    }

    public final synchronized boolean LIZIZ(boolean z) {
        String str;
        Object obj = null;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("refreshMemoryCache: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                obj = contactsInitParamsLIZ.LIZJ;
            }
            if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
                return false;
            }
            throw new RuntimeException("refreshMemoryCache: current in main thread!");
        }
        if (C19440310us.LIZIZ()) {
            String strLIZIZ = C194857115g.LIZJ.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshMemoryCache: force=");
            sb.append(z);
            sb.append(", relatedStorageUser?.uid=");
            UserContactRelatedStorage userContactRelatedStorage = LIZ;
            if (userContactRelatedStorage != null) {
                str = userContactRelatedStorage.LIZLLL;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", currentUid=");
            sb.append(strLIZIZ);
            C194855115e.LIZ(StringBuilderCache.release(sb));
            if (!z) {
                UserContactRelatedStorage userContactRelatedStorage2 = LIZ;
                if (userContactRelatedStorage2 != null) {
                    obj = userContactRelatedStorage2.LIZLLL;
                }
                if (!(!Intrinsics.areEqual(obj, strLIZIZ))) {
                    return true;
                }
            }
            UserContactRelatedStorage userContactRelatedStorage3 = LIZ;
            if (userContactRelatedStorage3 != null) {
                userContactRelatedStorage3.LIZIZ();
            }
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            UserContactRelatedStorage userContactRelatedStorage4 = new UserContactRelatedStorage(strLIZIZ);
            LIZ = userContactRelatedStorage4;
            return userContactRelatedStorage4.LIZ();
        }
        UserContactRelatedStorage userContactRelatedStorage5 = LIZ;
        if (userContactRelatedStorage5 != null) {
            userContactRelatedStorage5.LIZIZ();
        }
        LIZ = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshMemoryCache: force ");
        sb2.append(z);
        sb2.append(", skip");
        C194855115e.LIZ(StringBuilderCache.release(sb2));
        return false;
    }

    public final synchronized void LIZJ(String str, List<ContactUploadBean> list, List<String> list2) {
        UserContactRelatedStorage userContactRelatedStorage;
        String str2;
        Object obj = null;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("saveContactRelatedContent: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                obj = contactsInitParamsLIZ.LIZJ;
            }
            if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
                return;
            } else {
                throw new RuntimeException("saveContactRelatedContent: current in main thread!");
            }
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str) && list2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveContactRelatedContent: ");
            ArrayList arrayList = (ArrayList) list;
            sb.append(arrayList.size());
            C194855115e.LIZ(StringBuilderCache.release(sb));
            if (arrayList.size() != list2.size()) {
                return;
            }
            int iMin = Math.min(arrayList.size(), list2.size());
            ArrayList arrayList2 = new ArrayList();
            Regex regex = new Regex("\\s");
            for (int i = 0; i < iMin; i++) {
                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                if (str3 == null) {
                    str3 = "";
                }
                ContactUploadBean contactUploadBean = (ContactUploadBean) arrayList.get(i);
                if ((!StringsKt__StringsKt.isBlank(str3)) && !contactUploadBean.isNameSameToNumber(regex)) {
                    String name = contactUploadBean.getName();
                    List<String> phoneNumber = contactUploadBean.getPhoneNumber();
                    if (phoneNumber != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.getOrNull(phoneNumber, 0);
                    } else {
                        str2 = null;
                    }
                    arrayList2.add(new C19440410ut(str3, name, str2));
                }
            }
            UserContactRelatedStorage userContactRelatedStorage2 = LIZ;
            if (userContactRelatedStorage2 != null) {
                obj = userContactRelatedStorage2.LIZLLL;
            }
            if (Intrinsics.areEqual(obj, str)) {
                userContactRelatedStorage = LIZ;
                if (userContactRelatedStorage == null) {
                    Intrinsics.throwNpe();
                }
            } else {
                userContactRelatedStorage = new UserContactRelatedStorage(str);
            }
            userContactRelatedStorage.LIZLLL(arrayList2);
            if (LIZ == null) {
                LIZ = userContactRelatedStorage;
            }
        }
    }
}
