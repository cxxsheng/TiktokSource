package X;

import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0QW0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QW0 implements ISocialCameraRecordDepend {
    public static final C0QW0 LIZIZ = new C0QW0();
    public final /* synthetic */ ISocialCameraRecordDepend LIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final View LIZ(ObjectContainer diContainer, String str) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return this.LIZ.LIZ(diContainer, str);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZIZ(ObjectContainer diContainer, CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        this.LIZ.LIZIZ(diContainer, shootMode);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZJ(ObjectContainer diContainer, String str, boolean z, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LIZJ(diContainer, str, z, view);
    }

    public C0QW0() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ISocialCameraRecordDepend) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISocialCameraRecordDepend.class));
    }
}
