package X;

import Y.AComparatorS76S0000000_23;
import Y.AComparatorS795S0100000_10;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.12Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19758012Bz {
    public InterfaceC197466127p LIZ;
    public final C12C0 LIZIZ;
    public final CGRuntimeProviderDispatcher LIZJ;

    public C19758012Bz() {
        CloudGameRuntimeProvider cloudGameRuntimeProvider;
        C12C0 c12c0 = new C12C0(this);
        this.LIZIZ = c12c0;
        this.LIZJ = new CGRuntimeProviderDispatcher(c12c0);
        HashSet<KClass<?>> hashSet = C124U.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<KClass<?>> it = hashSet.iterator();
        while (it.hasNext()) {
            KClass<?> next = it.next();
            KClass<?> kClass = next;
            if (ICloudGameRuntimeProvider.class.isAssignableFrom(JvmClassMappingKt.getJavaClass((KClass) kClass)) && (cloudGameRuntimeProvider = (CloudGameRuntimeProvider) JvmClassMappingKt.getJavaClass((KClass) kClass).getAnnotation(CloudGameRuntimeProvider.class)) != null && !cloudGameRuntimeProvider.isLazyInit()) {
                arrayList.add(next);
            }
        }
        for (KClass kClass2 : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS76S0000000_23(7))) {
            Intrinsics.checkNotNull(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider>");
            c12c0.LIZ(kClass2);
        }
    }

    public final void LIZJ() throws NoSuchMethodException, SecurityException {
        C12C0 c12c0 = this.LIZIZ;
        Method method = ICloudGameRuntimeProvider.class.getMethod("onRemove", new Class[0]);
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        List<ICloudGameRuntimeProvider> list = c12c0.LIZIZ.LIZ;
        ArrayList arrayList = new ArrayList();
        for (ICloudGameRuntimeProvider iCloudGameRuntimeProvider : list) {
            if (ICloudGameRuntimeProvider.class.isAssignableFrom(iCloudGameRuntimeProvider.getClass())) {
                arrayList.add(iCloudGameRuntimeProvider);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS795S0100000_10(method, 6));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Object obj : listSortedWith) {
            if (obj != null) {
                arrayList2.add(obj);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider");
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((ICloudGameRuntimeProvider) it.next()).onRemove();
        }
        C12C1 c12c1 = this.LIZIZ.LIZIZ;
        ((ArrayList) c12c1.LIZ).clear();
        c12c1.LIZIZ.clear();
    }

    public final <T extends ICloudGameRuntimeProvider> T LIZIZ(KClass<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZIZ.LIZIZ(clazz);
    }

    public final <T extends ICloudGameRuntimeProvider> T LIZ(KClass<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C12C0 c12c0 = this.LIZIZ;
        c12c0.getClass();
        T t2 = (T) c12c0.LIZIZ(clazz);
        if (t2 == null) {
            return (T) c12c0.LIZ(clazz);
        }
        return t2;
    }
}
