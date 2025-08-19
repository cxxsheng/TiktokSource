package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484560oct extends C1449260nhx<IMediaLinkOutService> implements InterfaceC954730aqK {
    public C1484560oct() {
        super(ServiceManager.LJIIJ(IMediaLinkOutService.class));
    }

    @Override // X.InterfaceC954730aqK
    public final boolean isUserInMediaLink(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return ((IMediaLinkOutService) this.LIZ).isUserInMediaLink(uid);
    }
}
