package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final /* synthetic */ class C370080EWd implements C0EWV {
    public final /* synthetic */ C0EWV LIZ;
    public final /* synthetic */ C0EWV LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    public /* synthetic */ C370080EWd(C0EWV c0ewv, C0EWV c0ewv2, boolean z) {
        this.LIZ = c0ewv;
        this.LIZIZ = c0ewv2;
        this.LIZJ = z;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        float fNextFloat;
        C0EWV c0ewv = this.LIZ;
        C0EWV c0ewv2 = this.LIZIZ;
        boolean z = this.LIZJ;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWU c0ewuLIZ = context.LIZ();
        if (c0ewv == null && c0ewv2 == null) {
            if (z) {
                fNextFloat = c0ewuLIZ.LIZ();
            } else {
                fNextFloat = c0ewuLIZ.LIZ.nextFloat();
            }
            return Float.valueOf(fNextFloat);
        }
        if (c0ewv2 == null) {
            if (c0ewv != null) {
                if (z) {
                    Object maxValOrArray = c0ewv.LIZ(property, context, state);
                    c0ewuLIZ.getClass();
                    Intrinsics.checkNotNullParameter(maxValOrArray, "maxValOrArray");
                    if (maxValOrArray instanceof Number) {
                        return Float.valueOf(c0ewuLIZ.LIZ() * ((Number) maxValOrArray).floatValue());
                    }
                    if (maxValOrArray instanceof List) {
                        List list = (List) maxValOrArray;
                        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder(list.size());
                        while (listCreateListBuilder.size() < list.size()) {
                            float fSqrt = (float) Math.sqrt((-2) * ((float) Math.log(c0ewuLIZ.LIZ.nextFloat())));
                            double dNextFloat = c0ewuLIZ.LIZ.nextFloat() * 6.283185307179586d;
                            float f = 1;
                            listCreateListBuilder.add(Float.valueOf(((((float) Math.cos(dNextFloat)) * fSqrt) + f) * ((Number) list.get(listCreateListBuilder.size())).floatValue()));
                            listCreateListBuilder.add(Float.valueOf((fSqrt * ((float) Math.sin(dNextFloat))) + (f * ((Number) list.get(listCreateListBuilder.size())).floatValue())));
                        }
                        if (listCreateListBuilder.size() > list.size()) {
                            CollectionsKt__MutableCollectionsKt.removeLast(listCreateListBuilder);
                        }
                        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can't use ");
                    sb.append(maxValOrArray);
                    sb.append(" as a random() parameter");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                Object maxValOrArray2 = c0ewv.LIZ(property, context, state);
                c0ewuLIZ.getClass();
                Intrinsics.checkNotNullParameter(maxValOrArray2, "maxValOrArray");
                if (maxValOrArray2 instanceof Number) {
                    return Float.valueOf(c0ewuLIZ.LIZ.nextFloat() * ((Number) maxValOrArray2).floatValue());
                }
                if (maxValOrArray2 instanceof List) {
                    List list2 = (List) maxValOrArray2;
                    ArrayList arrayList = new ArrayList(list2.size());
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        Object obj = list2.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                        arrayList.add(Float.valueOf(((Number) obj).floatValue() * c0ewuLIZ.LIZ.nextFloat()));
                    }
                    return arrayList;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can't use ");
                sb2.append(maxValOrArray2);
                sb2.append(" as a random() parameter");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalStateException(strRelease2);
            }
        } else if (c0ewv != null) {
            if (z) {
                Object maxValOrArray1 = c0ewv.LIZ(property, context, state);
                Object maxValOrArray22 = c0ewv2.LIZ(property, context, state);
                c0ewuLIZ.getClass();
                Intrinsics.checkNotNullParameter(maxValOrArray1, "maxValOrArray1");
                Intrinsics.checkNotNullParameter(maxValOrArray22, "maxValOrArray2");
                if ((maxValOrArray1 instanceof Number) && (maxValOrArray22 instanceof Number)) {
                    return Float.valueOf((c0ewuLIZ.LIZ() * ((Number) maxValOrArray22).floatValue()) + ((Number) maxValOrArray1).floatValue());
                }
                if ((maxValOrArray1 instanceof List) && (maxValOrArray22 instanceof List)) {
                    List list3 = (List) maxValOrArray1;
                    List list4 = (List) maxValOrArray22;
                    int iMin = Math.min(list3.size(), list4.size());
                    List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder(iMin);
                    while (listCreateListBuilder2.size() < iMin) {
                        float fSqrt2 = (float) Math.sqrt((-2) * ((float) Math.log(c0ewuLIZ.LIZ.nextFloat())));
                        double dNextFloat2 = c0ewuLIZ.LIZ.nextFloat() * 6.283185307179586d;
                        float f2 = 1;
                        listCreateListBuilder2.add(Float.valueOf((((((float) Math.cos(dNextFloat2)) * fSqrt2) + f2) * ((Number) list3.get(listCreateListBuilder2.size())).floatValue()) + ((Number) list4.get(listCreateListBuilder2.size())).floatValue()));
                        listCreateListBuilder2.add(Float.valueOf((((fSqrt2 * ((float) Math.sin(dNextFloat2))) + f2) * ((Number) list3.get(listCreateListBuilder2.size())).floatValue()) + ((Number) list4.get(listCreateListBuilder2.size())).floatValue()));
                    }
                    if (listCreateListBuilder2.size() > iMin) {
                        CollectionsKt__MutableCollectionsKt.removeLast(listCreateListBuilder2);
                    }
                    return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Can't use ");
                sb3.append(maxValOrArray1);
                sb3.append(" and ");
                sb3.append(maxValOrArray22);
                sb3.append(" as a random() parameter");
                String strRelease3 = StringBuilderCache.release(sb3);
                strRelease3.toString();
                throw new IllegalStateException(strRelease3);
            }
            Object maxValOrArray12 = c0ewv.LIZ(property, context, state);
            Object maxValOrArray23 = c0ewv2.LIZ(property, context, state);
            c0ewuLIZ.getClass();
            Intrinsics.checkNotNullParameter(maxValOrArray12, "maxValOrArray1");
            Intrinsics.checkNotNullParameter(maxValOrArray23, "maxValOrArray2");
            if ((maxValOrArray12 instanceof Number) && (maxValOrArray23 instanceof Number)) {
                return Float.valueOf((c0ewuLIZ.LIZ.nextFloat() * ((Number) maxValOrArray23).floatValue()) + ((Number) maxValOrArray12).floatValue());
            }
            if ((maxValOrArray12 instanceof List) && (maxValOrArray23 instanceof List)) {
                List list5 = (List) maxValOrArray12;
                List list6 = (List) maxValOrArray23;
                int iMin2 = Math.min(list5.size(), list6.size());
                ArrayList arrayList2 = new ArrayList(iMin2);
                for (int i2 = 0; i2 < iMin2; i2++) {
                    float fNextFloat2 = c0ewuLIZ.LIZ.nextFloat();
                    Object obj2 = list5.get(i2);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
                    float fFloatValue = fNextFloat2 * ((Number) obj2).floatValue();
                    Object obj3 = list6.get(i2);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Number");
                    arrayList2.add(Float.valueOf(fFloatValue + ((Number) obj3).floatValue()));
                }
                return arrayList2;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Can't use ");
            sb4.append(maxValOrArray12);
            sb4.append(" and ");
            sb4.append(maxValOrArray23);
            sb4.append(" as a random() parameter");
            String strRelease4 = StringBuilderCache.release(sb4);
            strRelease4.toString();
            throw new IllegalStateException(strRelease4);
        }
        "Invalid parameters for random()".toString();
        throw new IllegalStateException("Invalid parameters for random()");
    }
}
