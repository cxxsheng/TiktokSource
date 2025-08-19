package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0RVC, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RVC implements C0RVL {
    public static final C0RVC LIZ = new C0RVC();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RVL
    public final ValidateResult LIZ(InterfaceC700130RRo stickerDataManager, Effect effect) {
        String name;
        String modelId;
        String modelId2;
        List<String> children;
        String effectId;
        String modelId3;
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect:");
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        if (effect != null && GenericEffectPanelModelKt.getModelId(effect) != null) {
            C0RVB c0rvbStickerChanges = stickerDataManager.stickerChanges();
            String modelId4 = GenericEffectPanelModelKt.getModelId(effect);
            Effect effect2 = (Effect) c0rvbStickerChanges.LIZIZ().getValue();
            if (effect2 != null) {
                modelId = GenericEffectPanelModelKt.getModelId(effect2);
            } else {
                modelId = null;
            }
            if (Intrinsics.areEqual(modelId4, modelId)) {
                return new ValidateResult(true, null);
            }
            String modelId5 = GenericEffectPanelModelKt.getModelId(effect);
            Effect effect3 = (Effect) c0rvbStickerChanges.LJIILL().getValue();
            if (effect3 != null) {
                modelId2 = GenericEffectPanelModelKt.getModelId(effect3);
            } else {
                modelId2 = null;
            }
            if (Intrinsics.areEqual(modelId5, modelId2)) {
                return new ValidateResult(true, null);
            }
            if (!TextUtils.isEmpty(effect.getParentId())) {
                String parentId = effect.getParentId();
                Effect effect4 = (Effect) c0rvbStickerChanges.LJIILL().getValue();
                if (effect4 != null) {
                    modelId3 = GenericEffectPanelModelKt.getModelId(effect4);
                } else {
                    modelId3 = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(parentId, modelId3, false, 2, null)) {
                    return new ValidateResult(true, null);
                }
            }
            if (C0RQX.LJJIIJZLJL(effect) && (children = effect.getChildren()) != null && !children.isEmpty()) {
                Effect effect5 = (Effect) c0rvbStickerChanges.LIZIZ().getValue();
                if (effect5 != null) {
                    effectId = effect5.getEffectId();
                } else {
                    effectId = null;
                }
                if (CollectionsKt___CollectionsKt.contains(children, effectId)) {
                    return new ValidateResult(true, null);
                }
            }
            return new ValidateResult(false, "not_latest_want_to_use_sticker");
        }
        return new ValidateResult(true, null);
    }
}
