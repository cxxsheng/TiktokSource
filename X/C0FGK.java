package X;

import com.bytedance.kmp.shopping.live.common.IECLiveCommonService;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0FGK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGK implements IECLiveCommonService {
    public static final C0FGK LIZIZ = new C0FGK();
    public final /* synthetic */ IECLiveCommonService LIZ;

    @Override // com.bytedance.kmp.shopping.live.common.IECLiveCommonService
    public final Object LJJIJL(String str, String str2, Map<String, String> map, Continuation<? super String> continuation) {
        return this.LIZ.LJJIJL(str, str2, map, continuation);
    }

    @Override // com.bytedance.kmp.shopping.live.common.IECLiveCommonService
    public final String getHost() {
        return this.LIZ.getHost();
    }

    public C0FGK() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IECLiveCommonService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IECLiveCommonService) interfaceC744602ojLIZ;
    }
}
