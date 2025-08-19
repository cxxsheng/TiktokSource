package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707970Rj6 extends C1826850xWy {
    public final Bundle g;

    @Override // X.C1826850xWy
    public final C709000Rkl o2(int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return new C709000Rkl(effect, i, getCategoryPosition(), false, false, true, this.g, null, null, null, 920);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C707970Rj6(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, boolean z, InterfaceC1825220xUL<Effect> viewModel) {
        Bundle bundle;
        super(itemView, stickerImageView, stickerDataManager, tagHandler, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (z) {
            bundle = new Bundle();
            bundle.putBoolean("is_video_used_sticker", true);
        } else {
            bundle = null;
        }
        this.g = bundle;
    }
}
