package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1F3S, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3S extends LogicComponent<C1F3X> implements C1F3X, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C694510R5y<C1765850vwa> b;
    public final C694510R5y<C0UQT> c;
    public final C694510R5y<Float> d;
    public final C694510R5y<C2301361Evr> e;
    public final Lazy f;
    public final C680150QfK g;
    public final C1F3S h;
    public final C694510R5y<C0UQT> i;
    public final C694510R5y<C1765850vwa> j;
    public final C694510R5y<Float> k;

    @Override // X.C1F3X
    public final C694510R5y<C0UQT> LLZLLIL() {
        return this.i;
    }

    @Override // X.C1F3X
    public final C694510R5y<C1765850vwa> W5() {
        return this.j;
    }

    @Override // X.C1F3X
    public final C694510R5y<Float> f60() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1F3S.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    public C1F3S(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C694510R5y<C1765850vwa> c694510R5y = new C694510R5y<>();
        this.b = c694510R5y;
        C694510R5y<C0UQT> c694510R5y2 = new C694510R5y<>();
        this.c = c694510R5y2;
        C694510R5y<Float> c694510R5y3 = new C694510R5y<>();
        this.d = c694510R5y3;
        this.e = new C694510R5y<>();
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.g = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.h = this;
        this.i = c694510R5y2;
        this.j = c694510R5y;
        this.k = c694510R5y3;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.C1F3X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NX0(boolean r12, X.InterfaceC714950RuM r13, final X.C1F3W r14, X.C2275201Dul r15) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1F3S.NX0(boolean, X.0RuM, X.1F3W, X.1Dul):void");
    }
}
