package X;

import com.bytedance.kmp.log.IKmpLogService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0EwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384910EwI implements IKmpLogService {
    public static final C384910EwI LIZIZ = new C384910EwI();
    public final /* synthetic */ IKmpLogService LIZ;

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJ(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJ(tag, msg, z);
    }

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJFF(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJFF(tag, msg, z);
    }

    @Override // com.bytedance.kmp.log.IKmpLogService
    public final void LJI(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJI(tag, msg, z);
    }

    public C384910EwI() {
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpLogService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        this.LIZ = (IKmpLogService) interfaceC744602ojLIZ;
    }
}
