package com.bytedance.android.annie.protobuf;

import X.C1438460nQX;
import X.C1438520nQd;
import X.C712602jZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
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
    public final Map<String, C1438460nQX> LIZ;

    public static final class Companion extends C712602jZ<ExternalProtobufShrinkConfigs> {
        public Companion() {
            super("protobuf/shrink_config.json", "", AFLambdaS443S0000000_30.get$arr$(2));
        }
    }

    public ExternalProtobufShrinkConfigs(String channel, JsonObject shrinkJson) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(shrinkJson, "shrinkJson");
        Set<String> setKeySet = shrinkJson.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "this@shallowToMap.keySet()");
        Map<String, C1438460nQX> map = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(setKeySet), new ALambdaS914S0100000_30(shrinkJson, 5)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            LIZ((C1438460nQX) it.next(), map, linkedHashMap, true);
        }
        this.LIZ = linkedHashMap;
    }

    public final C1438460nQX LIZ(C1438460nQX c1438460nQX, Map<String, C1438460nQX> map, Map<String, C1438460nQX> map2, boolean z) {
        C1438520nQd c1438520nQd = (C1438520nQd) c1438460nQX.LIZLLL.get(C1438520nQd.class);
        if (c1438520nQd == null) {
            if (!c1438460nQX.LIZJ.isEmpty() || !c1438460nQX.LIZLLL.isEmpty()) {
                c1438460nQX = new C1438460nQX(c1438460nQX.LIZ, c1438460nQX.LIZIZ, MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(c1438460nQX.LIZJ), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438460nQX>) 0))), SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.mapNotNull(MapsKt___MapsKt.asSequence(c1438460nQX.LIZLLL), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438460nQX>) 1))));
            }
            if (z) {
                map2.put(c1438460nQX.LIZ, c1438460nQX);
            }
            return c1438460nQX;
        }
        C1438460nQX c1438460nQXLIZ = map2.get(c1438520nQd.LIZIZ);
        if (c1438460nQXLIZ == null) {
            C1438460nQX c1438460nQX2 = map.get(c1438520nQd.LIZIZ);
            if (c1438460nQX2 != null) {
                c1438460nQXLIZ = LIZ(c1438460nQX2, map, map2, true);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to find [");
                sb.append(c1438520nQd.LIZIZ);
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        C1438460nQX c1438460nQX3 = new C1438460nQX(c1438460nQX.LIZ, SetsKt___SetsKt.plus((Set) c1438460nQX.LIZIZ, (Iterable) c1438460nQXLIZ.LIZIZ), MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.plus(MapsKt___MapsKt.asSequence(c1438460nQX.LIZJ), SequencesKt___SequencesKt.filterNot(MapsKt___MapsKt.asSequence(c1438460nQXLIZ.LIZJ), new ALambdaS914S0100000_30(c1438460nQX, 3))), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438460nQX>) 0))), SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filterNot(CollectionsKt___CollectionsKt.asSequence(c1438460nQXLIZ.LIZLLL.entrySet()), new ALambdaS914S0100000_30(c1438460nQX, 4)), new ALambdaS253S0300000_30(this, (ExternalProtobufShrinkConfigs) map, map2, (Map<String, C1438460nQX>) 1))));
        if (z) {
            map2.put(c1438460nQX3.LIZ, c1438460nQX3);
        }
        return c1438460nQX3;
    }
}
