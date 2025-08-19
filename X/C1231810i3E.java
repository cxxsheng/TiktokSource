package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231810i3E {
    public final InterfaceC1231820i3F LIZ;

    public C1231810i3E() {
        this(new InterfaceC1231820i3F() { // from class: X.0i3D
            @Override // X.InterfaceC1231820i3F
            public final InterfaceC1231790i3C LIZ(Class modelClass, String str) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                try {
                    Object objNewInstance = modelClass.newInstance();
                    Intrinsics.checkNotNull(objNewInstance);
                    return (InterfaceC1231790i3C) objNewInstance;
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.com.ab.c2a", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    throw new RuntimeException("Cannot create an instance of " + modelClass, e);
                } catch (InstantiationException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.com.ab.c2a", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
                    throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
                }
            }
        });
    }

    public C1231810i3E(InterfaceC1231820i3F factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = factory;
    }

    public final InterfaceC1231790i3C LIZ(Class modelClass, String str) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return this.LIZ.LIZ(modelClass, str);
    }
}
