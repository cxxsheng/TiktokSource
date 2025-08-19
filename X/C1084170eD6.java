package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084170eD6 {
    public final InterfaceC1084240eDD LIZ;
    public final SharePackage LIZIZ;
    public final Context LIZJ;

    public final void LIZ(InterfaceC1081140e8D channel, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ.onChannelShare(channel.getValue(), z, this.LIZIZ, this.LIZJ);
    }

    public C1084170eD6(InterfaceC1084240eDD listener, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = listener;
        this.LIZIZ = sharePackage;
        this.LIZJ = context;
    }
}
