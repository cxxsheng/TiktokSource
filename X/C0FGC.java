package X;

import com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0FGC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGC implements IPopCardHostService {
    public static final C0FGC LIZIZ = new C0FGC();
    public final /* synthetic */ IPopCardHostService LIZ;

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJI(String str, String str2, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.LJJI(str, str2, extras);
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJIIZ(String str, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.LJJIIZ(str, extras);
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJJJLL(String str, String str2, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.LJJJJLL(str, str2, extras);
    }

    @Override // com.bytedance.kmp.shopping.live.pop_card.host.IPopCardHostService
    public final void LJJJLIIL(String str, String str2, Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.LJJJLIIL(str, str2, extras);
    }

    public C0FGC() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IPopCardHostService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IPopCardHostService) interfaceC744602ojLIZ;
    }
}
