package com.bytedance.android.ec.core.cps;

import X.C0CW5;
import X.C0CW6;
import X.C21751419xl;
import X.C21752319xu;
import X.C2177351A3e;
import X.C2177371A3g;
import X.C2177381A3h;
import X.InterfaceC21751619xn;
import X.InterfaceC351340DjF;
import android.util.SparseBooleanArray;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class CyberProtectionInjector implements InterfaceC351340DjF {
    public static volatile boolean LIZIZ;
    public static String LIZJ;
    public static C0CW6 LJ;
    public static C2177351A3e LJFF;
    public static InterfaceC21751619xn LJI;
    public static long LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static final CyberProtectionInjector LIZ = new CyberProtectionInjector();
    public static List<Integer> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public static String LJII = "none";
    public static String LJIIIIZZ = "none";

    public static void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CyberProtectionInjector$initCollectorData$1(null), 2, null);
    }

    public static String LIZIZ(String eventName) {
        String strLJFF;
        String strLJII;
        Integer numLJI;
        String strLIZ;
        C0CW5 c0cw5LIZJ;
        Map<String, String> mapLIZ;
        String strLJII2;
        String strLJII3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = "999999";
        String strJoinToString$default = "none";
        int i = 0;
        if (!LIZIZ) {
            CyberProtectionConfig.LIZ.getClass();
            if (((Number) CyberProtectionConfig.LIZJ.getValue()).intValue() != 1) {
                return null;
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strLIZ2 = C21751419xl.LIZ(C21752319xu.LIZIZ, CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"init", "none", "0x91f4f5a0", "none", eventName, strValueOf}), "|", null, null, 0, null, null, 62, null));
            if (strLIZ2 == null) {
                return null;
            }
            C2177351A3e c2177351A3e = LJFF;
            if (c2177351A3e != null && (strLJII3 = c2177351A3e.LJII()) != null) {
                str = strLJII3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0x91f4f5a0");
            sb.append("|none");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2177371A3g.LIZ(new C2177381A3h(str, eventName, StringBuilderCache.release(sb), strValueOf, strLIZ2, 0, 0)));
        }
        String str2 = LIZJ;
        if (str2 != null) {
            LIZ.getClass();
            String strValueOf2 = String.valueOf(System.currentTimeMillis());
            Object[] objArr = new Object[6];
            objArr[0] = "error";
            String serverDeviceId = ECAppInfoService.INSTANCE.getServerDeviceId();
            if (serverDeviceId != null && !StringsKt__StringsKt.isBlank(serverDeviceId)) {
                strJoinToString$default = serverDeviceId;
            }
            objArr[1] = strJoinToString$default;
            objArr[2] = str2;
            objArr[3] = Long.valueOf(LJIIIZ);
            objArr[4] = eventName;
            objArr[5] = strValueOf2;
            String strLIZ3 = C21751419xl.LIZ(C21752319xu.LIZIZ, CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf(objArr), "|", null, null, 0, null, null, 62, null));
            if (strLIZ3 == null) {
                return null;
            }
            C2177351A3e c2177351A3e2 = LJFF;
            if (c2177351A3e2 != null && (strLJII2 = c2177351A3e2.LJII()) != null) {
                str = strLJII2;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2177371A3g.LIZ(new C2177381A3h(str, eventName, LJIIIIZZ, strValueOf2, strLIZ3, LJIIJ, LJIIJJI)));
        }
        String strValueOf3 = String.valueOf(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.add("success");
        C2177351A3e c2177351A3e3 = LJFF;
        if (c2177351A3e3 == null || (strLJFF = c2177351A3e3.LJFF()) == null) {
            strLJFF = "none";
        }
        arrayList.add(strLJFF);
        arrayList.add(LJII);
        arrayList.add(eventName);
        arrayList.add(strValueOf3);
        C2177351A3e c2177351A3e4 = LJFF;
        if (c2177351A3e4 != null && (numLJI = c2177351A3e4.LJI()) != null && numLJI.intValue() == 2) {
            InterfaceC21751619xn interfaceC21751619xn = LJI;
            if (interfaceC21751619xn == null || (strLIZ = C21751419xl.LIZ(interfaceC21751619xn, CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null))) == null || 32 != strLIZ.length()) {
                return null;
            }
            C0CW6 c0cw6 = LJ;
            if (c0cw6 != null && (c0cw5LIZJ = c0cw6.LIZJ()) != null && (mapLIZ = c0cw5LIZJ.LIZ()) != null) {
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    String value = entry.getValue();
                    if (value != null) {
                        strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, entry.getKey(), value, false, 4, (Object) null);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, strLIZ.length() - 1, 4);
            if (progressionLastElement >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 4;
                    String strSubstring = strLIZ.substring(i2, Math.min(i3, strLIZ.length()));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    arrayList2.add(strSubstring);
                    if (i2 == progressionLastElement) {
                        break;
                    }
                    i2 = i3;
                }
            }
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            Iterator<Integer> it = LIZLLL.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue >= 0 && iIntValue < arrayList2.size()) {
                    arrayList3.add(arrayList2.get(iIntValue));
                    sparseBooleanArray.put(iIntValue, true);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                int i4 = i + 1;
                Object next = it2.next();
                if (!sparseBooleanArray.get(i)) {
                    arrayList3.add(next);
                }
                i = i4;
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, "", null, null, 0, null, null, 62, null);
        }
        C2177351A3e c2177351A3e5 = LJFF;
        if (c2177351A3e5 != null && (strLJII = c2177351A3e5.LJII()) != null) {
            str = strLJII;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2177371A3g.LIZ(new C2177381A3h(str, eventName, LJIIIIZZ, strValueOf3, strJoinToString$default, LJIIJ, LJIIJJI)));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionInjector.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC351340DjF
    public final void LIZ(String eventName, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZIZ = LIZIZ(eventName);
        if (strLIZIZ != null) {
            params.put("ecom_track_param", strLIZIZ);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x01fc -> B:98:0x01d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C2177351A3e r21, X.C0CW6 r22, java.util.List<java.lang.String> r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.cps.CyberProtectionInjector.LJ(X.1A3e, X.0CW6, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
