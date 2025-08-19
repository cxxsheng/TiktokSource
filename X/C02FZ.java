package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.videoquality.utils.JsonDiff;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FZ {
    public static String LIZJ(String str) {
        if (str.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static List LIZIZ(JsonArray arr1, JsonArray arr2, String path) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(arr1, "arr1");
        Intrinsics.checkNotNullParameter(arr2, "arr2");
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList arrayList = new ArrayList();
        try {
            int size = arr1.size();
            int size2 = arr2.size();
            int iMax = Math.max(size, size2);
            for (int i = 0; i < iMax; i++) {
                JsonElement jsonElement2 = null;
                if (i < size) {
                    jsonElement = arr1.get(i);
                } else {
                    jsonElement = null;
                }
                if (i < size2) {
                    jsonElement2 = arr2.get(i);
                }
                if ((jsonElement instanceof JsonObject) && (jsonElement2 instanceof JsonObject)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(path);
                    sb.append('[');
                    sb.append(i);
                    sb.append(']');
                    arrayList.addAll(LIZ((JsonObject) jsonElement, (JsonObject) jsonElement2, StringBuilderCache.release(sb)));
                } else if ((jsonElement instanceof JsonArray) && (jsonElement2 instanceof JsonArray)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(path);
                    sb2.append('[');
                    sb2.append(i);
                    sb2.append(']');
                    arrayList.addAll(LIZIZ((JsonArray) jsonElement, (JsonArray) jsonElement2, StringBuilderCache.release(sb2)));
                } else if (!Intrinsics.areEqual(jsonElement, jsonElement2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(path);
                    sb3.append('[');
                    sb3.append(i);
                    sb3.append(']');
                    arrayList.add(new JsonDiff(StringBuilderCache.release(sb3), "mod", jsonElement, jsonElement2));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.ut.jso15", "com13jar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    public static List LIZ(JsonObject obj1, JsonObject obj2, String path) {
        Intrinsics.checkNotNullParameter(obj1, "obj1");
        Intrinsics.checkNotNullParameter(obj2, "obj2");
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList arrayList = new ArrayList();
        try {
            Set<String> setKeySet = obj1.keySet();
            Set<String> setKeySet2 = obj2.keySet();
            Intrinsics.checkNotNull(setKeySet);
            Intrinsics.checkNotNull(setKeySet2);
            for (String str : SetsKt___SetsKt.minus((Set) setKeySet, (Iterable) setKeySet2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZJ(path));
                sb.append(str);
                arrayList.add(new JsonDiff(StringBuilderCache.release(sb), "del", obj1.get(str), null));
            }
            for (String str2 : SetsKt___SetsKt.minus((Set) setKeySet2, (Iterable) setKeySet)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LIZJ(path));
                sb2.append(str2);
                arrayList.add(new JsonDiff(StringBuilderCache.release(sb2), "add", null, obj2.get(str2)));
            }
            for (String str3 : CollectionsKt___CollectionsKt.intersect(setKeySet, setKeySet2)) {
                JsonElement jsonElement = obj1.get(str3);
                JsonElement jsonElement2 = obj2.get(str3);
                if ((jsonElement instanceof JsonObject) && (jsonElement2 instanceof JsonObject)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(LIZJ(path));
                    sb3.append(str3);
                    arrayList.addAll(LIZ((JsonObject) jsonElement, (JsonObject) jsonElement2, StringBuilderCache.release(sb3)));
                } else if ((jsonElement instanceof JsonArray) && (jsonElement2 instanceof JsonArray)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(LIZJ(path));
                    sb4.append(str3);
                    arrayList.addAll(LIZIZ((JsonArray) jsonElement, (JsonArray) jsonElement2, StringBuilderCache.release(sb4)));
                } else if (!Intrinsics.areEqual(jsonElement, jsonElement2)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(LIZJ(path));
                    sb5.append(str3);
                    arrayList.add(new JsonDiff(StringBuilderCache.release(sb5), "mod", jsonElement, jsonElement2));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.ut.jso15", "com13j", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }
}
