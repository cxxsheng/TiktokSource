package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489401of {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(Set<? extends Object> set) {
        HashSet hashSet = (HashSet) set;
        if (hashSet.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = set.size();
        for (int i = 0; i < size; i++) {
            sb.append(CollectionsKt___CollectionsKt.elementAt(set, i).toString());
            if (i < hashSet.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
