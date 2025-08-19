package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0cKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012160cKx {
    public static final boolean LIZIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(String str) {
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) || StringsKt__StringsJVMKt.equals(str, "true", true)) {
            return true;
        }
        return false;
    }

    public static final DCardLynxLayer LIZ(DCard dCard) {
        C1011420cJl next;
        Intrinsics.checkNotNullParameter(dCard, "<this>");
        Iterator<C1011420cJl> it = dCard.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof DCardLynxLayer) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof DCardLynxLayer)) {
            return null;
        }
        return (DCardLynxLayer) next;
    }

    public static final Map<String, Object> LJFF(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt__SequencesKt.asSequence(itKeys);
        HashMap map = new HashMap();
        for (Object obj : sequenceAsSequence) {
            Object objLJFF = jSONObject.get((String) obj);
            if (objLJFF instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objLJFF;
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    Pair pair = new Pair(String.valueOf(iNextInt), jSONArray.get(iNextInt));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                objLJFF = CollectionsKt___CollectionsKt.toList(LJFF(new JSONObject(linkedHashMap)).values());
            } else if (objLJFF instanceof JSONObject) {
                objLJFF = LJFF((JSONObject) objLJFF);
            } else if (Intrinsics.areEqual(objLJFF, JSONObject.NULL)) {
                objLJFF = "";
            }
            map.put(obj, objLJFF);
        }
        return map;
    }

    public static final <T, INPUT extends XBaseParamModel, OUTPUT extends XBaseResultModel> T LIZJ(XCoreIDLBridgeMethod<INPUT, OUTPUT> xCoreIDLBridgeMethod, Class<T> clazz) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        Intrinsics.checkNotNullParameter(xCoreIDLBridgeMethod, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        XContextProviderFactory contextProviderFactory2 = xCoreIDLBridgeMethod.getContextProviderFactory();
        if (contextProviderFactory2 == null || (t2 = (T) contextProviderFactory2.provideInstance(clazz)) == null) {
            XContextProviderFactory contextProviderFactory3 = xCoreIDLBridgeMethod.getContextProviderFactory();
            if (contextProviderFactory3 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null) {
                return (T) contextProviderFactory.provideInstance(clazz);
            }
            return null;
        }
        return t2;
    }

    public static final <T> T LIZLLL(CopyOnWriteArrayList<T> copyOnWriteArrayList, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                if (next != null) {
                    copyOnWriteArrayList.remove(next);
                    return next;
                }
            }
        }
        return null;
    }
}
