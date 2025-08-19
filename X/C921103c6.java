package X;

import com.bytedance.kmp.router.IRouterService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.03c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C921103c6 implements IRouterService {
    public static final C921103c6 LIZIZ = new C921103c6();
    public final /* synthetic */ IRouterService LIZ;

    @Override // com.bytedance.kmp.router.IRouterService
    public final void back() {
        this.LIZ.back();
    }

    public C921103c6() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IRouterService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IRouterService) interfaceC744602ojLIZ;
    }
}
