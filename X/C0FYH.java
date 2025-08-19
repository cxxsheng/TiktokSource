package X;

import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0FYH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYH {
    public static final C0FYH LIZ = new C0FYH();
    public static final Map<String, Pair<KClass<KRoutePage>, C0FYQ>> LIZIZ = new LinkedHashMap();
    public static final Map<String, Pair<KClass<Object>, C0FYQ>> LIZJ = new LinkedHashMap();

    public static void LIZ(String uri, final C0FYQ factory, KClass klass) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(klass, "klass");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KRouterRegistry register: ");
        sb.append(uri);
        System.out.println((Object) StringBuilderCache.release(sb));
        C373820EeP c373820EeP = C373820EeP.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register: ");
        sb2.append(uri);
        sb2.append(", ");
        sb2.append(true);
        C373820EeP.LIZ(c373820EeP, StringBuilderCache.release(sb2));
        LIZIZ.put(uri, TuplesKt.to(klass, new C0FYQ(factory) { // from class: X.0FYJ
            public final C0FYQ LIZ;

            @Override // X.C0FYQ
            public final C0FA2 newInstance() {
                return this.LIZ.newInstance();
            }

            {
                Intrinsics.checkNotNullParameter(factory, "factory");
                this.LIZ = factory;
            }
        }));
    }
}
