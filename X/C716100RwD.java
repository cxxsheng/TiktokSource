package X;

import com.bytedance.objectcontainer.ObjectContainer;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716100RwD implements InterfaceC680210QfQ, InterfaceC736130SnQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716100RwD.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC736130SnQ
    public final boolean isVisible() {
        C2200071Aws c2200071Aws;
        VEVideoEditor vEVideoEditorSA = ((InterfaceC716520Rwt) this.b.getValue(this, c[0])).sA();
        if (vEVideoEditorSA != null && (c2200071Aws = vEVideoEditorSA.LJI) != null) {
            return c2200071Aws.j;
        }
        return true;
    }

    public C716100RwD(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
    }

    @Override // X.InterfaceC736130SnQ
    public final void LIZ(boolean z) {
        C2200071Aws c2200071Aws;
        VEVideoEditor vEVideoEditorSA = ((InterfaceC716520Rwt) this.b.getValue(this, c[0])).sA();
        if (vEVideoEditorSA != null && (c2200071Aws = vEVideoEditorSA.LJI) != null) {
            c2200071Aws.e = z;
        }
    }
}
