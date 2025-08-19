package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681270Qh8 extends LogicComponent<InterfaceC681290QhA> implements InterfaceC681290QhA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C681270Qh8 c;
    public final C692960Qzz d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.voj, this.d, "ECommerceIMRecordDockBarComponent");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681270Qh8.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public C681270Qh8(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.c = this;
        this.d = new C692960Qzz(diContainer, ((InterfaceC684500QmL) c680150QfKLIZ.getValue(this, e[0])).rw());
    }
}
