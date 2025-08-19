package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0i9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235550i9G {
    public static boolean LIZ = true;
    public static boolean LIZIZ = true;
    public static final CopyOnWriteArrayList<InterfaceC1235570i9I> LIZJ;

    static {
        CopyOnWriteArrayList<InterfaceC1235570i9I> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(new InterfaceC1235570i9I() { // from class: X.0i9D
            /* JADX WARN: Type inference failed for: r5v1, types: [X.0i9E, java.lang.Object] */
            @Override // X.InterfaceC1235570i9I
            public final void LIZ(String str, List list) {
                String strRelease = str;
                List<C1235560i9H> list2 = (List) CollectionsKt___CollectionsKt.chunked(list, C1235590i9K.LJII.LJ().LIZIZ()).get(0);
                if (list2.isEmpty()) {
                    return;
                }
                boolean z = C1235550i9G.LIZ;
                C1235510i9C c1235510i9CLJ = C1235590i9K.LJII.LJ();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                String strLIZIZ = "";
                int iLIZLLL = 0;
                Map<String, ?> map = null;
                for (C1235560i9H c1235560i9H : list2) {
                    StringBuilder sb = new StringBuilder();
                    Map<String, ?> map2 = (Map) C1242220iK1.LIZ(C1242220iK1.LIZJ(c1235560i9H), Map.class);
                    if (map2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SampleControl ItemParams=");
                        sb2.append(map2);
                        StringBuilderCache.release(sb2);
                        for (C471550IUk c471550IUk : c1235510i9CLJ.LIZ()) {
                            if (SecRulerAdapter.LIZJ.LIZ(c471550IUk.LIZ(), map2)) {
                                if (sb.length() > 0) {
                                    sb.append("|");
                                }
                                sb.append(c471550IUk.LIZIZ());
                                if (iLIZLLL == 0 || c471550IUk.LIZLLL() < iLIZLLL) {
                                    iLIZLLL = c471550IUk.LIZLLL();
                                    strLIZIZ = c471550IUk.LIZIZ();
                                }
                            }
                        }
                        String string = sb.toString();
                        Intrinsics.checkExpressionValueIsNotNull(string, "hitFeatures.toString()");
                        c1235560i9H.LIZIZ(string);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SampleControl ItemResult HitFeatures=");
                        sb3.append(c1235560i9H.LIZ());
                        sb3.append(" ,MatchKey=");
                        sb3.append(strLIZIZ);
                        sb3.append(" ,MatchValue=");
                        sb3.append(iLIZLLL);
                        StringBuilderCache.release(sb3);
                        if (Intrinsics.areEqual(map2.get("traffic_type"), "external")) {
                            map = map2;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                    }
                }
                Map<String, ?> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("traces_length", Integer.valueOf(list2.size())));
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
                C1235250i8m.LIZIZ("RouteEventCollector", "SampleControl ExternalParams=" + mapMutableMapOf);
                StringBuilder sb4 = new StringBuilder();
                for (C471550IUk c471550IUk2 : c1235510i9CLJ.LJFF()) {
                    if (SecRulerAdapter.LIZJ.LIZ(c471550IUk2.LIZ(), mapMutableMapOf)) {
                        if (sb4.length() > 0) {
                            sb4.append("|");
                        }
                        sb4.append(c471550IUk2.LIZIZ());
                        if (iLIZLLL == 0 || c471550IUk2.LIZLLL() < iLIZLLL) {
                            iLIZLLL = c471550IUk2.LIZLLL();
                            strLIZIZ = c471550IUk2.LIZIZ();
                        }
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("samplerControl: FinalResult hitFeatures=");
                sb5.append((Object) sb4);
                sb5.append(" ,key=");
                sb5.append(strLIZIZ);
                sb5.append(" ,value=");
                sb5.append(iLIZLLL);
                StringBuilderCache.release(sb5);
                Pair pair = new Pair(strLIZIZ, Integer.valueOf(iLIZLLL));
                if (strRelease != null) {
                    if (((CharSequence) pair.getFirst()).length() > 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append((String) pair.getFirst());
                        sb6.append('|');
                        sb6.append(strRelease);
                        strRelease = StringBuilderCache.release(sb6);
                    }
                    pair = new Pair(strRelease, 1);
                }
                if (((Number) pair.getSecond()).intValue() > 0) {
                    for (C1235560i9H c1235560i9H2 : list2) {
                        if (c1235560i9H2 instanceof C1235410i92) {
                            C1235410i92 c1235410i92 = (C1235410i92) c1235560i9H2;
                            c1235410i92.LIZJ(null);
                            c1235410i92.LJFF(null);
                        } else if (c1235560i9H2 instanceof C1235420i93) {
                            ((C1235420i93) c1235560i9H2).LIZJ(null);
                        }
                    }
                    Object obj = null;
                    final String strLIZJ = C1242220iK1.LIZJ(list2);
                    final int size = list.size();
                    final String str2 = "";
                    ?? r5 = new Object(str2, strLIZJ, size) { // from class: X.0i9E

                        @SerializedName("hit_features")
                        public String LIZ;

                        @SerializedName("traces")
                        public final String LIZIZ;

                        @SerializedName("traces_length")
                        public final int LIZJ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C1235530i9E) {
                                return CheckNpe.checkEqual(((C1235530i9E) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("OnceLinkEvent:%s,%s,%s", LIZ());
                        }

                        public final int LIZIZ() {
                            return this.LIZJ;
                        }

                        public final void LIZJ(String str3) {
                            this.LIZ = str3;
                        }

                        {
                            this.LIZ = str2;
                            this.LIZIZ = strLIZJ;
                            this.LIZJ = size;
                        }
                    };
                    r5.LIZJ((String) pair.getFirst());
                    if (C1235550i9G.LIZ) {
                        boolean z2 = C1236240iAN.LIZ;
                        C1236240iAN.LIZIZ(new JSONObject(C1242220iK1.LIZJ(r5)), (Integer) pair.getSecond(), "route_trace_event");
                    }
                    if (C1235590i9K.LJII.LJ().LJ()) {
                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("traces_length", String.valueOf(r5.LIZIZ())));
                        boolean z3 = C1236240iAN.LIZ;
                        Object objLIZ = C1242220iK1.LIZ(C1242220iK1.LIZJ(r5), Map.class);
                        if (objLIZ instanceof Map) {
                            obj = objLIZ;
                        }
                        C1236240iAN.LJI(((Number) pair.getSecond()).intValue(), "route_trace_event", (Map) obj, mapMapOf);
                    }
                    if (C1235550i9G.LIZIZ) {
                        boolean z4 = C1236240iAN.LIZ;
                        C1236240iAN.LIZLLL(((Number) pair.getSecond()).intValue(), "route_trace", new JSONObject(C1242220iK1.LIZJ(r5)));
                    }
                    C1235250i8m.LIZIZ("RouteEventCollector", "upload finished");
                }
            }
        });
        copyOnWriteArrayList.add(new InterfaceC1235570i9I() { // from class: X.0i9F
            @Override // X.InterfaceC1235570i9I
            public final void LIZ(String str, List list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LOG=");
                sb.append(C1242220iK1.LIZJ(list));
                C1235250i8m.LIZIZ("RouteEventCollector", StringBuilderCache.release(sb));
            }
        });
        LIZJ = copyOnWriteArrayList;
    }
}
