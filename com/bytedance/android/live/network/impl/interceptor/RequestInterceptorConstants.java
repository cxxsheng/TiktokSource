package com.bytedance.android.live.network.impl.interceptor;

import X.C1440620nU1;
import com.bytedance.android.live.base.model.NameValuePair;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class RequestInterceptorConstants {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(new Pair("anchor_id", "anchor_open_id"), new Pair("to_user_id", "to_user_open_id"), new Pair("from_user_id", "from_user_open_id"), new Pair("user_id", "open_user_id"), new Pair("rival_user_id", "rival_open_id"), new Pair("rival_user_id_str", "rival_open_id_str"), new Pair("invite_user_id", "invite_open_id"), new Pair("source_user_id", "source_user_open_id"), new Pair("invite_uid", "invite_open_id"), new Pair("control_user_id", "control_open_id"), new Pair("mvp_uid", "mvp_open_id"), new Pair("loser_id", "loser_open_id"), new Pair("singer_id", "singer_open_id"), new Pair("mock_user_id", "mock_open_id"), new Pair("lucky_user_id", "lucky_user_open_id"), new Pair("target_uid", "target_open_id"));

    @JvmStatic
    public static final JsonObject LIZ(JsonObject inArgs) {
        Intrinsics.checkNotNullParameter(inArgs, "inArgs");
        final JsonObject jsonObjectDeepCopy = inArgs.deepCopy();
        Set<String> setKeySet = inArgs.keySet();
        Set<Map.Entry<String, JsonElement>> setEntrySet = inArgs.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            final Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(setKeySet);
            Intrinsics.checkNotNullExpressionValue(entry.getKey(), "<get-key>(...)");
            new Function2<String, String, Unit>() { // from class: com.bytedance.android.live.network.impl.interceptor.RequestInterceptorConstants$appendFuseParams$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                    String newKey = str2;
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    Intrinsics.checkNotNullParameter(newKey, "newKey");
                    jsonObjectDeepCopy.add(newKey, entry.getValue());
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        return jsonObjectDeepCopy;
    }

    @JvmStatic
    public static final JSONObject LIZJ(JSONObject inArgs) throws JSONException {
        Intrinsics.checkNotNullParameter(inArgs, "inArgs");
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = inArgs.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        SequencesKt___SequencesKt.toSet(SequencesKt__SequencesKt.asSequence(itKeys));
        Iterator<String> itKeys2 = inArgs.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next = itKeys2.next();
            Object obj = inArgs.get(next);
            jSONObject.put(next, obj);
            Intrinsics.checkNotNull(next);
            new ALambdaS606S0200000_30(jSONObject, obj, 9);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final List<NameValuePair> LIZIZ(List<? extends NameValuePair> inArgs) {
        Intrinsics.checkNotNullParameter(inArgs, "inArgs");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(inArgs);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inArgs, 10));
        Iterator<? extends NameValuePair> it = inArgs.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getName());
        }
        CollectionsKt___CollectionsKt.toSet(arrayList2);
        Iterator it2 = ((ArrayList) inArgs).iterator();
        while (it2.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it2.next();
            Intrinsics.checkNotNullExpressionValue(nameValuePair.getName(), "getName(...)");
            new ALambdaS606S0200000_30((List) arrayList, (List<NameValuePair>) nameValuePair, (NameValuePair) 8);
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<C1440620nU1> LIZLLL(List<? extends C1440620nU1> inArgs) {
        Intrinsics.checkNotNullParameter(inArgs, "inArgs");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(inArgs);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inArgs, 10));
        Iterator<? extends C1440620nU1> it = inArgs.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().a);
        }
        CollectionsKt___CollectionsKt.toSet(arrayList2);
        Iterator it2 = ((ArrayList) inArgs).iterator();
        while (it2.hasNext()) {
            C1440620nU1 c1440620nU1 = (C1440620nU1) it2.next();
            Intrinsics.checkNotNullExpressionValue(c1440620nU1.a, "getName(...)");
            new ALambdaS606S0200000_30((List) arrayList, (List<C1440620nU1>) c1440620nU1, (C1440620nU1) 10);
        }
        return arrayList;
    }
}
