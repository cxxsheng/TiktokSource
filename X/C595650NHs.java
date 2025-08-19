package X;

import android.content.Context;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;

/* renamed from: X.0NHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595650NHs implements InterfaceC589320MxD {
    public final Context a;

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return 4;
    }

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return false;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        IWebPreCreateService iWebPreCreateService;
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(IWebKitService.class);
        if (this.a != null && (iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class)) != null) {
            iWebPreCreateService.submitPreCreateWebView(this.a);
        }
    }

    public C595650NHs(Context context) {
        this.a = context;
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }
}
