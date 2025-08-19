package X;

import com.bytedance.kmp.ab.IKmpABService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Ew5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384780Ew5 implements IKmpABService {
    public static final C384780Ew5 LIZIZ = new C384780Ew5();
    public final /* synthetic */ IKmpABService LIZ;

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final String LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LIZJ(key, str);
    }

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final Boolean LJIILL(Boolean bool, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LJIILL(bool, key);
    }

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.contains(key);
    }

    public C384780Ew5() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpABService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IKmpABService) interfaceC744602ojLIZ;
    }
}
