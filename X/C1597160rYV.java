package X;

import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.revenue.player.TextRenderUtils;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597160rYV<T> implements SingleOnSubscribe {
    public final /* synthetic */ IText LIZ;
    public final /* synthetic */ Map<String, ITextPiece> LIZIZ;
    public final /* synthetic */ TextRenderUtils LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1597160rYV(IText iText, Map<String, ? extends ITextPiece> map, TextRenderUtils textRenderUtils) {
        this.LIZ = iText;
        this.LIZIZ = map;
        this.LIZJ = textRenderUtils;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<AbstractC1597450rYy<SpannableString>> it) {
        Collection<ITextPiece> collectionEmptyList;
        Intrinsics.checkNotNullParameter(it, "it");
        List<ITextPiece> pieces = this.LIZ.getPieces();
        if (pieces == null) {
            pieces = CollectionsKt__CollectionsKt.emptyList();
        }
        Map<String, ITextPiece> map = this.LIZIZ;
        if (map == null || (collectionEmptyList = map.values()) == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) pieces, (Iterable) collectionEmptyList);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = listPlus.iterator();
        while (it2.hasNext()) {
            ITextPieceImage imageValue = ((ITextPiece) it2.next()).getImageValue();
            if (imageValue != null) {
                arrayList.add(imageValue);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((ITextPieceImage) it3.next()).setScaleType(ITextPieceImage.ScaleType.FIT_TEXT_SIZE_CENTER_CANVAS);
        }
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy.LIZIZ.LJ(this.LIZ, this.LIZJ.LJFF(this.LIZIZ), new C1583040rBj(), new InterfaceC1596470rXO() { // from class: X.0rYW
            @Override // X.InterfaceC1596470rXO
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1596470rXO
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                SingleEmitter<AbstractC1597450rYy<SpannableString>> singleEmitter = it;
                Intrinsics.checkNotNull(singleEmitter);
                RxUtilKt.LJI(singleEmitter, new C1597440rYx(spannable));
            }
        });
    }
}
