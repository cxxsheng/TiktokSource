package X;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731980v3x {
    public final InterfaceC1732010v40 LIZ;
    public final InterfaceC1732040v43 LIZIZ;

    public final boolean LIZIZ() {
        FeedParam feedParamLIZIZ;
        InterfaceC1732010v40 interfaceC1732010v40 = this.LIZ;
        if (interfaceC1732010v40 == null || (feedParamLIZIZ = interfaceC1732010v40.LIZIZ()) == null || !feedParamLIZIZ.isFromSharedAlbum()) {
            return false;
        }
        return true;
    }

    public final SessionInfo LIZ() {
        Object objLIZIZ;
        InterfaceC1705040uMV sessionInfo;
        InterfaceC1732030v42 interfaceC1732030v42;
        InterfaceC1732010v40 interfaceC1732010v40 = this.LIZ;
        if (interfaceC1732010v40 != null) {
            objLIZIZ = interfaceC1732010v40.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if ((objLIZIZ instanceof InterfaceC1732030v42) && (interfaceC1732030v42 = (InterfaceC1732030v42) objLIZIZ) != null) {
            sessionInfo = interfaceC1732030v42.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        if (!(sessionInfo instanceof SessionInfo)) {
            return null;
        }
        return (SessionInfo) sessionInfo;
    }

    public C1731980v3x(InterfaceC1732010v40 interfaceC1732010v40, C1731970v3w callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = interfaceC1732010v40;
        this.LIZIZ = callback;
    }
}
