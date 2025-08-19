package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.CommonDependProviderImpl;
import com.ss.android.ugc.aweme.commercialize.depend.IDependProvider;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.12Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19779812Kj {
    public static final C19779812Kj LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19779912Kk LIZJ;
    public static final C19780012Kl LIZLLL;

    public final InterfaceC1572150quA LIZ() {
        return LIZJ.getValue(this, LIZIZ[0]);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.12Kk] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.12Kl] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C19779812Kj.class, "commonDepend", "getCommonDepend()Lcom/ss/android/ugc/aweme/commercialize/depend/ICommercializeCommonDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C19779812Kj.class, "webDepend", "getWebDepend()Lcom/ss/android/ugc/aweme/commercialize/depend/IWebDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C19779812Kj();
        LIZJ = new AbstractC19779712Ki<InterfaceC1572150quA>() { // from class: X.12Kk
            @Override // X.AbstractC19779712Ki
            public final InterfaceC1572150quA LIZ() {
                IDependProvider commonDependProviderImpl;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDependProvider.class, false);
                if (serviceFromMap != null) {
                    commonDependProviderImpl = (IDependProvider) serviceFromMap;
                } else {
                    commonDependProviderImpl = new CommonDependProviderImpl();
                }
                return commonDependProviderImpl.LIZ();
            }
        };
        LIZLLL = new AbstractC19779712Ki<InterfaceC1556880qVX>() { // from class: X.12Kl
            @Override // X.AbstractC19779712Ki
            public final InterfaceC1556880qVX LIZ() {
                IDependProvider commonDependProviderImpl;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDependProvider.class, false);
                if (serviceFromMap != null) {
                    commonDependProviderImpl = (IDependProvider) serviceFromMap;
                } else {
                    commonDependProviderImpl = new CommonDependProviderImpl();
                }
                return commonDependProviderImpl.LIZIZ();
            }
        };
    }
}
