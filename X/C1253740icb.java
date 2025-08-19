package X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0icb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253740icb {
    public static List<C1253730ica> LIZ;

    public static List LIZ() {
        List<C1253730ica> arrayList;
        if (LIZ == null) {
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                arrayList = CollectionsKt___CollectionsKt.toList(c1253790icg.LJIIIZ());
            } else {
                arrayList = new ArrayList<>();
            }
            LIZ = arrayList;
        }
        return LIZ;
    }

    public static String LIZIZ(Bundle bundle, String str, String str2) {
        List<C1253730ica> listLIZ = LIZ();
        if (listLIZ == null) {
            Intrinsics.throwNpe();
        }
        for (C1253730ica c1253730ica : listLIZ) {
            if (Intrinsics.areEqual(c1253730ica.LIZJ(), str)) {
                if (c1253730ica.LJ()) {
                    if (bundle != null) {
                        for (String str3 : bundle.keySet()) {
                            if (Intrinsics.areEqual(str3, c1253730ica.LIZLLL())) {
                                String string = bundle.getString(str3, "");
                                Intrinsics.checkExpressionValueIsNotNull(string, "extra.getString(key, \"\")");
                                return string;
                            }
                        }
                    }
                } else if (str2 != null) {
                    return str2;
                }
                return "";
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
