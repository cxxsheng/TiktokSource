package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0EeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373780EeL {
    public static final Map<Character, String> LIZ;
    public static final Map<String, String> LIZIZ;

    static {
        Map<Character, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to('0', "ZX"), TuplesKt.to('1', "CV"), TuplesKt.to('2', "BN"), TuplesKt.to('3', "ML"), TuplesKt.to('4', "KJ"), TuplesKt.to('5', "HG"), TuplesKt.to('6', "GF"), TuplesKt.to('7', "DL"), TuplesKt.to('8', "SX"), TuplesKt.to('9', "AQ"), TuplesKt.to('-', "PV"), TuplesKt.to('.', "XA"));
        LIZ = mapMapOf;
        Set<Map.Entry<Character, String>> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getValue(), String.valueOf(((Character) entry.getKey()).charValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LIZIZ = linkedHashMap;
    }

    public static String LIZ(double d) {
        Object objCreateFailure;
        Object obj = "";
        try {
            String strValueOf = String.valueOf(d);
            ArrayList arrayList = new ArrayList(strValueOf.length());
            for (int i = 0; i < strValueOf.length(); i++) {
                String str = LIZ.get(Character.valueOf(strValueOf.charAt(i)));
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
            objCreateFailure = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.DigitalConfusion", "code", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static Double LIZIZ(String confused) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(confused, "confused");
        try {
            List listChunked = StringsKt___StringsKt.chunked(confused, 2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
            Iterator it = listChunked.iterator();
            while (it.hasNext()) {
                String str = (String) ((LinkedHashMap) LIZIZ).get((String) it.next());
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
            objCreateFailure = Double.valueOf(Double.parseDouble(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.DigitalConfusion", "dec", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Double) objCreateFailure;
    }
}
