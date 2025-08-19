package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.services.upload.IPhotoPreDownloadMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698160RJz extends C0RK1<Unit> {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC687550QrG LIZJ;
    public final String LIZLLL;
    public final ShortVideoContext LJ;
    public final Function0<C0R23> LJFF;
    public final Function0<InterfaceC688630Qt0> LJI;
    public final TextStickerData LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;
    public final IPhotoPreDownloadMusic LJIIIZ;
    public final AlbumPreMusicComponent LJIIJ;

    public C698160RJz(FragmentActivity activity, LifecycleOwner lifecycleOwner, InterfaceC687550QrG cameraApiComponent, String localPath, ShortVideoContext shortVideoContext, Function0 filterModule, Function0 stickerModule, TextStickerData textStickerData, Function1 endAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(filterModule, "filterModule");
        Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = cameraApiComponent;
        this.LIZLLL = localPath;
        this.LJ = shortVideoContext;
        this.LJFF = filterModule;
        this.LJI = stickerModule;
        this.LJII = textStickerData;
        this.LJIIIIZZ = endAction;
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }
}
