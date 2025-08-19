package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901420ZHt {
    public final INetworkModule.RequestType LIZ;
    public final INetworkModule.RequestSource LIZIZ;

    public /* synthetic */ C901420ZHt(INetworkModule.RequestType requestType) {
        this(requestType, INetworkModule.RequestSource.DEFAULT);
    }

    public C901420ZHt(INetworkModule.RequestType type, INetworkModule.RequestSource source) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = type;
        this.LIZIZ = source;
    }
}
