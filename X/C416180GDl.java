package X;

import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.repository.internal.fetcher.EffectPlatformSearchIteratorKt;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416180GDl extends C0GDF implements ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> {
    public final int LJI;

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<Pair<List<InfoStickerEffect>, InfoStickerListModel>> LIZ() {
        return LJI(this.LJI);
    }

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<List<InfoStickerEffect>> next() {
        return ICukaieRawDataFixedIterator.DefaultImpls.LIZ(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C416180GDl(Function0 effectPlatform, int i, String creationId, String imageUri, int i2) {
        C413560G3j startCursor = EffectPlatformSearchIteratorKt.LIZ;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        super(effectPlatform, i, creationId, imageUri, startCursor);
        this.LJI = i2;
    }
}
