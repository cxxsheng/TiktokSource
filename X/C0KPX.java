package X;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.bduploader.BDVideoUploader;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0KPX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KPX {
    public static BDVideoUploader LIZ;

    @JvmStatic
    public static final String LIZ(XContextProviderFactory xContextProviderFactory) {
        IBulletContainer iBulletContainer;
        if (xContextProviderFactory == null) {
            return null;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
        if ((contextProviderFactory == null || (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) == null) && (iBulletContainer = (IBulletContainer) xContextProviderFactory.provideInstance(IBulletContainer.class)) == null) {
            return null;
        }
        return iBulletContainer.getSessionId();
    }
}
