package X;

import com.bytedance.android.ec.yata.common.patch.BasePatchErrorException;
import com.bytedance.android.ec.yata.common.patch.BasePatchException;
import com.bytedance.android.ec.yata.common.patch.BasePatchTestException;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1F4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305111F4o {
    public static final C2305111F4o LIZ = new C2305111F4o();

    public static String LJIIIIZZ(String str) {
        return new Regex("\"").replace(str, "");
    }

    public static int LJII(String str) {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(new Regex("\"").replace(str, ""));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" 无法转换为数字");
        throw new BasePatchErrorException("can_not_convert_to_int", StringBuilderCache.release(sb));
    }

    public static List LIZLLL(String str) throws BasePatchErrorException {
        if (str != null) {
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(str, "\"", "", false, 4, (Object) null), new String[]{"/"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            for (String str2 : listSplit$default) {
                LIZ.getClass();
                arrayList.add(new Regex("~0").replace(new Regex("~1").replace(str2, "/"), Constants.WAVE_SEPARATOR));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new BasePatchErrorException("path_list_is_empty", "path_list_is_empty");
        }
        throw new BasePatchErrorException("path_is_null", "path_is_null");
    }

    public static Object LJFF(Object obj, List list) throws Throwable {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PatchInfo patchInfo = (PatchInfo) it.next();
            try {
                LIZ.getClass();
                obj = LJ(obj, patchInfo);
                Result.m1866constructorimpl(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.patch.BasePatch", "patch", "java/lang/Throwable", ProfileManager.VERSION);
                obj = ResultKt.createFailure(th);
                Result.m1866constructorimpl(obj);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            if (!(thM1869exceptionOrNullimpl instanceof BasePatchException)) {
                thM1869exceptionOrNullimpl = null;
            }
            BasePatchException basePatchException = (BasePatchException) thM1869exceptionOrNullimpl;
            if (basePatchException != null) {
                basePatchException.setPatchInfo(patchInfo);
            }
            if (Result.m1872isFailureimpl(obj)) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl2 == null) {
                    BasePatchErrorException basePatchErrorException = new BasePatchErrorException("default_error", "默认兜底值");
                    basePatchErrorException.setPatchInfo(patchInfo);
                    throw basePatchErrorException;
                }
                throw thM1869exceptionOrNullimpl2;
            }
            if (Result.m1872isFailureimpl(obj)) {
                obj = null;
            }
        }
        return obj;
    }

    public static Object LIZJ(Object obj, String str) throws BasePatchErrorException {
        String simpleName;
        List listDrop = CollectionsKt___CollectionsKt.drop(LIZLLL(str), 1);
        int i = 0;
        for (Object obj2 : listDrop) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj2;
            LIZ.getClass();
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map != null) {
                    if (map.containsKey(str2)) {
                        obj = map.get(str2);
                    } else {
                        throw new BasePatchErrorException("path_not_exist", "对应的数据不存在");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
            } else if (obj instanceof List) {
                obj = ((List) obj).get(LJII(str2));
            } else {
                if (obj == null) {
                    simpleName = "null";
                } else {
                    simpleName = obj.getClass().getSimpleName();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("要操作的对象不是Map也不是List，而是");
                sb.append(simpleName);
                sb.append(", 所以无法操作");
                throw new BasePatchErrorException("path_must_can_operate", StringBuilderCache.release(sb));
            }
            if (i != CollectionsKt__CollectionsKt.getLastIndex(listDrop)) {
                if (obj != null) {
                    if (!(obj instanceof Map) && !(obj instanceof List)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("不到最后一个path就读到了非Map、非List，");
                        sb2.append(obj.getClass().getSimpleName());
                        sb2.append(" 说明无法继续往下查找");
                        throw new BasePatchErrorException("path_can_not_find_next", StringBuilderCache.release(sb2));
                    }
                } else {
                    throw new BasePatchErrorException("path_not_exist", "不到最后一个path就读到了null，说明无法继续往下查找");
                }
            }
            i = i2;
        }
        return obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LJ(Object obj, PatchInfo patchInfo) throws BasePatchErrorException, BasePatchTestException {
        if (patchInfo.containsKey(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
            String op = patchInfo.getOp();
            if (op != null) {
                switch (op.hashCode()) {
                    case -934610812:
                        op.equals("remove");
                        break;
                    case 96417:
                        if (op.equals("add") && !patchInfo.containsKey("value")) {
                            throw new BasePatchErrorException("miss_value", "value不存在");
                        }
                        break;
                    case 3059573:
                        if (op.equals("copy") && !patchInfo.containsKey("from")) {
                            throw new BasePatchErrorException("miss_from", "from不存在");
                        }
                        break;
                    case 3357649:
                        if (op.equals("move") && !patchInfo.containsKey("from")) {
                            throw new BasePatchErrorException("miss_from", "from不存在");
                        }
                        break;
                    case 3556498:
                        if (op.equals("test") && !patchInfo.containsKey("value")) {
                            throw new BasePatchErrorException("miss_value", "value不存在");
                        }
                        break;
                    case 1094496948:
                        if (op.equals("replace") && !patchInfo.containsKey("value")) {
                            throw new BasePatchErrorException("miss_value", "value不存在");
                        }
                        break;
                }
            }
            if (obj != null) {
                String op2 = patchInfo.getOp();
                if (op2 != null) {
                    switch (op2.hashCode()) {
                        case -934610812:
                            if (op2.equals("remove")) {
                                List listLIZLLL = LIZLLL(patchInfo.getPath());
                                return LIZIZ(1, obj, CollectionsKt___CollectionsKt.dropLast(listLIZLLL, 1), new ALambdaS934S0100000_50(listLIZLLL, 35));
                            }
                            break;
                        case 96417:
                            if (op2.equals("add")) {
                                return LIZ(obj, patchInfo.getValue(), patchInfo.getPath());
                            }
                            break;
                        case 3059573:
                            if (op2.equals("copy")) {
                                return LIZ(obj, LIZJ(obj, patchInfo.getFrom()), patchInfo.getPath());
                            }
                            break;
                        case 3357649:
                            if (op2.equals("move")) {
                                String from = patchInfo.getFrom();
                                String path = patchInfo.getPath();
                                Object objLIZJ = LIZJ(obj, from);
                                List listLIZLLL2 = LIZLLL(from);
                                return LIZ(LIZIZ(1, obj, CollectionsKt___CollectionsKt.dropLast(listLIZLLL2, 1), new ALambdaS934S0100000_50(listLIZLLL2, 35)), objLIZJ, path);
                            }
                            break;
                        case 3556498:
                            if (op2.equals("test")) {
                                String path2 = patchInfo.getPath();
                                if (!Intrinsics.areEqual(LIZJ(obj, path2), patchInfo.getValue())) {
                                    throw new BasePatchTestException("normal_error", "正常test校验不通过");
                                }
                                return obj;
                            }
                            break;
                        case 1094496948:
                            if (op2.equals("replace")) {
                                String path3 = patchInfo.getPath();
                                Object value = patchInfo.getValue();
                                List listLIZLLL3 = LIZLLL(path3);
                                if (((ArrayList) listLIZLLL3).size() == 1 && Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(listLIZLLL3), "")) {
                                    return value;
                                }
                                return LIZIZ(1, obj, CollectionsKt___CollectionsKt.dropLast(listLIZLLL3, 1), new ALambdaS522S0200000_50(listLIZLLL3, value, 10));
                            }
                            break;
                    }
                }
                throw new BasePatchErrorException("not_in_standard", "不在标准op内");
            }
            return null;
        }
        throw new BasePatchErrorException("miss_path", "path不存在");
    }

    public static Object LIZ(Object obj, Object obj2, String str) throws BasePatchErrorException {
        List listLIZLLL = LIZLLL(str);
        if (((ArrayList) listLIZLLL).size() == 1 && Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(listLIZLLL), "")) {
            return obj2;
        }
        return LIZIZ(1, obj, CollectionsKt___CollectionsKt.dropLast(listLIZLLL, 1), new ALambdaS522S0200000_50(listLIZLLL, obj2, 9));
    }

    public static C0E6L LJI(List list, Map map, boolean z) {
        Object objCreateFailure;
        try {
            objCreateFailure = LJFF(map, list);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.patch.BasePatch", "patchForBiz", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (objCreateFailure instanceof Map) {
                obj = objCreateFailure;
            }
            Map map2 = (Map) obj;
            if (!z && (map2 == null || map2.isEmpty())) {
                return new C0E6L(false, map, null, "result_map_is_empty", null, true);
            }
            return new C0E6L(true, map2, null, null, null, false);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl instanceof BasePatchErrorException) {
            BasePatchException basePatchException = (BasePatchException) thM1869exceptionOrNullimpl;
            return new C0E6L(false, map, thM1869exceptionOrNullimpl, basePatchException.getDetail(), basePatchException.getPatchInfo(), false);
        }
        if (thM1869exceptionOrNullimpl instanceof BasePatchTestException) {
            BasePatchException basePatchException2 = (BasePatchException) thM1869exceptionOrNullimpl;
            return new C0E6L(false, map, thM1869exceptionOrNullimpl, basePatchException2.getDetail(), basePatchException2.getPatchInfo(), false);
        }
        return new C0E6L(false, map, thM1869exceptionOrNullimpl, "patch_crash", null, true);
    }

    public static Object LIZIZ(int i, Object obj, List list, Function1 function1) throws BasePatchErrorException {
        String simpleName;
        if (i >= list.size()) {
            return function1.invoke(obj);
        }
        String str = (String) list.get(i);
        if (obj instanceof List) {
            int iLJII = LJII(str);
            List list2 = (List) obj;
            Object objLIZIZ = LIZIZ(i + 1, list2.get(iLJII), list, function1);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            mutableList.set(iLJII, objLIZIZ);
            return mutableList;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            String strLJIIIIZZ = LJIIIIZZ(str);
            Object objLIZIZ2 = LIZIZ(i + 1, map.get(str), list, function1);
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put(strLJIIIIZZ, objLIZIZ2);
            return mutableMap;
        }
        if (obj == null) {
            simpleName = "null";
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("要操作的对象不是Map也不是List，而是");
        sb.append(simpleName);
        sb.append(", 所以无法操作");
        throw new BasePatchErrorException("path_must_can_operate", StringBuilderCache.release(sb));
    }
}
