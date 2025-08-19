package X;

import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458150nwI extends C1449260nhx<ILinkUserInfoCenter<ILinkPlayerInfoBridge>> {
    public final int LJIIJ() {
        return ((ILinkUserInfoCenter) this.LIZ).LIZJ();
    }

    public final List<ILinkPlayerInfoBridge> LJIIJJI() {
        return ((ILinkUserInfoCenter) this.LIZ).N();
    }

    public final List<ILinkPlayerInfoBridge> LJIIL() {
        return ((ILinkUserInfoCenter) this.LIZ).getOnlineUserList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458150nwI(ILinkUserInfoCenter<ILinkPlayerInfoBridge> proxy) {
        super(proxy);
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    public final ILinkPlayerInfoBridge LJIIIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((ILinkUserInfoCenter) this.LIZ).z(userId, null);
    }

    public final int LJIILIIL(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((ILinkUserInfoCenter) this.LIZ).LIZLLL(userId);
    }
}
