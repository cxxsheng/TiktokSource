package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908080Zd5 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, C908070Zd4> LIZ = new LinkedHashMap();

    public final Map<String, C908070Zd4> LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            for (Map.Entry entry2 : ((LinkedHashMap) ((C908070Zd4) entry.getValue()).LIZIZ).entrySet()) {
                arrayList.add(CollectionsKt__CollectionsKt.arrayListOf(entry.getKey(), entry2.getKey(), entry2.getValue()));
            }
        }
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList);
        Intrinsics.checkNotNull(json);
        return json;
    }

    public final void LIZIZ(Object value, String nameSpace, String key) {
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C908070Zd4 c908070Zd4 = (C908070Zd4) ((LinkedHashMap) this.LIZ).get(nameSpace);
        if (c908070Zd4 != null) {
            if (value instanceof String) {
                c908070Zd4.LIZIZ.put(key, value);
                return;
            } else {
                c908070Zd4.LIZIZ.put(key, GsonProtectorUtils.toJson(GsonHelper.get(), value));
                return;
            }
        }
        C908070Zd4 c908070Zd42 = new C908070Zd4();
        if (value instanceof String) {
            c908070Zd42.LIZIZ.put(key, value);
        } else {
            c908070Zd42.LIZIZ.put(key, GsonProtectorUtils.toJson(GsonHelper.get(), value));
        }
        this.LIZ.put(nameSpace, c908070Zd42);
    }
}
