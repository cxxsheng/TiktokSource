package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0QRY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRY implements ISocialCameraEditDepend {
    public static final C0QRY LIZIZ = new C0QRY();
    public final /* synthetic */ ISocialCameraEditDepend LIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZ(ObjectContainer diContainer, LifecycleOwner lifecycleOwner, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZ(diContainer, lifecycleOwner, callback);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZIZ(ObjectContainer diContainer, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ.LIZIZ(diContainer, view);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZJ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ.LIZJ(diContainer);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LIZLLL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ.LIZLLL(diContainer);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraEditDepend
    public final void LJ(int i, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ.LJ(i, diContainer);
    }

    public C0QRY() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ISocialCameraEditDepend) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISocialCameraEditDepend.class));
    }
}
