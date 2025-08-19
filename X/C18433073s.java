package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;

/* renamed from: X.073s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18433073s implements InterfaceC1607870rpm, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1607870rpm
    public final boolean handle(Context context, Uri uri) {
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }
}
