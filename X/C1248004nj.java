package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1248004nj {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1248004nj(Function0<Unit> clickSwitchCamera, Function0<Unit> previewPhotos, Function1<? super Boolean, Unit> showOrHideAlbumIcon) {
        Intrinsics.checkNotNullParameter(clickSwitchCamera, "clickSwitchCamera");
        Intrinsics.checkNotNullParameter(previewPhotos, "previewPhotos");
        Intrinsics.checkNotNullParameter(showOrHideAlbumIcon, "showOrHideAlbumIcon");
        this.LIZ = clickSwitchCamera;
        this.LIZIZ = previewPhotos;
        this.LIZJ = showOrHideAlbumIcon;
    }
}
