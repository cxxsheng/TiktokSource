package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940990aUA implements InterfaceC1636440sZr, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1636440sZr
    public final boolean LLIIII(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uriString);
    }

    @Override // X.InterfaceC1636440sZr
    public final boolean handleSchema(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    @Override // X.InterfaceC1636440sZr
    public final boolean vp(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.handleSchema(context, uri);
        }
        return false;
    }
}
