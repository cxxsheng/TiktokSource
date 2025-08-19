package X;

import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370200leR implements InterfaceC708930Rke {
    public final C0GDR LIZ;

    public C1370200leR(C0GDR effectPlatformPrimitive) {
        Intrinsics.checkNotNullParameter(effectPlatformPrimitive, "effectPlatformPrimitive");
        this.LIZ = effectPlatformPrimitive;
    }

    @Override // X.InterfaceC708930Rke
    public final void isTagUpdated(Effect effect, IIsTagNeedUpdatedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (effect != null) {
            this.LIZ.LJIIIIZZ(effect.getId(), effect.getTags(), effect.getTagsUpdatedAt(), listener);
        }
    }

    @Override // X.InterfaceC708930Rke
    public final void updateTag(Effect effect, IUpdateTagListener iUpdateTagListener) {
        C708960Rkh listener = C708960Rkh.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(effect.getId(), effect.getTagsUpdatedAt(), listener);
    }

    @Override // X.InterfaceC708930Rke
    public final void isTagUpdated(EffectCategoryModel effectCategoryModel, IIsTagNeedUpdatedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (effectCategoryModel != null) {
            this.LIZ.LJIIIIZZ(effectCategoryModel.getId(), effectCategoryModel.getTags(), effectCategoryModel.getTagsUpdateTime(), listener);
        }
    }

    @Override // X.InterfaceC708930Rke
    public final void updateTag(EffectCategoryModel effectCategoryModel, IUpdateTagListener iUpdateTagListener) {
        C1370210leS listener = C1370210leS.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(effectCategoryModel.getId(), effectCategoryModel.getTagsUpdateTime(), listener);
    }
}
