package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Stack;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20106413f1 {
    public static C0UYO LIZJ;
    public static final C20106413f1 LIZ = new C20106413f1();
    public static final Map<C0UYO, InterfaceC20107513fC> LIZIZ = new WeakHashMap();
    public static final Stack<C0UYO> LIZLLL = new Stack<>();
    public static final C20106513f2 LJ = C20106513f2.a;
    public static final C20106813f5 LJFF = C20106813f5.a;
    public static final C20106613f3 LJI = C20106613f3.a;
    public static final C20106913f6 LJII = C20106913f6.a;

    public static InterfaceC20107513fC LIZ() {
        return (InterfaceC20107513fC) ((WeakHashMap) LIZIZ).get(LIZJ);
    }

    @JvmStatic
    public static final C0UYO LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("other_profile_feed_follow_guide");
        sb.append('-');
        sb.append(System.currentTimeMillis());
        return new C0UYO(StringBuilderCache.release(sb));
    }
}
