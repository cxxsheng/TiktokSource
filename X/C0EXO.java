package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0EXO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXO {
    public static final Object LIZ(Object obj, int i) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Object objLIZIZ = LIZIZ(i, obj);
        if (objLIZIZ != null) {
            return objLIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" out of bounds of ");
        sb.append(obj);
        sb.append(" length");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final void LIZJ(String ref, String str) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unresolved reference '");
            sb.append(ref);
            sb.append("' for ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unresolved reference: ");
        sb2.append(ref);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    public static final Object LIZIZ(int i, Object obj) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Map) {
            objValueOf = ((Map) obj).get(Integer.valueOf(i));
        } else if (obj instanceof List) {
            objValueOf = CollectionsKt___CollectionsKt.getOrNull((List) obj, i);
        } else if (obj instanceof Object[]) {
            objValueOf = ArraysKt___ArraysKt.getOrNull((Object[]) obj, i);
        } else {
            objValueOf = null;
            if (obj instanceof C0EYM) {
                if (i != 0) {
                    if (i == 1) {
                        objValueOf = Float.valueOf(C0EYM.LJ(((C0EYM) obj).LIZ));
                    }
                } else {
                    objValueOf = Float.valueOf(C0EYM.LIZLLL(((C0EYM) obj).LIZ));
                }
            } else if (obj instanceof CharSequence) {
                objValueOf = StringsKt___StringsKt.getOrNull((CharSequence) obj, i);
            } else if (obj instanceof C0FBA) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                objValueOf = Float.valueOf(C0FBA.LIZJ(((C0FBA) obj).LIZ));
                            }
                        } else {
                            objValueOf = Float.valueOf(C0FBA.LIZLLL(((C0FBA) obj).LIZ));
                        }
                    } else {
                        objValueOf = Float.valueOf(C0FBA.LJFF(((C0FBA) obj).LIZ));
                    }
                } else {
                    objValueOf = Float.valueOf(C0FBA.LJI(((C0FBA) obj).LIZ));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't get value by index from ");
                sb.append(obj);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
        Intrinsics.checkNotNull(objValueOf);
        return objValueOf;
    }
}
