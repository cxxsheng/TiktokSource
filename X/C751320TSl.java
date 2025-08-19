package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751320TSl implements IEffectService.OnVideoCoverCallback {
    public final /* synthetic */ IEffectService.OnVideoCoverCallback LIZ;
    public final /* synthetic */ AwemeDraft LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
    public final void onGetVideoCoverFailed(int i) {
        AwemeDraftExtension.LJJII(this.LIZIZ, this.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
    public final void onGetVideoCoverSuccess(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ.onGetVideoCoverSuccess(bitmap);
    }

    public C751320TSl(AwemeDraft awemeDraft, IEffectService.OnVideoCoverCallback onVideoCoverCallback) {
        this.LIZ = onVideoCoverCallback;
        this.LIZIZ = awemeDraft;
    }
}
