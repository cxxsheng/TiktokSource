package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q2Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q2Z extends C0Q21 {
    public final String LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Q2Z(Context context, DataCenter feedDataCenter, C0Q2G feedInfoProvider) {
        super(context, feedDataCenter, feedInfoProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedDataCenter, "feedDataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        this.LJ = "AvatarFeedDynamicHandler";
    }
}
