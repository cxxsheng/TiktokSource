package X;

import com.google.common.base.Function;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0GqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432300GqX implements Function<ProviderEffect, Effect> {
    @Override // com.google.common.base.Function
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Effect apply(ProviderEffect providerEffect) {
        String url;
        if (providerEffect == null) {
            return new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        }
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setEffectId(providerEffect.getId());
        String title = providerEffect.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        effect.setName(title);
        String path = providerEffect.getPath();
        if (path == null) {
            path = "";
        }
        effect.setUnzipPath(path);
        effect.setEffectType(10);
        String[] strArr = new String[1];
        ProviderEffect.StickerBean thumbnail_sticker = providerEffect.getThumbnail_sticker();
        if (thumbnail_sticker != null && (url = thumbnail_sticker.getUrl()) != null) {
            str = url;
        }
        strArr[0] = str;
        effect.setIconUrl(new UrlModel(CollectionsKt__CollectionsKt.arrayListOf(strArr), null, null, null));
        return effect;
    }
}
