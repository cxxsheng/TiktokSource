package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0EXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370370EXg implements InterfaceC370350EXe {
    public static final C370370EXg LIZIZ = new C370370EXg();

    public final C0EWV LIZ(final C0EWV parent, String str, List<? extends C0EWV> list) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (Intrinsics.areEqual(str, "toFixed")) {
            C370400EXj.LIZIZ(str, list);
            final C0EWV c0ewv = (C0EWV) CollectionsKt___CollectionsKt.singleOrNull((List) list);
            Lazy lazy = C594102Dg.LIZ;
            return new C0EWV() { // from class: X.0EXk
                @Override // X.C0EWV
                public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                    Number number;
                    Object objLIZIZ;
                    int iIntValue;
                    Object objLIZ;
                    C0EWV c0ewv2 = parent;
                    C0EWV c0ewv3 = c0ewv;
                    Intrinsics.checkNotNullParameter(property, "property");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Object objLIZIZ2 = C382440EsJ.LIZIZ(c0ewv2.LIZ(property, context, state));
                    if ((objLIZIZ2 instanceof Number) && (number = (Number) objLIZIZ2) != null) {
                        double dDoubleValue = number.doubleValue();
                        if (c0ewv3 != null && (objLIZ = c0ewv3.LIZ(property, context, state)) != null) {
                            objLIZIZ = C382440EsJ.LIZIZ(objLIZ);
                        } else {
                            objLIZIZ = null;
                        }
                        Number number2 = (Number) objLIZIZ;
                        if (number2 != null && (iIntValue = number2.intValue()) != 0) {
                            String strValueOf = String.valueOf(C594102Dg.LIZ(dDoubleValue, iIntValue));
                            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(strValueOf, ".", (String) null, 2, (Object) null);
                            String strTake = StringsKt___StringsKt.take(StringsKt__StringsKt.substringAfter(strValueOf, ".", ""), iIntValue);
                            if (!StringsKt__StringsKt.isBlank(strTake)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strSubstringBefore$default);
                                sb.append('.');
                                sb.append(StringsKt__StringsKt.padEnd(strTake, iIntValue, '0'));
                                return StringBuilderCache.release(sb);
                            }
                            return strSubstringBefore$default;
                        }
                        return String.valueOf(MathKt__MathJVMKt.roundToLong(dDoubleValue));
                    }
                    C0EXO.LIZJ("toFixed", null);
                    throw null;
                }
            };
        }
        if (Intrinsics.areEqual(str, "toPrecision")) {
            C370400EXj.LIZIZ(str, list);
            final C0EWV c0ewv2 = (C0EWV) CollectionsKt___CollectionsKt.singleOrNull((List) list);
            Lazy lazy2 = C594102Dg.LIZ;
            return new C0EWV() { // from class: X.0EXh
                @Override // X.C0EWV
                public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                    Number number;
                    Object objLIZ;
                    C0EWV c0ewv3 = parent;
                    C0EWV c0ewv4 = c0ewv2;
                    Intrinsics.checkNotNullParameter(property, "property");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Object objLIZIZ = C382440EsJ.LIZIZ(c0ewv3.LIZ(property, context, state));
                    Object objLIZIZ2 = null;
                    if ((objLIZIZ instanceof Number) && (number = (Number) objLIZIZ) != null) {
                        double dDoubleValue = number.doubleValue();
                        if (c0ewv4 != null && (objLIZ = c0ewv4.LIZ(property, context, state)) != null) {
                            objLIZIZ2 = C382440EsJ.LIZIZ(objLIZ);
                        }
                        Number number2 = (Number) objLIZIZ2;
                        if (number2 != null) {
                            Integer numValueOf = Integer.valueOf(number2.intValue());
                            if (numValueOf.intValue() > 0) {
                                return Double.valueOf(C594102Dg.LIZ(dDoubleValue, numValueOf.intValue() - 1));
                            }
                        }
                        return Double.valueOf(dDoubleValue);
                    }
                    C0EXO.LIZJ("toFixed", null);
                    throw null;
                }
            };
        }
        return null;
    }
}
