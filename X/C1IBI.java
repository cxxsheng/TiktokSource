package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBI, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBI implements C1IBF {
    public final /* synthetic */ C1IBJ LIZ;

    public C1IBI(C1IBJ c1ibj) {
        this.LIZ = c1ibj;
    }

    @Override // X.C1IBF
    public final C14OU LIZ(Class<? extends InterfaceC383470Ety> clazz) {
        C14P0 c14p0;
        C1IBF c1ibf;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Class<?> cls = this.LIZ.LIZJ.get(clazz);
        if (cls == null) {
            ObjectContainer objectContainer = this.LIZ.LIZ;
            if (objectContainer == null || (c1ibf = (C1IBF) objectContainer.LJIILIIL(null, C1IBF.class)) == null) {
                return null;
            }
            return c1ibf.LIZ(clazz);
        }
        C1IBO c1ibo = this.LIZ.LIZIZ.get(cls);
        if (c1ibo == null || (c14p0 = c1ibo.LIZLLL) == null) {
            return null;
        }
        return new C14OU(cls, c14p0.LIZJ);
    }

    @Override // X.C1IBF
    public final LogicComponent<?> LIZIZ(Class<? extends InterfaceC383470Ety> clazz) {
        C1IBF c1ibf;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LogicComponent<?> logicComponent = this.LIZ.LIZLLL.get(clazz);
        if (logicComponent == null) {
            ObjectContainer objectContainer = this.LIZ.LIZ;
            if (objectContainer == null || (c1ibf = (C1IBF) objectContainer.LJIILIIL(null, C1IBF.class)) == null) {
                return null;
            }
            return c1ibf.LIZIZ(clazz);
        }
        return logicComponent;
    }
}
