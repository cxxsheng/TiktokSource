package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C413901cU {
    public static final String LIZ(List<TextExtraStruct> list) {
        String hashTagName;
        String hashTagName2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
            if (textExtraStruct != null && textExtraStruct.getType() == 1 && (hashTagName2 = textExtraStruct.getHashTagName()) != null && hashTagName2.length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct2 = (TextExtraStruct) it.next();
            if (textExtraStruct2 != null) {
                hashTagName = textExtraStruct2.getHashTagName();
            } else {
                hashTagName = null;
            }
            arrayList2.add(hashTagName);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }
}
