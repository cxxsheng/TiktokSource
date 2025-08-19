package X;

import android.os.Binder;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.session.MediaSessionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ayz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class BinderC2201381Ayz extends Binder {
    public final MediaSessionService a;

    public BinderC2201381Ayz(MediaSessionService mService) {
        Intrinsics.checkNotNullParameter(mService, "mService");
        this.a = mService;
    }
}
