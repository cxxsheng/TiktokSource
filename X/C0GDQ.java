package X;

import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDQ, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GDQ extends C0GDF {
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    @Override // X.C0GDF
    public final Single LJII(final C413560G3j cursorData) {
        Intrinsics.checkNotNullParameter(cursorData, "cursorData");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GDP
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C0D8K<InfoStickerListModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0GDR c0gdrInvoke = this.LIZ.LIZJ.invoke();
                C0GDQ c0gdq = this.LIZ;
                c0gdrInvoke.LJJIII(c0gdq.LJI, c0gdq.LJII, c0gdq.LJIIIIZZ, null, Integer.valueOf(cursorData.LIZ), new C0GDO(emitter));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GDQ(Function0 effectPlatform, String creationId, String imageUri, String keyWord, C413560G3j startCursor) {
        super(effectPlatform, 2, creationId, imageUri, startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LJI = creationId;
        this.LJII = imageUri;
        this.LJIIIIZZ = keyWord;
    }
}
