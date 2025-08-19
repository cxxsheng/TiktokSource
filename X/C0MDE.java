package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0MDE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDE {
    public static final C0MDE LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final FixSizeLinkedList<String> LIZJ;
    public static final int LIZLLL;
    public static final FixSizeLinkedList<String> LJ;
    public static C565830M1a LJFF;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C0MDE.class, "haveUsedC2Internal", "getHaveUsedC2Internal()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C0MDE.class, "haveUsedC2Outer", "getHaveUsedC2Outer()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C0MDE();
        LIZJ = new FixSizeLinkedList<>(10);
        LIZLLL = -1;
        LJ = new FixSizeLinkedList<>(10);
        Class cls = Boolean.TYPE;
        new C704302iE("c2_usage_statistics", "have_used_c2_internal", cls, 0, 24);
        new C704302iE("c2_usage_statistics", "have_used_c2_outer", cls, 0, 24);
        new LinkedHashSet();
        new HashMap();
        new RenamedLruCache(50);
    }
}
