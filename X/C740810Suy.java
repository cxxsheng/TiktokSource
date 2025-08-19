package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelSupportTemplateEdit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Suy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740810Suy implements InterfaceC737610Spo, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C740820Suz b;
    public final C740840Sv1 c;
    public final C680150QfK d;
    public final C740830Sv0 e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737610Spo
    public final void LJIILL() {
        C740820Suz c740820Suz = this.b;
        KProperty<Object>[] kPropertyArr = f;
        C0UC9 c0uc9 = (C0UC9) c740820Suz.getValue(this, kPropertyArr[0]);
        if (c0uc9 != null) {
            c0uc9.LJIILL();
        }
        InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) this.c.getValue(this, kPropertyArr[2]);
        if (interfaceC740850Sv2 != null) {
            interfaceC740850Sv2.LJIILL();
        }
    }

    @Override // X.InterfaceC737610Spo
    public final void LJJIFFI() {
        C740820Suz c740820Suz = this.b;
        KProperty<Object>[] kPropertyArr = f;
        C0UC9 c0uc9 = (C0UC9) c740820Suz.getValue(this, kPropertyArr[0]);
        if (c0uc9 != null) {
            c0uc9.LJJIFFI();
        }
        InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) this.c.getValue(this, kPropertyArr[2]);
        if (interfaceC740850Sv2 != null) {
            interfaceC740850Sv2.LJJIFFI();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C740810Suy.class, "infiniGenericTemplateApi", "getInfiniGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C740810Suy.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C740810Suy.class, "oneClickFilmPanelApi", "getOneClickFilmPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/bigpanel/oneclickfilm/OneClickFilmPanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C740810Suy.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C740810Suy.class, "infiniGenericEffectApi", "getInfiniGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC737610Spo
    public final boolean LIZ() {
        boolean z;
        boolean z2;
        boolean zU;
        C740830Sv0 c740830Sv0 = this.e;
        KProperty<?>[] kPropertyArr = f;
        C0U8O c0u8o = (C0U8O) c740830Sv0.getValue(this, kPropertyArr[4]);
        if (c0u8o != null && c0u8o.LJIIIIZZ() && GenericEffectPanelSupportTemplateEdit.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) this.c.getValue(this, kPropertyArr[2]);
        if (interfaceC740850Sv2 != null && interfaceC740850Sv2.LJIIIIZZ() && C1831270xe6.LIZ((CreationData) this.d.getValue(this, kPropertyArr[3]))) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0UC9 c0uc9 = (C0UC9) this.b.getValue(this, kPropertyArr[0]);
        if (c0uc9 != null) {
            zU = c0uc9.U();
        } else {
            zU = false;
        }
        if (!z && !z2 && !zU) {
            return false;
        }
        return true;
    }

    public C740810Suy(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C740820Suz(diContainer);
        this.c = new C740840Sv1(diContainer);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new C740830Sv0(diContainer);
    }
}
