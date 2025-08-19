package X;

import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC369920EVn implements C0EWA<C0EVQ> {
    @Override // X.C0EWA
    public final C0EWV LIZIZ(String str, List<? extends C0EWV> list) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1221029593:
                if (!str.equals("height")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVi
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EVQ withContext = (C0EVQ) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return Float.valueOf(withContext.getHeight());
                    }
                });
            case -523940947:
                if (!str.equals("displayStartTime")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVj
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EVQ withContext = (C0EVQ) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return Float.valueOf(withContext.getStartTime());
                    }
                });
            case -279208415:
                if (!str.equals("frameDuration")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVu
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object withContext, Object obj, Object obj2, Object obj3) {
                        C0EV2 s = (C0EV2) obj3;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        return Float.valueOf(s.LIZ.LIZ.LIZ / 1000);
                    }
                });
            case 102749521:
                if (!str.equals("layer")) {
                    return null;
                }
                C370400EXj.LIZ(1, str, list);
                return new C0EVP(this, C0EXC.LIZ(0, list));
            case 113126854:
                if (!str.equals("width")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVh
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EVQ withContext = (C0EVQ) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return Float.valueOf(withContext.getWidth());
                    }
                });
            case 1016606824:
                if (!str.equals("numLayers")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVm
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EVQ withContext = (C0EVQ) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return Integer.valueOf(withContext.LIZIZ());
                    }
                });
            default:
                return null;
        }
    }
}
