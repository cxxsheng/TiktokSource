package X;

import com.bytedance.bdauditsdkbase.core.problemscan.InfoReason;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Wee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832610Wee {
    public static C832620Wef LIZ(String str, String str2) {
        List listSplit$default;
        Object objFirst;
        if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null)) == null || listSplit$default.size() < 4) {
            return null;
        }
        if (listSplit$default != null) {
            objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) listSplit$default);
        } else {
            objFirst = null;
        }
        if (!Intrinsics.areEqual(objFirst, InfoReason.ExitFromApi.name()) && !Intrinsics.areEqual(objFirst, InfoReason.ExitFromTaskRemove.name())) {
            if (!Intrinsics.areEqual(objFirst, InfoReason.Enter.name())) {
                return null;
            }
            return new C832620Wef(StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1)), null, StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2)), str, (String) CollectionsKt___CollectionsKt.first(listSplit$default), (String) listSplit$default.get(3), 4);
        }
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(listSplit$default), InfoReason.ExitFromTaskRemove.name())) {
            C832730Weq.LIZ("decode ExitFromTaskRemove");
        }
        return new C832620Wef(null, StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2)), null, str, (String) CollectionsKt___CollectionsKt.first(listSplit$default), (String) listSplit$default.get(3), 10);
    }
}
