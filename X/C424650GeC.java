package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424650GeC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "back";
            }
            if (num.intValue() == 1) {
                return "front";
            }
            return "unknown";
        }
        return "unknown";
    }

    public static void LIZIZ(String str, String str2, EventMapBuilder eventMapBuilder) {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (str != null) {
            str3 = str;
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("unknown");
        if (str3 != null && str3.length() != 0) {
            listMutableListOf.clear();
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                listMutableListOf.add(LIZ(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it2.next())));
            }
        }
        eventMapBuilder.appendParam("camera_direction", listMutableListOf);
    }
}
