package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Tpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763150Tpu implements ISocialCameraRuntimeService {
    public static final C763150Tpu LIZIZ = new C763150Tpu();
    public final /* synthetic */ ISocialCameraRuntimeService LIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC421880GZj LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC674290QQe LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC1386410m4a LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC675780QVx LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final C0TAR publishService() {
        return this.LIZ.publishService();
    }

    public C763150Tpu() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ISocialCameraRuntimeService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISocialCameraRuntimeService.class));
    }
}
