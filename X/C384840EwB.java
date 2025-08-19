package X;

import com.bytedance.kmp.live.service.ILiveCommonServiceApi;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0EwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384840EwB implements ILiveCommonServiceApi {
    public static final C384840EwB LIZIZ = new C384840EwB();
    public final /* synthetic */ ILiveCommonServiceApi LIZ;

    @Override // com.bytedance.kmp.live.service.ILiveCommonServiceApi
    public final void LJIIL(C922640a0Z commonParams, Map<String, String> bizParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        this.LIZ.LJIIL(commonParams, bizParams);
    }

    @Override // com.bytedance.kmp.live.service.ILiveCommonServiceApi
    public final void LJIJJ(String schema, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ.LJIJJ(schema, z);
    }

    public C384840EwB() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ILiveCommonServiceApi.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (ILiveCommonServiceApi) interfaceC744602ojLIZ;
    }
}
