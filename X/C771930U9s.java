package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771930U9s implements IFetchEffectListener {
    public final /* synthetic */ BaseStickerSourceManager LIZ;

    public C771930U9s(BaseStickerSourceManager baseStickerSourceManager) {
        this.LIZ = baseStickerSourceManager;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        Long lLIZJ;
        ImageEffect imageEffectLIZ;
        TemplateItem templateItem;
        if (effect instanceof ImageEffect) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Effect image, preload onStart: ");
            if (effect != null && (imageEffectLIZ = C771660U8r.LIZ(effect)) != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null) {
                lLIZJ = templateItem.LIZJ();
            } else {
                lLIZJ = null;
            }
            sb.append(lLIZJ);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        if (effect instanceof ImageEffect) {
            this.LIZ.LJJJJIZL.remove(effect);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Effect image, preload on Success ");
            sb.append(effect);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Long lLIZJ;
        ImageEffect imageEffectLIZ;
        TemplateItem templateItem;
        Intrinsics.checkNotNullParameter(e, "e");
        if (effect instanceof ImageEffect) {
            this.LIZ.LJJJJIZL.remove(effect);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Effect image, preload onFail: ");
            if (effect != null && (imageEffectLIZ = C771660U8r.LIZ(effect)) != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null) {
                lLIZJ = templateItem.LIZJ();
            } else {
                lLIZJ = null;
            }
            sb.append(lLIZJ);
            sb.append("  ");
            sb.append(e.getMsg());
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        }
    }
}
