package X;

import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358030lKo extends AbstractC413570G3k<List<? extends AbstractC1354770lFY>> implements InterfaceC413950G4w {
    public final Function0<String> LIZ;
    public final Function0<String> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<String> LIZLLL;

    @Override // X.C0G4Y
    public final Observable<List<AbstractC1354770lFY>> LJFF() {
        Observable<List<AbstractC1354770lFY>> observableJust = Observable.just(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1354770lFY[]{new C1354760lFX(this.LIZ.invoke(), this.LIZIZ.invoke()), new C1354750lFW(this.LIZJ.invoke(), this.LIZLLL.invoke())}));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public C1358030lKo(Function0<String> stickerPanelSupplier, Function0<String> stickerNameSupplier, Function0<String> emojiPanelSupplier, Function0<String> emojiNameSupplier) {
        Intrinsics.checkNotNullParameter(stickerPanelSupplier, "stickerPanelSupplier");
        Intrinsics.checkNotNullParameter(stickerNameSupplier, "stickerNameSupplier");
        Intrinsics.checkNotNullParameter(emojiPanelSupplier, "emojiPanelSupplier");
        Intrinsics.checkNotNullParameter(emojiNameSupplier, "emojiNameSupplier");
        this.LIZ = stickerPanelSupplier;
        this.LIZIZ = stickerNameSupplier;
        this.LIZJ = emojiPanelSupplier;
        this.LIZLLL = emojiNameSupplier;
    }
}
