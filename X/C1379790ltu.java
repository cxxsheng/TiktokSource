package X;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ltu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379790ltu {
    public static final InfoStickerEffect LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        InfoStickerEffect infoStickerEffect = new InfoStickerEffect();
        infoStickerEffect.setLoki_effect(effect);
        infoStickerEffect.setSource(1);
        return infoStickerEffect;
    }

    public static final Effect LIZ(InfoStickerEffect infoStickerEffect) {
        boolean z;
        String url;
        Intrinsics.checkNotNullParameter(infoStickerEffect, "<this>");
        Integer source = infoStickerEffect.getSource();
        if (source != null && source.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), new Effect(infoStickerEffect.getLoki_effect()));
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setEffectId(infoStickerEffect.getId());
        String title = infoStickerEffect.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        effect.setName(title);
        String path = infoStickerEffect.getPath();
        if (path == null) {
            path = "";
        }
        effect.setUnzipPath(path);
        String[] strArr = new String[1];
        ProviderEffect.StickerBean thumbnailSticker = infoStickerEffect.getThumbnailSticker();
        if (thumbnailSticker == null || (url = thumbnailSticker.getUrl()) == null) {
            url = "";
        }
        strArr[0] = url;
        effect.setIconUrl(new UrlModel(CollectionsKt__CollectionsKt.arrayListOf(strArr), null, null, null));
        effect.setTags(infoStickerEffect.getTags());
        String extra = infoStickerEffect.getSticker().getExtra();
        if (extra != null) {
            str = extra;
        }
        effect.setExtra(str);
        effect.setDesigner_nickname(infoStickerEffect.getLoki_effect().getDesigner_nickname());
        if (objLIZ == null) {
            objLIZ = effect;
        }
        return (Effect) objLIZ;
    }
}
