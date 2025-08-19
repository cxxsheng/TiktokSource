package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRecordService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0LPD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPD implements ISocialCameraRecordService {
    public static final C0LPD LIZIZ = new C0LPD();
    public final /* synthetic */ ISocialCameraRecordService LIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRecordService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    public C0LPD() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ISocialCameraRecordService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISocialCameraRecordService.class));
    }
}
