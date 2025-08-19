package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.01yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C550501yW {
    public static final List<String> LIZ(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            Intrinsics.checkNotNull(string);
            arrayList.add(string);
        }
        return arrayList;
    }
}
