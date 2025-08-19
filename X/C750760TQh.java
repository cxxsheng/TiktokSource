package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750760TQh implements IEffectService.OnVideoCoverCallback {
    public final /* synthetic */ InterfaceC750720TQd LIZ;

    public C750760TQh(InterfaceC750720TQd interfaceC750720TQd) {
        this.LIZ = interfaceC750720TQd;
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
    public final void onGetVideoCoverFailed(int i) {
        this.LIZ.onGetVideoCoverFailed(i);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
    public final void onGetVideoCoverSuccess(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ.LIZIZ(new C427880GjP(bitmap, null));
    }
}
