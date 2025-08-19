package X;

import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414600G7j {
    public static final List<EffectCategoryModel> LIZIZ(IStickerSource iStickerSource) {
        Intrinsics.checkNotNullParameter(iStickerSource, "<this>");
        List<EffectCategoryModel> list = (List) iStickerSource.LJ().getValue();
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final CategoryEffectModel LIZ(IStickerSource iStickerSource, String str) {
        LiveDataWrapper liveDataWrapper;
        Intrinsics.checkNotNullParameter(iStickerSource, "<this>");
        if (str == null || (liveDataWrapper = (LiveDataWrapper) iStickerSource.LJIJJ(null, str, false, false).getValue()) == null) {
            return null;
        }
        return (CategoryEffectModel) liveDataWrapper.LIZ;
    }
}
