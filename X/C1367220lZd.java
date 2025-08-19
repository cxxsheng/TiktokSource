package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367220lZd implements InterfaceC1366800lYx {
    public final C0GDR LIZ;
    public final InterfaceC1368210lbE LIZIZ;

    public C1367220lZd(C0GDR effectPlatform, InterfaceC1368210lbE repository) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LIZ = effectPlatform;
        this.LIZIZ = repository;
    }

    @Override // X.InterfaceC1366800lYx
    public final void LIZ(EffectCategoryResponse category, IUpdateTagListener iUpdateTagListener) {
        Intrinsics.checkNotNullParameter(category, "category");
        C0GDR c0gdr = this.LIZ;
        String id = category.getId();
        String tagsUpdateTime = category.getTagsUpdateTime();
        if (iUpdateTagListener == null) {
            iUpdateTagListener = new IUpdateTagListener() { // from class: X.0lZf
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
                public final void onFinally() {
                }
            };
        }
        c0gdr.LIZIZ(id, tagsUpdateTime, iUpdateTagListener);
    }

    @Override // X.InterfaceC1366800lYx
    public final void LIZIZ(EffectCategoryResponse category, C1367210lZc listener) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIIZZ(category.getId(), category.getTags(), category.getTagsUpdateTime(), listener);
    }

    @Override // X.InterfaceC1366800lYx
    public final void LIZJ(FilterBean filter, IUpdateTagListener iUpdateTagListener) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Effect effectLIZIZ = C0SYF.LIZIZ(filter, this.LIZIZ.LJIIL());
        if (effectLIZIZ != null) {
            C0GDR c0gdr = this.LIZ;
            String id = effectLIZIZ.getId();
            String tagsUpdatedAt = effectLIZIZ.getTagsUpdatedAt();
            if (iUpdateTagListener == null) {
                iUpdateTagListener = new IUpdateTagListener() { // from class: X.0lZe
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
                    public final void onFinally() {
                    }
                };
            }
            c0gdr.LIZIZ(id, tagsUpdatedAt, iUpdateTagListener);
        }
    }
}
