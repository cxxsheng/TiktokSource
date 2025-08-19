package X;

import android.app.Activity;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534530pvU extends C1154630g2k {
    public final BulletContext b;
    public final IKitViewService c;
    public IBulletActivityWrapper d;

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IBulletActivityWrapper getActivityWrapper() {
        return this.d;
    }

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final BulletContext getBulletContext() {
        return this.b;
    }

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IKitViewService getKitView() {
        return this.c;
    }

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final String getSessionId() {
        return this.b.getSessionId();
    }

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        this.d = iBulletActivityWrapper;
    }

    @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.c.sendEvent(event.getName(), event.getParams());
    }

    public C1534530pvU(Activity activity, BulletContext bCtx, LynxKitView kitViewService) {
        C1541590q6s c1541590q6s;
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        this.b = bCtx;
        this.c = kitViewService;
        if (activity != null) {
            c1541590q6s = new C1541590q6s(activity);
        } else {
            c1541590q6s = null;
        }
        this.d = c1541590q6s;
    }
}
