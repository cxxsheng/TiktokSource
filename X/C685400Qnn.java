package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685400Qnn implements InterfaceC685390Qnm, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final AppCompatActivity c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C685400Qnn.class, "smartScanApi", "getSmartScanApi()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C685400Qnn(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC692550QzK.class);
        Object objLJII = diContainer.LJII(null, AppCompatActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.c = (AppCompatActivity) objLJII;
    }
}
