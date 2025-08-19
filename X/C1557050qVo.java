package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;

/* renamed from: X.0qVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557050qVo {
    public final /* synthetic */ IWebResourceRequest LIZ;

    public final Uri LIZ() {
        return this.LIZ.getUrl();
    }

    public final boolean LIZIZ() {
        return this.LIZ.isForMainFrame();
    }

    public C1557050qVo(IWebResourceRequest iWebResourceRequest) {
        this.LIZ = iWebResourceRequest;
    }
}
