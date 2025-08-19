package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683230QkI extends LogicComponent<InterfaceC683210QkG> implements InterfaceC680210QfQ, InterfaceC683210QkG {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C683230QkI.class, "permissionApi", "getPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!s0().LIZIZ) {
            ((InterfaceC682730QjU) this.b.getValue(this, c[0])).Kq(true);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (s0().LIZIZ) {
            ((InterfaceC682730QjU) this.b.getValue(this, c[0])).Kq(false);
        }
    }

    public final C683240QkJ s0() {
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        boolean zLJ = CreativePermissionManager.LJ(55, C2274291DtI.LJ(this));
        renamedArrayMap.put("android.permission.CAMERA", Boolean.valueOf(zLJ));
        boolean z = true;
        if (!zLJ) {
            z = false;
        }
        return new C683240QkJ(renamedArrayMap, z);
    }

    public C683230QkI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC682730QjU.class);
    }
}
