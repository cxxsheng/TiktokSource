package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053220dPB {
    public static final ArrayList<ITrackContext> LJFF(InterfaceC1051350dMA interfaceC1051350dMA) {
        ArrayList<ITrackContext> arrayList = new ArrayList<>();
        while (interfaceC1051350dMA != null) {
            ITrackContext iTrackContextMh = interfaceC1051350dMA.mh();
            if (iTrackContextMh != null) {
                arrayList.add(iTrackContextMh);
            }
            interfaceC1051350dMA = interfaceC1051350dMA.referrerTrackNode();
        }
        return arrayList;
    }

    public static final void LJI(String eventName, String paramName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评论责任链埋点");
        sb.append(eventName);
        sb.append("的参数：");
        sb.append(paramName);
        sb.append("不允许覆盖，有问题请联系@luoyao.01");
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }

    public static final void LJ(AbstractC20793016Ib abstractC20793016Ib, List trackContexts) {
        Intrinsics.checkNotNullParameter(abstractC20793016Ib, "<this>");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        C03B7 c03b7LIZ = C03BD.LIZ("post_comment", trackContexts);
        if (c03b7LIZ != null) {
            for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (((HashMap) abstractC20793016Ib.LJIILIIL).containsKey(str) && !C11IU.LIZ("post_comment", str)) {
                    LJI("post_comment", str);
                } else {
                    abstractC20793016Ib.LIZLLL(str, String.valueOf(value));
                }
            }
        }
    }

    public static final void LIZIZ(AbstractC20793016Ib abstractC20793016Ib, InterfaceC1051350dMA interfaceC1051350dMA, SupportedCmtTrackChainEvents event) {
        Intrinsics.checkNotNullParameter(abstractC20793016Ib, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (interfaceC1051350dMA == null) {
            return;
        }
        Map<String, String> map = abstractC20793016Ib.LJIILIIL;
        C03B7 c03b7 = new C03B7();
        C1051340dM9.LIZ(interfaceC1051350dMA, c03b7, event.getEventName());
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            HashMap map2 = (HashMap) map;
            if (map2.containsKey(str) && !Intrinsics.areEqual(map2.get(str), "") && !C11IU.LIZ(event.getEventName(), str)) {
                LJI(event.getEventName(), str);
            } else {
                abstractC20793016Ib.LIZLLL(str, String.valueOf(value));
            }
        }
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, String eventName, List trackContexts) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        C03B7 c03b7LIZ = C03BD.LIZ(eventName, trackContexts);
        if (c03b7LIZ != null) {
            for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (eventMapBuilder.containsKey(str) && !C11IU.LIZ(eventName, str)) {
                    LJI(eventName, str);
                } else {
                    eventMapBuilder.appendParam(str, String.valueOf(value));
                }
            }
        }
    }

    public static final EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, InterfaceC1051350dMA interfaceC1051350dMA, SupportedCmtTrackChainEvents event) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (interfaceC1051350dMA == null) {
            return eventMapBuilder;
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        C03B7 c03b7 = new C03B7();
        C1051340dM9.LIZ(interfaceC1051350dMA, c03b7, event.getEventName());
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (mapBuilder.containsKey(str) && StringExtKt.isNotNullOrEmpty(mapBuilder.get(str)) && !C11IU.LIZ(event.getEventName(), str)) {
                LJI(event.getEventName(), str);
            } else if (value instanceof Integer) {
                eventMapBuilder.appendParam(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                eventMapBuilder.appendParam(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                eventMapBuilder.appendParam(str, value);
            } else if (value instanceof String) {
                eventMapBuilder.appendParam(str, (String) value);
            } else {
                eventMapBuilder.appendParam(str, value);
            }
        }
        return eventMapBuilder;
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, InterfaceC1051350dMA interfaceC1051350dMA, SupportedCmtTrackChainEvents event) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (interfaceC1051350dMA == null) {
            return;
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        C03B7 c03b7 = new C03B7();
        C1051340dM9.LIZ(interfaceC1051350dMA, c03b7, event.getEventName());
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (mapBuilder.containsKey(str) && StringExtKt.isNotNullOrEmpty(mapBuilder.get(str)) && !C11IU.LIZ(event.getEventName(), str)) {
                LJI(event.getEventName(), str);
            } else if (value instanceof Integer) {
                eventMapBuilder.appendParam(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                eventMapBuilder.appendParam(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                eventMapBuilder.appendParam(str, value);
            } else if (value instanceof String) {
                eventMapBuilder.appendParam(str, (String) value);
            } else {
                eventMapBuilder.appendParam(str, value);
            }
        }
    }
}
