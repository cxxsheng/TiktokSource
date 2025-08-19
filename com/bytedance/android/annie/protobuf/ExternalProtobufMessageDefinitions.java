package com.bytedance.android.annie.protobuf;

import X.C1438340nQL;
import X.C712602jZ;
import android.util.SparseArray;
import com.amap.api.col.s.cj;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes25.dex */
public final class ExternalProtobufMessageDefinitions {
    public static final Companion LIZIZ = new Companion();
    public final Map<String, Message> LIZ;

    public static final class Companion extends C712602jZ<ExternalProtobufMessageDefinitions> {
        public Companion() {
            super("protobuf/definitions.json", "protobuf/definitions_v2.json", AFLambdaS443S0000000_30.get$arr$(1));
        }
    }

    public final Message LIZ(String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.LIZ.get(fqName);
    }

    public ExternalProtobufMessageDefinitions(String channel, JsonObject defJson) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(defJson, "defJson");
        Set<String> setKeySet = defJson.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "this@shallowToMap.keySet()");
        this.LIZ = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new ALambdaS914S0100000_30(defJson, 1))));
    }

    public static final class Message {
        public final SparseArray<C1438340nQL> LIZ;

        public Message() {
            throw null;
        }

        public Message(String fqName, final JsonObject jsonObject) {
            boolean asBoolean;
            String asString;
            final String asString2;
            final String asString3;
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            SparseArray<C1438340nQL> sparseArray = new SparseArray<>(jsonObject.size());
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "jsonObject.keySet()");
            for (Pair pair : SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new Function1<String, Pair<? extends String, ? extends JsonObject>>() { // from class: com.bytedance.android.annie.protobuf.ExternalProtobufMessageDefinitions$Message$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends JsonObject> invoke(String str) {
                    String str2 = str;
                    return new Pair<>(str2, jsonObject.getAsJsonObject(str2));
                }
            })) {
                String fieldName = (String) pair.getFirst();
                JsonObject info = (JsonObject) pair.getSecond();
                Intrinsics.checkNotNullExpressionValue(fieldName, "fieldName");
                Intrinsics.checkNotNullExpressionValue(info, "info");
                int asInt = info.get("i").getAsInt();
                int asInt2 = info.get("t").getAsInt();
                JsonElement jsonElement = info.get("r");
                if (jsonElement != null) {
                    asBoolean = jsonElement.getAsBoolean();
                } else {
                    asBoolean = false;
                }
                Pair pair2 = null;
                if (asInt2 != 20) {
                    if (asInt2 != 21) {
                        asString = null;
                    } else {
                        JsonObject asJsonObject = info.get(cj.k).getAsJsonObject();
                        final int asInt3 = asJsonObject.get("t").getAsInt();
                        JsonElement jsonElement2 = asJsonObject.get("fq");
                        if (jsonElement2 != null) {
                            asString2 = jsonElement2.getAsString();
                        } else {
                            asString2 = null;
                        }
                        C1438340nQL c1438340nQL = new C1438340nQL(asInt3, asString2) { // from class: X.0nQN
                        };
                        JsonObject asJsonObject2 = info.get("v").getAsJsonObject();
                        final int asInt4 = asJsonObject2.get("t").getAsInt();
                        JsonElement jsonElement3 = asJsonObject2.get("fq");
                        if (jsonElement3 != null) {
                            asString3 = jsonElement3.getAsString();
                        } else {
                            asString3 = null;
                        }
                        asString = null;
                        pair2 = new Pair(c1438340nQL, new C1438340nQL(asInt4, asString3) { // from class: X.0nQO
                        });
                    }
                } else {
                    asString = info.get("fq").getAsString();
                }
                C1438340nQL c1438340nQL2 = new C1438340nQL(fieldName, asInt, asInt2, asBoolean, asString, pair2);
                sparseArray.put(c1438340nQL2.LIZIZ, c1438340nQL2);
            }
            this.LIZ = sparseArray;
        }
    }
}
