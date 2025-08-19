package com.bytedance.android.live.browser.jsbridge.protobuf;

import X.C0E5W;
import X.C1438550nQg;
import X.C1438600nQl;
import X.C708702iw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes25.dex */
public final class ExternalProtobufShrinkConfigs {
    public static final Companion LIZIZ = new Companion();
    public final Map<String, C1438550nQg> LIZ;

    public static final class Companion extends C708702iw<ExternalProtobufShrinkConfigs> {
        public Companion() {
            super("protobuf/shrink_config.json", "", AFLambdaS443S0000000_30.get$arr$(10));
        }
    }

    public ExternalProtobufShrinkConfigs(BufferedReader bufferedReader) {
        JsonObject asJsonObject = C0E5W.LIZLLL.parse(bufferedReader).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        Set<String> setKeySet = asJsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        Map<String, C1438550nQg> map = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new ALambdaS914S0100000_30(asJsonObject, 773)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            LIZ((C1438550nQg) it.next(), map, linkedHashMap, true);
        }
        this.LIZ = linkedHashMap;
    }

    public final C1438550nQg LIZ(C1438550nQg c1438550nQg, Map<String, C1438550nQg> map, Map<String, C1438550nQg> map2, boolean z) {
        C1438600nQl c1438600nQl = (C1438600nQl) c1438550nQg.LIZLLL.get(C1438600nQl.class);
        if (c1438600nQl == null) {
            if (!c1438550nQg.LIZJ.isEmpty() || !c1438550nQg.LIZLLL.isEmpty()) {
                c1438550nQg = new C1438550nQg(c1438550nQg.LIZ, c1438550nQg.LIZIZ, MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(c1438550nQg.LIZJ), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438550nQg>) 24))), SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.mapNotNull(MapsKt___MapsKt.asSequence(c1438550nQg.LIZLLL), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438550nQg>) 25))));
            }
            if (z) {
                map2.put(c1438550nQg.LIZ, c1438550nQg);
            }
            return c1438550nQg;
        }
        C1438550nQg c1438550nQgLIZ = map2.get(c1438600nQl.LIZIZ);
        if (c1438550nQgLIZ == null) {
            C1438550nQg c1438550nQg2 = map.get(c1438600nQl.LIZIZ);
            if (c1438550nQg2 != null) {
                c1438550nQgLIZ = LIZ(c1438550nQg2, map, map2, true);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to find [");
                sb.append(c1438600nQl.LIZIZ);
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        C1438550nQg c1438550nQg3 = new C1438550nQg(c1438550nQg.LIZ, SetsKt___SetsKt.plus((Set) c1438550nQg.LIZIZ, (Iterable) c1438550nQgLIZ.LIZIZ), MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.plus(MapsKt___MapsKt.asSequence(c1438550nQg.LIZJ), SequencesKt___SequencesKt.filterNot(MapsKt___MapsKt.asSequence(c1438550nQgLIZ.LIZJ), new ALambdaS914S0100000_30(c1438550nQg, 771))), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438550nQg>) 24))), SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filterNot(CollectionsKt___CollectionsKt.asSequence(c1438550nQgLIZ.LIZLLL.entrySet()), new ALambdaS914S0100000_30(c1438550nQg, 772)), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438550nQg>) 25))));
        if (z) {
            map2.put(c1438550nQg3.LIZ, c1438550nQg3);
        }
        return c1438550nQg3;
    }
}
