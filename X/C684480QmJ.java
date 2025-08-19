package X;

import com.bytedance.objectcontainer.ObjectContainer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684480QmJ implements InterfaceC684490QmK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C684480QmJ.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC684490QmK
    public final List<InterfaceC687330Qqu> LIZ() {
        C692930Qzw c692930Qzw;
        List<InterfaceC687330Qqu> list;
        InterfaceC686230Qp8 interfaceC686230Qp8 = (InterfaceC686230Qp8) this.b.getValue(this, c[0]);
        if (!(interfaceC686230Qp8 instanceof C692930Qzw) || (c692930Qzw = (C692930Qzw) interfaceC686230Qp8) == null || (list = c692930Qzw.c) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public C684480QmJ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC686230Qp8.class);
    }
}
