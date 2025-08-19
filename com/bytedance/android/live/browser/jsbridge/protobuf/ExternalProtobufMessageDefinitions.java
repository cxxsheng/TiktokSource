package com.bytedance.android.live.browser.jsbridge.protobuf;

import X.C0E5W;
import X.C1438280nQF;
import X.C708702iw;
import android.util.SparseArray;
import com.amap.api.col.s.cj;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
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

    public static final class Companion extends C708702iw<ExternalProtobufMessageDefinitions> {
        public Companion() {
            super("protobuf/definitions.json", "protobuf/definitions_v2.json", AFLambdaS443S0000000_30.get$arr$(9));
        }
    }

    public final Message LIZ(String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.LIZ.get(fqName);
    }

    public ExternalProtobufMessageDefinitions(BufferedReader bufferedReader) {
        JsonObject asJsonObject = C0E5W.LIZLLL.parse(bufferedReader).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        Set<String> setKeySet = asJsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        this.LIZ = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new ALambdaS914S0100000_30(asJsonObject, 769)));
    }

    public static final class Message {
        public final SparseArray<C1438280nQF> LIZ;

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
            SparseArray<C1438280nQF> sparseArray = new SparseArray<>(jsonObject.size());
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (Pair pair : SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new Function1<String, Pair<? extends String, ? extends JsonObject>>() { // from class: com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufMessageDefinitions$Message$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends JsonObject> invoke(String str) {
                    String str2 = str;
                    return new Pair<>(str2, jsonObject.getAsJsonObject(str2));
                }
            })) {
                String name = (String) pair.getFirst();
                JsonObject jsonObject2 = (JsonObject) pair.getSecond();
                Intrinsics.checkNotNull(name);
                Intrinsics.checkNotNull(jsonObject2);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(jsonObject2, "jsonObject");
                int asInt = jsonObject2.get("i").getAsInt();
                int asInt2 = jsonObject2.get("t").getAsInt();
                JsonElement jsonElement = jsonObject2.get("r");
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
                        JsonObject asJsonObject = jsonObject2.get(cj.k).getAsJsonObject();
                        final int asInt3 = asJsonObject.get("t").getAsInt();
                        JsonElement jsonElement2 = asJsonObject.get("fq");
                        if (jsonElement2 != null) {
                            asString2 = jsonElement2.getAsString();
                        } else {
                            asString2 = null;
                        }
                        C1438280nQF c1438280nQF = new C1438280nQF(asInt3, asString2) { // from class: X.0nQE
                        };
                        JsonObject asJsonObject2 = jsonObject2.get("v").getAsJsonObject();
                        final int asInt4 = asJsonObject2.get("t").getAsInt();
                        JsonElement jsonElement3 = asJsonObject2.get("fq");
                        if (jsonElement3 != null) {
                            asString3 = jsonElement3.getAsString();
                        } else {
                            asString3 = null;
                        }
                        asString = null;
                        pair2 = new Pair(c1438280nQF, new C1438280nQF(asInt4, asString3) { // from class: X.0nQG
                        });
                    }
                } else {
                    asString = jsonObject2.get("fq").getAsString();
                }
                C1438280nQF c1438280nQF2 = new C1438280nQF(name, asInt, asInt2, asBoolean, asString, pair2);
                sparseArray.put(c1438280nQF2.LIZIZ, c1438280nQF2);
            }
            this.LIZ = sparseArray;
        }
    }
}
