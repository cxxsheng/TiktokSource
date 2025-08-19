package X;

import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701110RVi {
    /* JADX WARN: Multi-variable type inference failed */
    public static final int LJ(InterfaceC700130RRo interfaceC700130RRo) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        C0RW4 c0rw4 = (C0RW4) interfaceC700130RRo.stickerChanges().LJIJ().getValue();
        if (c0rw4 != null) {
            return c0rw4.LIZIZ;
        }
        return 0;
    }

    public static final int LIZJ(InterfaceC700130RRo interfaceC700130RRo) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Map<String, ICustomStickerCategory> mapLIZLLL = interfaceC700130RRo.LJJIJIIJIL().LIZIZ().LIZLLL();
        ArrayList arrayList = new ArrayList(mapLIZLLL.size());
        Iterator<Map.Entry<String, ICustomStickerCategory>> it = mapLIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        int i = 0;
        for (Object obj : C414600G7j.LIZIZ(interfaceC700130RRo.LJJIJIIJIL().LJIIIZ())) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!arrayList.contains(((EffectCategoryModel) obj).getKey())) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    public static final boolean LJFF(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        return interfaceC700130RRo.stickerChanges().LJIILLIIL(effect);
    }

    public static final int LIZ(InterfaceC700130RRo interfaceC700130RRo, String category) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(category, "category");
        Iterator<EffectCategoryModel> it = C414600G7j.LIZIZ(interfaceC700130RRo.LJJIJIIJIL().LJIIIZ()).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(it.next().getKey(), category)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static final boolean LJIIIIZZ(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (effect.getEffectType() == 0 && !IStickerDownloader.DefaultImpls.checkEffectDownloaded$default(interfaceC700130RRo.LJJIJIIJIL().LJIJI(), effect, false, false, 6, null)) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        String effectId;
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        if (effect == null) {
            return false;
        }
        String effectId2 = effect.getEffectId();
        Effect effectLJJJJIZL = interfaceC700130RRo.LJJJJIZL();
        String resourceId = null;
        if (effectLJJJJIZL != null) {
            effectId = effectLJJJJIZL.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            if (!Intrinsics.areEqual(interfaceC700130RRo.getConfigure().LIZ, "livestreaming")) {
                return false;
            }
            String resourceId2 = effect.getResourceId();
            Effect effectLJJJJIZL2 = interfaceC700130RRo.LJJJJIZL();
            if (effectLJJJJIZL2 != null) {
                resourceId = effectLJJJJIZL2.getResourceId();
            }
            if (!Intrinsics.areEqual(resourceId2, resourceId)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LJII(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        String effectId;
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        if (effect == null) {
            return false;
        }
        String effectId2 = effect.getEffectId();
        Effect currentEffect = interfaceC700130RRo.getCurrentEffect();
        String resourceId = null;
        if (currentEffect != null) {
            effectId = currentEffect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            if (!Intrinsics.areEqual(interfaceC700130RRo.getConfigure().LIZ, "livestreaming")) {
                return false;
            }
            String resourceId2 = effect.getResourceId();
            Effect currentEffect2 = interfaceC700130RRo.getCurrentEffect();
            if (currentEffect2 != null) {
                resourceId = currentEffect2.getResourceId();
            }
            if (!Intrinsics.areEqual(resourceId2, resourceId)) {
                return false;
            }
        }
        return true;
    }

    public static final Effect LIZIZ(InterfaceC700130RRo interfaceC700130RRo, List<? extends Effect> stickers, int i) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        if (stickers.size() - 2 < i) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        int size = stickers.size();
        while (i < size) {
            if (LJIIIIZZ(interfaceC700130RRo, stickers.get(i))) {
                return stickers.get(i);
            }
            i++;
        }
        return null;
    }

    public static final List<Effect> LIZLLL(InterfaceC700130RRo interfaceC700130RRo, List<? extends Effect> stickers, int i, int i2) {
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        if (stickers.size() - 2 < i) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i2 <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (i < 0) {
            i = 0;
        }
        int size = stickers.size();
        while (i < size) {
            if (LJIIIIZZ(interfaceC700130RRo, stickers.get(i))) {
                arrayList.add(stickers.get(i));
                if (arrayList.size() == i2) {
                    return arrayList;
                }
            }
            i++;
        }
        return arrayList;
    }
}
