package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C598702Fa {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ(JSONArray arr1, JSONArray arr2, String path) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(arr1, "arr1");
        Intrinsics.checkNotNullParameter(arr2, "arr2");
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList arrayList = new ArrayList();
        try {
            int length = arr1.length();
            int length2 = arr2.length();
            int iMax = Math.max(length, length2);
            for (int i = 0; i < iMax; i++) {
                Object objOpt2 = null;
                if (i < length) {
                    objOpt = arr1.opt(i);
                } else {
                    objOpt = null;
                }
                if (i < length2) {
                    objOpt2 = arr2.opt(i);
                }
                if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(path);
                    sb.append('[');
                    sb.append(i);
                    sb.append(']');
                    arrayList.addAll(LIZ(StringBuilderCache.release(sb), (JSONObject) objOpt, (JSONObject) objOpt2));
                } else if ((objOpt instanceof JSONArray) && (objOpt2 instanceof JSONArray)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(path);
                    sb2.append('[');
                    sb2.append(i);
                    sb2.append(']');
                    arrayList.addAll(LIZIZ((JSONArray) objOpt, (JSONArray) objOpt2, StringBuilderCache.release(sb2)));
                } else if (!Intrinsics.areEqual(objOpt, objOpt2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(path);
                    sb3.append('[');
                    sb3.append(i);
                    sb3.append(']');
                    arrayList.add(new C598902Fc(StringBuilderCache.release(sb3), "modified", objOpt, objOpt2));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.jso15", "com13jar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    public static List LIZ(String path, JSONObject obj1, JSONObject obj2) {
        Intrinsics.checkNotNullParameter(obj1, "obj1");
        Intrinsics.checkNotNullParameter(obj2, "obj2");
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> itKeys = obj1.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Set set = SequencesKt___SequencesKt.toSet(SequencesKt__SequencesKt.asSequence(itKeys));
            Iterator<String> itKeys2 = obj2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            Set set2 = SequencesKt___SequencesKt.toSet(SequencesKt__SequencesKt.asSequence(itKeys2));
            for (String str : SetsKt___SetsKt.minus(set, (Iterable) set2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(path);
                sb.append('.');
                sb.append(str);
                arrayList.add(new C598902Fc(StringBuilderCache.release(sb), "deleted", obj1.opt(str), null));
            }
            for (String str2 : SetsKt___SetsKt.minus(set2, (Iterable) set)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(path);
                sb2.append('.');
                sb2.append(str2);
                arrayList.add(new C598902Fc(StringBuilderCache.release(sb2), "added", null, obj2.opt(str2)));
            }
            for (String str3 : CollectionsKt___CollectionsKt.intersect(set, set2)) {
                Object objOpt = obj1.opt(str3);
                Object objOpt2 = obj2.opt(str3);
                if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(path);
                    sb3.append('.');
                    sb3.append(str3);
                    arrayList.addAll(LIZ(StringBuilderCache.release(sb3), (JSONObject) objOpt, (JSONObject) objOpt2));
                } else if ((objOpt instanceof JSONArray) && (objOpt2 instanceof JSONArray)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(path);
                    sb4.append('.');
                    sb4.append(str3);
                    arrayList.addAll(LIZIZ((JSONArray) objOpt, (JSONArray) objOpt2, StringBuilderCache.release(sb4)));
                } else if (!Intrinsics.areEqual(objOpt, objOpt2)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(path);
                    sb5.append('.');
                    sb5.append(str3);
                    arrayList.add(new C598902Fc(StringBuilderCache.release(sb5), "modified", objOpt, objOpt2));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.jso15", "com13j", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }
}
