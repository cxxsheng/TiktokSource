package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.ExtTargetValueData;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14V6, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14V6 {
    public static final /* synthetic */ C14V6 LIZ = new C14V6();

    public static InterfaceC1729880v0Z LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "string")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V4
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    if (obj == null) {
                        return false;
                    }
                    String string = obj.toString();
                    int iHashCode = operation.hashCode();
                    if (iHashCode != -567445985) {
                        if (iHashCode != 61) {
                            if (iHashCode == 1084 && operation.equals("!=")) {
                                return !Intrinsics.areEqual(string, targetValue);
                            }
                        } else if (operation.equals("=")) {
                            return Intrinsics.areEqual(string, targetValue);
                        }
                    } else if (operation.equals("contains")) {
                        return StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) targetValue, false, 2, (Object) null);
                    }
                    return false;
                }
            };
        }
        if (Intrinsics.areEqual(type, "number")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V3
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Double doubleOrNull;
                    Double doubleOrNull2;
                    Double doubleOrNull3;
                    Double doubleOrNull4;
                    Double doubleOrNull5;
                    Double doubleOrNull6;
                    Double doubleOrNull7;
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    boolean z = false;
                    if (obj != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(obj.toString())) != null) {
                        double dDoubleValue = doubleOrNull.doubleValue();
                        int iHashCode = operation.hashCode();
                        if (iHashCode != -1799013732) {
                            if (iHashCode != -216634360) {
                                if (iHashCode != 1084) {
                                    if (iHashCode != 1921) {
                                        if (iHashCode != 1983) {
                                            switch (iHashCode) {
                                                case 60:
                                                    if (!operation.equals("<") || (doubleOrNull5 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null || dDoubleValue >= doubleOrNull5.doubleValue()) {
                                                        return false;
                                                    }
                                                    return true;
                                                case 61:
                                                    if (!operation.equals("=") || (doubleOrNull6 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null || dDoubleValue != doubleOrNull6.doubleValue()) {
                                                        return false;
                                                    }
                                                    return true;
                                                case BaseNotice.CREATOR /* 62 */:
                                                    if (!operation.equals(">") || (doubleOrNull7 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null || dDoubleValue <= doubleOrNull7.doubleValue()) {
                                                        return false;
                                                    }
                                                    return true;
                                            }
                                        }
                                        if (!operation.equals(">=") || (doubleOrNull4 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null || dDoubleValue < doubleOrNull4.doubleValue()) {
                                            return false;
                                        }
                                        return true;
                                    }
                                    if (!operation.equals("<=") || (doubleOrNull3 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null || dDoubleValue > doubleOrNull3.doubleValue()) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (!operation.equals("!=") || (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(targetValue)) == null) {
                                    return false;
                                }
                                if (dDoubleValue == doubleOrNull2.doubleValue()) {
                                    z = true;
                                }
                                return !z;
                            }
                            if (operation.equals("between")) {
                                try {
                                    double[] dArr = (double[]) GsonUtil.LJ(double[].class, targetValue);
                                    if (dArr == null || dArr.length != 2 || dDoubleValue < dArr[0] || dDoubleValue > dArr[1]) {
                                        return false;
                                    }
                                    return true;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.str.num1", "cal2", "java/lang/Exception", ProfileManager.VERSION);
                                    return false;
                                }
                            }
                        } else if (operation.equals("not_between")) {
                            try {
                                double[] dArr2 = (double[]) GsonUtil.LJ(double[].class, targetValue);
                                if (dArr2 == null || dArr2.length != 2) {
                                    return false;
                                }
                                if (dDoubleValue >= dArr2[0] && dDoubleValue <= dArr2[1]) {
                                    return false;
                                }
                                return true;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.str.num1", "cal2", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        return false;
                    }
                    return false;
                }
            };
        }
        if (Intrinsics.areEqual(type, "bool")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V7
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    if (obj == null) {
                        return false;
                    }
                    String string = obj.toString();
                    if (!Intrinsics.areEqual(operation, "=")) {
                        return false;
                    }
                    return Intrinsics.areEqual(string, targetValue);
                }
            };
        }
        if (Intrinsics.areEqual(type, "hit_node")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V8
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    return Boolean.parseBoolean(targetValue);
                }
            };
        }
        if (Intrinsics.areEqual(type, "libra_key_client")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V5
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    if (obj == null) {
                        return false;
                    }
                    String string = obj.toString();
                    if (Intrinsics.areEqual(operation, "=")) {
                        return Intrinsics.areEqual(string, targetValue);
                    }
                    if (!Intrinsics.areEqual(operation, "!=")) {
                        return false;
                    }
                    return !Intrinsics.areEqual(string, targetValue);
                }
            };
        }
        if (Intrinsics.areEqual(type, "string_array")) {
            return new InterfaceC1729880v0Z() { // from class: X.14VA
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    if (obj == null) {
                        return false;
                    }
                    if (obj instanceof List) {
                        List list = (List) obj;
                        if (list.isEmpty()) {
                            return Intrinsics.areEqual(operation, "not_contains");
                        }
                        List list2 = (List) GsonUtil.LJFF(targetValue, new TypeToken<List<? extends String>>() { // from class: X.088b
                        }.getType());
                        if (list2 == null) {
                            return false;
                        }
                        if (Intrinsics.areEqual(operation, "contains_one")) {
                            for (Object obj2 : list2) {
                                for (Object obj3 : list) {
                                    if ((obj3 instanceof String) && Intrinsics.areEqual(obj3, obj2)) {
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (!Intrinsics.areEqual(operation, "not_contains")) {
                            return false;
                        }
                        for (Object obj4 : list2) {
                            for (Object obj5 : list) {
                                if ((obj5 instanceof String) && Intrinsics.areEqual(obj5, obj4)) {
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    String string = obj.toString();
                    List list3 = (List) GsonUtil.LJFF(targetValue, new TypeToken<List<? extends String>>() { // from class: X.088a
                    }.getType());
                    int iHashCode = operation.hashCode();
                    if (iHashCode != -2140918714) {
                        if (iHashCode != -877104304) {
                            if (iHashCode != 1918401035 || !operation.equals("not_contains") || list3 == null || list3.contains(string)) {
                                return false;
                            }
                            return true;
                        }
                        if (!operation.equals("fuzzy_match") || list3 == null) {
                            return false;
                        }
                        for (Object obj6 : list3) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) obj6, false, 2, (Object) null)) {
                                if (obj6 == null) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                    if (!operation.equals("contains_one") || list3 == null || !list3.contains(string)) {
                        return false;
                    }
                    return true;
                    return false;
                }
            };
        }
        if (Intrinsics.areEqual(type, "number_array")) {
            return new InterfaceC1729880v0Z() { // from class: X.14VB
                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    if (obj == null) {
                        return false;
                    }
                    if (obj instanceof List) {
                        List list = (List) obj;
                        if (list.isEmpty()) {
                            return Intrinsics.areEqual(operation, "not_contains");
                        }
                        List list2 = (List) GsonUtil.LJFF(targetValue, new TypeToken<List<? extends Double>>() { // from class: X.088d
                        }.getType());
                        if (list2 == null) {
                            return false;
                        }
                        if (Intrinsics.areEqual(operation, "contains_one")) {
                            int size = list2.size();
                            for (int i = 0; i < size; i++) {
                                double dDoubleValue = ((Number) list2.get(i)).doubleValue();
                                int size2 = list.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (Intrinsics.areEqual(Double.valueOf(dDoubleValue), list.get(i2))) {
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (!Intrinsics.areEqual(operation, "not_contains")) {
                            return false;
                        }
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            double dDoubleValue2 = ((Number) list2.get(i3)).doubleValue();
                            int size4 = list.size();
                            for (int i4 = 0; i4 < size4; i4++) {
                                if (Intrinsics.areEqual(Double.valueOf(dDoubleValue2), list.get(i4))) {
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(obj.toString());
                    List list3 = (List) GsonUtil.LJFF(targetValue, new TypeToken<List<? extends Double>>() { // from class: X.088c
                    }.getType());
                    if (Intrinsics.areEqual(operation, "contains_one")) {
                        if (list3 == null || !CollectionsKt___CollectionsKt.contains(list3, doubleOrNull)) {
                            return false;
                        }
                        return true;
                    }
                    if (!Intrinsics.areEqual(operation, "not_contains") || list3 == null || CollectionsKt___CollectionsKt.contains(list3, doubleOrNull)) {
                        return false;
                    }
                    return true;
                }
            };
        }
        if (Intrinsics.areEqual(type, "extension_conversation")) {
            return new InterfaceC1729880v0Z() { // from class: X.14V0
                public static final LruCache<String, InterfaceC20316614Uv> LIZJ = new LruCache<>(5);

                public static InterfaceC20316614Uv LIZJ(String str) {
                    LruCache<String, InterfaceC20316614Uv> lruCache = LIZJ;
                    InterfaceC20316614Uv interfaceC20316614Uv = lruCache.get(str);
                    if (interfaceC20316614Uv != null) {
                        return interfaceC20316614Uv;
                    }
                    try {
                        InterfaceC20316614Uv interfaceC20316614UvLIZIZ = LIZIZ((ExtTargetValueData) GsonUtil.LJ(ExtTargetValueData.class, str));
                        lruCache.put(str, interfaceC20316614UvLIZIZ);
                        return interfaceC20316614UvLIZIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.str.ext23", "trres5tarva", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        return C20317014Uz.LIZ;
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
                
                    if (r1.equals("le") == false) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:46:0x00a0, code lost:
                
                    if (r1.equals("gt") == false) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
                
                    if (r1.equals("ge") == false) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:56:0x00c8, code lost:
                
                    if (r1.equals("lt") == false) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:59:0x00cd, code lost:
                
                    r2 = r7.getKey();
                    r1 = r7.getPredicateValue();
                    r0 = r7.getPredicate();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:60:0x00de, code lost:
                
                    return new X.C14V2(r2, r1, r0);
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static X.InterfaceC20316614Uv LIZIZ(com.ss.android.ugc.aweme.im.business.chat.root.strategy.ExtTargetValueData r7) {
                    /*
                        Method dump skipped, instructions count: 492
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C14V0.LIZIZ(com.ss.android.ugc.aweme.im.business.chat.root.strategy.ExtTargetValueData):X.14Uv");
                }

                @Override // X.InterfaceC1729880v0Z
                public final boolean LIZ(Object obj, String targetValue, String operation) {
                    Map<String, String> map;
                    Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    try {
                        if ((obj instanceof Map) && (map = (Map) obj) != null) {
                            return LIZJ(targetValue).LIZ(map);
                        }
                        IMLog.i("no ext got false");
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.str.ext23", "cal2", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        return false;
                    }
                }
            };
        }
        return new InterfaceC1729880v0Z() { // from class: X.14V9
            @Override // X.InterfaceC1729880v0Z
            public final boolean LIZ(Object obj, String targetValue, String operation) {
                Intrinsics.checkNotNullParameter(targetValue, "targetValue");
                Intrinsics.checkNotNullParameter(operation, "operation");
                return false;
            }
        };
    }
}
