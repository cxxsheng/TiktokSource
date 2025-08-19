package X;

import com.bytedance.live.richcontent.resource.cache.ResourceCache$CacheType;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$ReferenceType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597030rYI<K, V> {
    public final C0UP3 LIZ;
    public final C1597050rYK LIZIZ;
    public final Function1<V, Integer> LIZJ;
    public final C1597110rYQ LIZLLL;

    public final C1597050rYK LIZ() {
        this.LIZIZ.LIZ = LIZ();
        this.LIZIZ.LIZIZ = LJIIIIZZ();
        this.LIZIZ.LIZJ = LJI();
        this.LIZIZ.LIZLLL = LIZLLL();
        this.LIZIZ.LJ = LJ();
        this.LIZIZ.LJFF = LIZIZ();
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1597030rYI(String name, ResourceCache$CacheType cacheType, ResourceCache$ReferenceType referenceType, int i, Function1<? super V, Integer> getEntitySize) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(referenceType, "referenceType");
        Intrinsics.checkNotNullParameter(getEntitySize, "getEntitySize");
        C0UP3 c0up3 = new C0UP3(name, cacheType, referenceType, i);
        this.LIZ = c0up3;
        this.LIZIZ = new C1597050rYK();
        this.LIZJ = getEntitySize;
        final int i2 = c0up3.LIZLLL;
        this.LIZLLL = new C698502hI<K, C1597080rYN<V>>(i2) { // from class: X.0rYQ
            @Override // X.C698502hI
            public final int LJIIIZ(Object obj) {
                C1597080rYN value = (C1597080rYN) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                return value.LIZIZ;
            }
        };
    }
}
