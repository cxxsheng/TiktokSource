package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;

@ABKey("nearby_c2_diamond_api_icon_preload_config")
/* renamed from: X.01Xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390901Xc {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, Map<String, Object>> LIZ;
    public static final Map<String, Map<String, Map<String, Object>>> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LIZIZ = (Map) ABManager.getInstance().getValueSafely(true, "nearby_c2_diamond_api_icon_preload_config", 31744, Map.class, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0021 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.lang.String r7) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>>> r0 = X.C390901Xc.LIZIZ
            r6 = 0
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r0.get(r7)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L5f
            java.util.Collection r0 = r0.values()
            if (r0 == 0) goto L5f
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = r4.next()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L59
            java.lang.String r0 = "max_count"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L59
            java.lang.Integer r3 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt.toInt(r0)
        L3b:
            java.lang.String r0 = "path_script"
            java.lang.Object r2 = r1.get(r0)
        L42:
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L21
            X.01Xd r1 = new X.01Xd
            if (r3 == 0) goto L55
            int r0 = r3.intValue()
        L4e:
            r1.<init>(r0, r2)
            r5.add(r1)
            goto L21
        L55:
            r0 = 2147483647(0x7fffffff, float:NaN)
            goto L4e
        L59:
            r3 = r6
            if (r1 != 0) goto L3b
            r2 = r6
            goto L42
        L5e:
            return r5
        L5f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C390901Xc.LIZ(java.lang.String):java.util.List");
    }
}
