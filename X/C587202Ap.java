package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.02Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587202Ap {
    public static final Map<String, InterfaceC586702Ak> LIZ;

    static {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC586702Ak[]{new InterfaceC586702Ak() { // from class: X.02An
            @Override // X.InterfaceC586702Ak
            public final int LIZ() {
                return 1;
            }

            @Override // X.InterfaceC586702Ak
            public final int LIZIZ() {
                return 2;
            }

            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "&&";
            }

            @Override // X.InterfaceC586702Ak
            public final boolean LIZLLL(List<? extends Object> args) {
                Intrinsics.checkNotNullParameter(args, "args");
                for (Object obj : args) {
                    if (!(obj instanceof Boolean)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Logical AND operator expects Boolean arguments, but got ");
                        sb.append(obj);
                        sb.append(" of type ");
                        sb.append(obj.getClass().getName());
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                if (!(args instanceof Collection) || !args.isEmpty()) {
                    for (Object obj2 : args) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) obj2).booleanValue()) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }, new InterfaceC586702Ak() { // from class: X.02Ao
            @Override // X.InterfaceC586702Ak
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC586702Ak
            public final int LIZIZ() {
                return 2;
            }

            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "||";
            }

            @Override // X.InterfaceC586702Ak
            public final boolean LIZLLL(List<? extends Object> args) {
                Intrinsics.checkNotNullParameter(args, "args");
                for (Object obj : args) {
                    if (!(obj instanceof Boolean)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Logical OR operator expects Boolean arguments, but got ");
                        sb.append(obj);
                        sb.append(" of type ");
                        sb.append(obj.getClass().getName());
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                if (!(args instanceof Collection) || !args.isEmpty()) {
                    for (Object obj2 : args) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) obj2).booleanValue()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }, new InterfaceC586702Ak() { // from class: X.02Aq
            @Override // X.InterfaceC586702Ak
            public final int LIZ() {
                return 3;
            }

            @Override // X.InterfaceC586702Ak
            public final int LIZIZ() {
                return 1;
            }

            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "!";
            }

            @Override // X.InterfaceC586702Ak
            public final boolean LIZLLL(List<? extends Object> args) {
                Intrinsics.checkNotNullParameter(args, "args");
                if (args.get(0) instanceof Boolean) {
                    Intrinsics.checkNotNull(args.get(0), "null cannot be cast to non-null type kotlin.Boolean");
                    return !((Boolean) r1).booleanValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Logical NOT operator expects a Boolean argument, but got ");
                sb.append(args.get(0));
                sb.append(" of type ");
                sb.append(args.get(0).getClass().getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }, new C1GW6() { // from class: X.1GZQ
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return ">";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                if (((Number) left).doubleValue() > ((Number) right).doubleValue()) {
                    return true;
                }
                return false;
            }
        }, new C1GW6() { // from class: X.1GZS
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "<";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                if (((Number) left).doubleValue() < ((Number) right).doubleValue()) {
                    return true;
                }
                return false;
            }
        }, new C1GW6() { // from class: X.1GZR
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return ">=";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                if (((Number) left).doubleValue() >= ((Number) right).doubleValue()) {
                    return true;
                }
                return false;
            }
        }, new C1GW6() { // from class: X.1GZT
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "<=";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                if (((Number) left).doubleValue() <= ((Number) right).doubleValue()) {
                    return true;
                }
                return false;
            }
        }, new C1GW6() { // from class: X.1GZO
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "==";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                return Intrinsics.areEqual(left, right);
            }
        }, new C1GW6() { // from class: X.1GZP
            @Override // X.InterfaceC586702Ak
            public final String LIZJ() {
                return "!=";
            }

            @Override // X.C1GW6
            public final boolean LJ(Object left, Object right) {
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(right, "right");
                return !Intrinsics.areEqual(left, right);
            }
        }});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((InterfaceC586702Ak) obj).LIZJ(), obj);
        }
        LIZ = linkedHashMap;
    }
}
