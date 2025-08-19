package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8Q, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G8Q extends GenericEffectPanelModel {
    public final Effect LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0G8Q) && Intrinsics.areEqual(this.LJIIIIZZ, ((C0G8Q) obj).LJIIIIZZ);
    }

    public final int hashCode() {
        Effect effect = this.LJIIIIZZ;
        if (effect == null) {
            return 0;
        }
        return effect.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectModel(effect=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G8Q() {
        this(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0G8Q(Effect effect) {
        String effect_id;
        String name;
        List<String> url_list;
        String str = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        Integer numValueOf = Integer.valueOf(GenericTemplateType.LokiEffect.ordinal());
        if (effect != null) {
            name = effect.getName();
            UrlModel icon_url = effect.getIcon_url();
            if (icon_url != null && (url_list = icon_url.getUrl_list()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
            }
        } else {
            name = null;
        }
        super(null, effect_id, numValueOf, name, null, str, 1047917);
        this.LJIIIIZZ = effect;
    }
}
