package com.bytedance.android.ecom.arch.slice.utils;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SlcVersionUtil {
    public static final SlcVersionUtil INSTANCE = new SlcVersionUtil();

    public final String normalizeVersion(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listSplit$default);
            while (arrayList.size() < 3) {
                arrayList.add("0");
            }
            if (arrayList.size() > 3) {
                arrayList.subList(0, 3);
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ".", null, null, 0, null, null, 62, null);
        }
        return "0.0.0";
    }

    public final int version2Number(String str) {
        Object obj;
        Object obj2;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function1<String, Integer>() { // from class: com.bytedance.android.ecom.arch.slice.utils.SlcVersionUtil.version2Number.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(String str2) {
                return Integer.valueOf(invoke2(str2));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2(String str2) {
                Object obj3;
                if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                    return 0;
                }
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                if (intOrNull == null) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SERVER, false, 2, (Object) null)) {
                        return 0;
                    }
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                    if (CollectionsKt__CollectionsKt.getLastIndex(listSplit$default) >= 0) {
                        obj3 = listSplit$default.get(0);
                    } else {
                        obj3 = "0";
                    }
                    Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj3);
                    if (intOrNull2 == null) {
                        return 0;
                    }
                    return intOrNull2.intValue();
                }
                return intOrNull.intValue();
            }
        };
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        Object obj3 = "0";
        if (CollectionsKt__CollectionsKt.getLastIndex(listSplit$default) < 0) {
            obj = "0";
        } else {
            obj = listSplit$default.get(0);
        }
        int iInvoke2 = anonymousClass1.invoke2((String) obj);
        if (1 > CollectionsKt__CollectionsKt.getLastIndex(listSplit$default)) {
            obj2 = "0";
        } else {
            obj2 = listSplit$default.get(1);
        }
        int iInvoke22 = anonymousClass1.invoke2((String) obj2);
        if (2 <= CollectionsKt__CollectionsKt.getLastIndex(listSplit$default)) {
            obj3 = listSplit$default.get(2);
        }
        return (iInvoke2 * 10000) + (iInvoke22 * 100) + anonymousClass1.invoke2((String) obj3);
    }
}
