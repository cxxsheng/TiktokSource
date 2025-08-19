package X;

import com.bytedance.als.feature.FeatureApiComponent;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341714bs {
    public final Class<? extends InterfaceC383470Ety> LIZ;

    public final C14P0 LIZ() {
        if (Intrinsics.areEqual(this.LIZ, InterfaceC383470Ety.class)) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LIZIZ(this.LIZ, linkedHashSet);
        Class<? extends InterfaceC383470Ety> cls = this.LIZ;
        List list = CollectionsKt___CollectionsKt.toList(linkedHashSet);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
        mutableList.add(0, this.LIZ);
        return new C14P0(cls, list, CollectionsKt___CollectionsKt.toList(mutableList));
    }

    public C20341714bs(Class<? extends InterfaceC383470Ety> apiComponentClass) {
        Intrinsics.checkNotNullParameter(apiComponentClass, "apiComponentClass");
        this.LIZ = apiComponentClass;
    }

    public static void LIZIZ(Class cls, LinkedHashSet linkedHashSet) {
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "apiComponentClass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (!Intrinsics.areEqual(cls2, InterfaceC383470Ety.class) && !Intrinsics.areEqual(cls2, FeatureApiComponent.class) && InterfaceC383470Ety.class.isAssignableFrom(cls2)) {
                Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.als.ApiComponent>");
                linkedHashSet.add(cls2);
                LIZIZ(cls2, linkedHashSet);
            }
        }
    }
}
