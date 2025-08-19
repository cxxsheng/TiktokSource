package X;

import com.bytedance.android.scope.DependencyResolutionError;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21121317eK implements C17W9 {
    public final InterfaceC21200117r2<Class<?>, ServiceDescriptor> LIZ;
    public final Map<ServiceDescriptor, C07VH> LIZIZ;
    public InterfaceC21121417eL LIZJ;

    public C21121317eK(C21234217wX typeMapping) {
        Intrinsics.checkNotNullParameter(typeMapping, "typeMapping");
        this.LIZ = typeMapping;
        this.LIZIZ = new HashMap();
    }

    @Override // X.C17W9
    public final <T> T LIZJ(Class<T> objType) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        ServiceDescriptor serviceDescriptor = this.LIZ.get(objType);
        if (serviceDescriptor != null) {
            return (T) LIZ(serviceDescriptor);
        }
        return null;
    }

    public final C07VH LIZ(ServiceDescriptor serviceDescriptor) {
        C07VH c07vh = (C07VH) ((HashMap) this.LIZIZ).get(serviceDescriptor);
        if (c07vh != null) {
            if (c07vh != new C07VH() { // from class: X.17eM
                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            }) {
                return c07vh;
            }
            C21121217eJ c21121217eJ = DependencyResolutionError.Companion;
            Class<? extends C07VH> objType = serviceDescriptor.getServiceCls();
            c21121217eJ.getClass();
            Intrinsics.checkNotNullParameter(objType, "objType");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\'');
            sb.append(objType);
            sb.append("' has circular dependencies");
            DependencyResolutionError dependencyResolutionError = new DependencyResolutionError(StringBuilderCache.release(sb), null);
            dependencyResolutionError.getDependencyTrace$runtime().add(serviceDescriptor);
            throw dependencyResolutionError;
        }
        InterfaceC21121417eL interfaceC21121417eL = this.LIZJ;
        if (interfaceC21121417eL != null) {
            ((HashMap) this.LIZIZ).put(serviceDescriptor, new C07VH() { // from class: X.17eM
                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            });
            try {
                C07VH c07vhLIZLLL = interfaceC21121417eL.LIZLLL(serviceDescriptor);
                ((HashMap) this.LIZIZ).put(serviceDescriptor, c07vhLIZLLL);
                interfaceC21121417eL.LIZ(c07vhLIZLLL, serviceDescriptor);
                return c07vhLIZLLL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sco.ServiceContainer$ServiceLaunchContext", "getOrCreateService", "java/lang/Throwable", ProfileManager.VERSION);
                ((HashMap) this.LIZIZ).remove(serviceDescriptor);
                throw th;
            }
        }
        throw new IllegalStateException("serviceInstantiator is null");
    }

    @Override // X.C17W9
    public final <T> void LIZIZ(Class<T> objType, Collection<? super T> output) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        Intrinsics.checkNotNullParameter(output, "output");
        Collection<ServiceDescriptor> collectionLIZ = this.LIZ.LIZ(objType);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionLIZ, 10));
        Iterator<T> it = collectionLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((ServiceDescriptor) it.next()));
        }
        ((ArrayList) output).addAll(arrayList);
    }
}
