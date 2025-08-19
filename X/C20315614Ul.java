package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;

/* renamed from: X.14Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20315614Ul {
    @JvmStatic
    public static List LIZ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(new C20315714Um(JSONArrayProtectorUtils.getString(jSONArray, i), null));
        }
        return arrayList;
    }
}
