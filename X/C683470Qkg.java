package X;

import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683470Qkg implements InterfaceC685010QnA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC685010QnA
    public final C692300Qyv<Boolean> Tb() {
        C0R1F c0r1f = (C0R1F) ObjectContainerExtensionsKt.LIZ(this.a, C0R1F.class);
        if (c0r1f != null) {
            return c0r1f.Tb();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C683470Qkg.class, "quickShootControlProgressApi", "getQuickShootControlProgressApi()Lcom/ss/android/ugc/gamora/recorder/progress/ControlProgressApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C683470Qkg.class, "allInOneShootControlProgressApi", "getAllInOneShootControlProgressApi()Lcom/ss/android/ugc/gamora/recorder/progress/ControlProgressApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC685010QnA
    public final void ui() {
        if (RecordCameraFlowRefactor.LIZ()) {
            C0R1F c0r1f = (C0R1F) this.c.getValue(this, d[1]);
            if (c0r1f != null) {
                c0r1f.ui();
                return;
            }
            return;
        }
        C0R1F c0r1f2 = (C0R1F) this.b.getValue(this, d[0]);
        if (c0r1f2 == null) {
            return;
        }
        c0r1f2.ui();
    }

    public C683470Qkg(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0R1F.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0R1F.class);
    }

    @Override // X.InterfaceC685010QnA
    public final void Da(boolean z) {
        if (RecordCameraFlowRefactor.LIZ()) {
            C0R1F c0r1f = (C0R1F) this.c.getValue(this, d[1]);
            if (c0r1f != null) {
                c0r1f.Da(z);
                return;
            }
            return;
        }
        C0R1F c0r1f2 = (C0R1F) this.b.getValue(this, d[0]);
        if (c0r1f2 == null) {
            return;
        }
        c0r1f2.Da(z);
    }
}
