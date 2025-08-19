package X;

import com.bytedance.kmp.applog.IKmpApplogService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Ew3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384760Ew3 implements IKmpApplogService {
    public static final C384760Ew3 LIZIZ = new C384760Ew3();
    public final /* synthetic */ IKmpApplogService LIZ;

    @Override // com.bytedance.kmp.applog.IKmpApplogService
    public final void LJJJI(String event, String params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJJJI(event, params);
    }

    @Override // com.bytedance.kmp.applog.IKmpApplogService
    public void onEvent(String event, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.onEvent(event, params);
    }

    public C384760Ew3() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpApplogService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IKmpApplogService) interfaceC744602ojLIZ;
    }
}
