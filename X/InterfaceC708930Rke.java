package X;

import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;

/* renamed from: X.0Rke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC708930Rke {
    void isTagUpdated(Effect effect, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener);

    void isTagUpdated(EffectCategoryModel effectCategoryModel, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener);

    void updateTag(Effect effect, IUpdateTagListener iUpdateTagListener);

    void updateTag(EffectCategoryModel effectCategoryModel, IUpdateTagListener iUpdateTagListener);
}
