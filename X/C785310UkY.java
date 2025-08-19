package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0UkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785310UkY {
    public static final <T> List<T> LIZ(JSONArray jSONArray, Function1<Object, ? extends T> cb) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(cb, "cb");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            Intrinsics.checkNotNullExpressionValue(objOpt, "opt(i)");
            arrayList.add(cb.invoke(objOpt));
        }
        return arrayList;
    }
}
