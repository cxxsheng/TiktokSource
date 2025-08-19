package X;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C407810Fs8 implements InterfaceC413960G4x {
    public final LinkedHashMap<String, ICustomStickerCategory> LIZ;
    public final Map<String, ICustomStickerCategory> LIZIZ;

    @Override // X.InterfaceC413960G4x
    public final void LIZJ(List<GenericEffectCategoryModel> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    @Override // X.InterfaceC413960G4x
    public final Map<String, ICustomStickerCategory> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC413960G4x
    public final void LIZ() {
        Collection<ICustomStickerCategory> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ICustomStickerCategory) it.next()).LIZ();
        }
    }

    public C407810Fs8(C0G77 configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        LinkedHashMap<String, ICustomStickerCategory> linkedHashMap = new LinkedHashMap<>();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap;
    }

    @Override // X.InterfaceC413960G4x
    public final void addCustomStickerCategory(ICustomStickerCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ.put(category.LIZJ().getKey(), category);
    }

    @Override // X.InterfaceC413960G4x
    public void LIZIZ(List<EffectCategoryModel> origin) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ICustomStickerCategory iCustomStickerCategory = (ICustomStickerCategory) ((Map.Entry) it.next()).getValue();
            if (iCustomStickerCategory.LIZIZ() >= 0 && iCustomStickerCategory.LIZIZ() < origin.size() && (iLIZIZ = iCustomStickerCategory.LIZIZ()) >= 0) {
                origin.add(iLIZIZ, iCustomStickerCategory.LIZJ());
            } else {
                origin.add(iCustomStickerCategory.LIZJ());
            }
        }
    }
}
