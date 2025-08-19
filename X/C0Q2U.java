package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q2U, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q2U extends C0Q21 {
    public final InterfaceC668160Q2p LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Q2U(Context context, DataCenter feedDataCenter, C0Q2G feedInfoProvider, InterfaceC668160Q2p interfaceC668160Q2p) {
        super(context, feedDataCenter, feedInfoProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedDataCenter, "feedDataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        this.LJ = interfaceC668160Q2p;
        this.LJFF = "AudioChatStageFeedDynamicHandler";
    }
}
