package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.hardware.Sensor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C444301hO {
    public static final List<InterfaceC444401hP> LIZ;
    public static final List<Integer> LIZIZ;
    public static final C444301hO LIZJ = new C444301hO();

    static {
        List<InterfaceC444401hP> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC444401hP[]{new InterfaceC444401hP() { // from class: X.0HHw
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(101401);

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "bind_service";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
            @Override // X.InterfaceC444401hP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Set<java.util.Map<java.lang.String, ?>> LIZIZ(java.lang.Object[] r24) {
                /*
                    r23 = this;
                    java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
                    r1.<init>()
                    r2 = 1
                    r13 = 0
                    r3 = r24
                    if (r3 == 0) goto Lcd
                    int r0 = r3.length
                    if (r0 == 0) goto Lcd
                    r0 = r3[r13]
                    boolean r3 = r0 instanceof android.content.Intent
                    if (r3 != 0) goto L15
                    return r1
                L15:
                    android.content.Intent r0 = (android.content.Intent) r0
                    java.lang.String r4 = r0.getPackage()
                    if (r4 != 0) goto L6c
                    android.content.ComponentName r9 = r0.getComponent()
                    if (r9 == 0) goto L90
                    r4 = 101322(0x18bca, float:1.41982E-40)
                    boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
                    if (r3 != 0) goto L8b
                    java.lang.Object[] r10 = new java.lang.Object[r13]
                    boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
                    if (r3 != 0) goto L8b
                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r5.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r3 = "()Ljava/lang/String;"
                    r12.<init>(r13, r3)
                    r3 = 2078379138(0x7be18c82, float:2.3422333E36)
                    r12.setHashTokenValue(r3)
                    r12.psm = r2
                    r6 = 101322(0x18bca, float:1.41982E-40)
                    java.lang.String r7 = "android/content/ComponentName"
                    java.lang.String r8 = "getPackageName"
                    java.lang.String r11 = "java.lang.String"
                    com.bytedance.helios.statichook.api.Result r4 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                    boolean r3 = r4.isIntercept()
                    if (r3 == 0) goto L73
                    java.lang.String r7 = "android/content/ComponentName"
                    java.lang.String r8 = "getPackageName"
                    java.lang.Object r11 = r4.getReturnValue()
                    r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
                    java.lang.Object r4 = r4.getReturnValue()
                    java.lang.String r4 = (java.lang.String) r4
                L6c:
                    boolean r3 = android.text.TextUtils.isEmpty(r4)
                    if (r3 == 0) goto L92
                    return r1
                L73:
                    java.lang.String r4 = r9.getPackageName()
                    java.lang.String r16 = "android/content/ComponentName"
                    java.lang.String r17 = "getPackageName"
                    r14 = r5
                    r15 = r6
                    r18 = r9
                    r19 = r10
                    r20 = r4
                    r21 = r12
                    r22 = r2
                    r14.postInvoke(r15, r16, r17, r18, r19, r20, r21, r22)
                    goto L6c
                L8b:
                    java.lang.String r4 = r9.getPackageName()
                    goto L6c
                L90:
                    r4 = 0
                    goto L6c
                L92:
                    r3 = 3
                    kotlin.Pair[] r6 = new kotlin.Pair[r3]
                    java.lang.String r3 = "extra_parameter_package_name"
                    kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
                    r6[r13] = r3
                    android.content.ComponentName r3 = r0.getComponent()
                    java.lang.String r5 = ""
                    if (r3 == 0) goto Lcb
                    java.lang.String r4 = r3.getClassName()
                    if (r4 == 0) goto Lcb
                Lab:
                    java.lang.String r3 = "extra_parameter_class_name"
                    kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
                    r6[r2] = r3
                    java.lang.String r0 = r0.getAction()
                    if (r0 == 0) goto Lba
                    r5 = r0
                Lba:
                    java.lang.String r0 = "extra_parameter_action"
                    kotlin.Pair r2 = kotlin.TuplesKt.to(r0, r5)
                    r0 = 2
                    r6[r0] = r2
                    java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r6)
                    r1.add(r0)
                    return r1
                Lcb:
                    r4 = r5
                    goto Lab
                Lcd:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C442810HHw.LIZIZ(java.lang.Object[]):java.util.Set");
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                Object obj;
                Object obj2 = null;
                if (map != null) {
                    obj = map.get("extra_parameter_package_name");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    obj2 = obj;
                }
                String str = (String) obj2;
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, context.getPackageName())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                Object obj;
                Object obj2;
                if (objArr == null || objArr.length == 0) {
                    return true;
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                Object obj3 = linkedHashMap.get("extra_parameter_package_name");
                Object obj4 = linkedHashMap.get("extra_parameter_class_name");
                if (!(obj3 instanceof String) || !(obj4 instanceof String)) {
                    return true;
                }
                int length = objArr.length;
                int i = 0;
                while (true) {
                    obj = null;
                    if (i < length) {
                        obj2 = objArr[i];
                        if (obj2 instanceof ServiceConnection) {
                            break;
                        }
                        i++;
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                if (obj2 instanceof ServiceConnection) {
                    obj = obj2;
                }
                ServiceConnection serviceConnection = (ServiceConnection) obj;
                if (serviceConnection != null) {
                    serviceConnection.onServiceDisconnected(new ComponentName((String) obj3, (String) obj4));
                }
                return false;
            }
        }, new InterfaceC444401hP() { // from class: X.027a
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240017, 240018, 240019});
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"media", "call_log", "sms", "mms", "mms-sms", "browser", "com.android.chrome.browser", "com.android.calendar", "com.android.contacts", "com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider"});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "content_authority";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Uri) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_authority", ((Uri) obj).getAuthority())));
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZIZ, map.get("extra_parameter_authority"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.027Z
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(240016);
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"media", "call_log", "sms", "mms", "mms-sms", "browser", "com.android.chrome.browser", "com.android.calendar", "com.android.contacts", "com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider"});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "content_client";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                String authority;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Uri) {
                        authority = ((Uri) obj).getAuthority();
                    } else {
                        if (obj instanceof String) {
                            authority = (String) obj;
                        }
                        return linkedHashSet;
                    }
                    if (authority != null && authority.length() != 0) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_authority", authority)));
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZIZ, map.get("extra_parameter_authority"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hS
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101312, 101313});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "package_info";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_package_name", obj)));
                    }
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                Object obj;
                Object obj2 = null;
                if (map != null) {
                    obj = map.get("extra_parameter_package_name");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    obj2 = obj;
                }
                String str = (String) obj2;
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, context.getPackageName())) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hQ
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "permission_request";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0 && objArr.length > 1) {
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    if (obj != null && (obj instanceof Object[])) {
                        Object[] objArr2 = (Object[]) obj;
                        if (objArr2.length > 0) {
                            for (Object obj3 : objArr2) {
                                if ((obj3 instanceof String) && obj3 != null) {
                                    linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_permissions", obj3), TuplesKt.to("request_code", obj2)));
                                }
                            }
                        }
                    }
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                Object obj;
                Object obj2 = ((LinkedHashMap) map).get("extra_parameter_permissions");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                int i = 0;
                if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null || !(obj instanceof Object[])) {
                    return false;
                }
                Object[] objArr2 = (Object[]) obj;
                int length = objArr2.length;
                boolean z = false;
                int i2 = 0;
                while (i < length) {
                    Object obj3 = objArr2[i];
                    int i3 = i2 + 1;
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    String str2 = (String) obj3;
                    if (!TextUtils.isEmpty(str) && str2 != null && str2.equals(str)) {
                        ((Object[]) obj)[i2] = "";
                        z = true;
                    }
                    i++;
                    i2 = i3;
                }
                return z;
            }
        }, new InterfaceC444401hP() { // from class: X.01hk
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102607, 102608});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "permission_check";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                Object objFirstOrNull = null;
                if (objArr != null) {
                    objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr);
                }
                if ((objFirstOrNull instanceof String) && objFirstOrNull != null) {
                    return SetsKt__SetsKt.mutableSetOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("extra_parameter_permissions", objFirstOrNull)));
                }
                return new LinkedHashSet();
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                Object obj;
                if (map == null || (obj = map.get("extra_parameter_permissions")) == null) {
                    return false;
                }
                if (!Intrinsics.areEqual(obj, "android.permission.READ_PHONE_STATE") && !Intrinsics.areEqual(obj, "android.permission.INTERNET") && !Intrinsics.areEqual(obj, "android.permission.ACCESS_WIFI_STATE") && !Intrinsics.areEqual(obj, "android.permission.ACCESS_NETWORK_STATE")) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hR
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102611, 102612});

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "permission_result";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0 && objArr.length > 2) {
                    Object orNull = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                    Object obj = objArr[1];
                    Object obj2 = objArr[2];
                    if (obj != null && (obj instanceof Object[])) {
                        Object[] objArr2 = (Object[]) obj;
                        if (objArr2.length > 0 && (obj2 instanceof int[])) {
                            int length = objArr2.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                Object obj3 = objArr2[i];
                                int i3 = i2 + 1;
                                if ((obj3 instanceof String) && obj3 != null) {
                                    linkedHashSet.add(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("extra_parameter_permissions", obj3), TuplesKt.to("extra_parameter_result", Integer.valueOf(((int[]) obj2)[i2])), TuplesKt.to("request_code", orNull)));
                                }
                                i++;
                                i2 = i3;
                            }
                        }
                    }
                }
                return linkedHashSet;
            }
        }, new InterfaceC444401hP() { // from class: X.01hU
            public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android_id", "pps_oaid"});
            public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102003, 102004, 102027});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "system_settings";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[1];
                    Pair[] pairArr = new Pair[1];
                    if (!(obj instanceof String) || obj == null) {
                        obj = "";
                    }
                    pairArr[0] = TuplesKt.to("extra_parameter_key", obj);
                    linkedHashSet.add(MapsKt__MapsKt.hashMapOf(pairArr));
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                Object obj;
                if (map != null && (obj = map.get("extra_parameter_key")) != null) {
                    String str = (String) obj;
                    if (str.length() != 0 && LIZ.contains(str)) {
                        return false;
                    }
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        }, new InterfaceC444401hP() { // from class: X.01hK
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(100913);

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "tele_listen";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                int iIntValue;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0 && objArr.length >= 2) {
                    Object obj = objArr[1];
                    if (!(obj instanceof Integer)) {
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    if (num != null) {
                        Pair[] pairArr = new Pair[1];
                        Integer numValueOf = Integer.valueOf(num.intValue());
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        pairArr[0] = TuplesKt.to("extra_parameter_events", Integer.valueOf(iIntValue));
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(pairArr));
                    }
                }
                return linkedHashSet;
            }
        }, new InterfaceC444401hP() { // from class: X.01hI
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100703, 100702});

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "get_sensor";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                int iIntValue;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (!(obj instanceof Integer)) {
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    if (num != null && (iIntValue = num.intValue()) > 0) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_type", Integer.valueOf(iIntValue))));
                        return linkedHashSet;
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }
        }, new InterfaceC444401hP() { // from class: X.01hM
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(100700);

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "reg_sensor";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                int type;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    for (Object obj : objArr) {
                        if (!(obj instanceof Sensor)) {
                            obj = null;
                        }
                        Sensor sensor = (Sensor) obj;
                        if (sensor != null && (type = sensor.getType()) > 0) {
                            linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_type", Integer.valueOf(type))));
                        }
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }
        }, new InterfaceC444401hP() { // from class: X.01hT
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(102900);
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pm list package", "pm list packages", "cat /proc/net/arp", "ifconfig"});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "runtime_exec";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                String string;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_cmd", obj)));
                    } else if (obj instanceof Object[]) {
                        for (Object obj2 : (Object[]) obj) {
                            if ((obj2 instanceof String) && (string = StringsKt__StringsKt.trim((CharSequence) obj2).toString()) != null && string.length() != 0) {
                                linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_cmd", string)));
                            }
                        }
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZIZ, map.get("extra_parameter_cmd"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hL
            public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("aliyun_uuid");
            public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101604, 101605, 101606, 101607});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "system_properties";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str != null && str.length() != 0) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_key", str)));
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZ, map.get("extra_parameter_key"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hH
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(100023);
            public static final List<Integer> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(23);

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "metadata_key";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof Integer) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_key_code", obj)));
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZIZ, map.get("extra_parameter_key_code"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hN
            public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100022, 100021, 100020, 100054});
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GPSLatitude", "GPSLongitude"});

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "exif_tag";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_tag", obj)));
                    }
                    return linkedHashSet;
                }
                return linkedHashSet;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                if (map != null && !map.isEmpty() && CollectionsKt___CollectionsKt.contains(LIZIZ, map.get("extra_parameter_tag"))) {
                    return false;
                }
                return true;
            }
        }, new InterfaceC444401hP() { // from class: X.01hJ
            public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(8510001);

            @Override // X.InterfaceC444401hP
            public final boolean LIZJ(Context context, Map<String, ?> map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final boolean LIZLLL(Object[] objArr, Map map) {
                return false;
            }

            @Override // X.InterfaceC444401hP
            public final String tag() {
                return "user_token_chaser";
            }

            @Override // X.InterfaceC444401hP
            public final List<Integer> LIZ() {
                return LIZ;
            }

            @Override // X.InterfaceC444401hP
            public final Set<Map<String, ?>> LIZIZ(Object[] objArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (objArr != null && objArr.length >= 2) {
                    linkedHashSet.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_path", objArr[0]), TuplesKt.to("extra_parameter_main_url", objArr[1])));
                }
                return linkedHashSet;
            }
        }});
        LIZ = listListOf;
        LIZIZ = new ArrayList();
        Iterator<T> it = listListOf.iterator();
        while (it.hasNext()) {
            LIZIZ.addAll(((InterfaceC444401hP) it.next()).LIZ());
        }
    }

    public static Set LIZ(int i, Object[] objArr) {
        Object next;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC444401hP interfaceC444401hP = (InterfaceC444401hP) next;
                C444301hO c444301hO = LIZJ;
                interfaceC444401hP.tag();
                c444301hO.getClass();
                if (interfaceC444401hP.LIZ().contains(Integer.valueOf(i))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC444401hP interfaceC444401hP2 = (InterfaceC444401hP) next;
        if (interfaceC444401hP2 != null) {
            linkedHashSet.addAll(interfaceC444401hP2.LIZIZ(objArr));
        }
        return linkedHashSet;
    }

    public static boolean LIZIZ(Context context, int i, Map map) {
        Object next;
        Iterator<T> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC444401hP) next).LIZ().contains(Integer.valueOf(i))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC444401hP interfaceC444401hP = (InterfaceC444401hP) next;
        if (interfaceC444401hP != null) {
            return interfaceC444401hP.LIZJ(context, map);
        }
        return false;
    }
}
