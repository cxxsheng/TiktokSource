package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698140RJx extends C0RK1<Unit> {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ShortVideoContext LIZJ;
    public final String LIZLLL;
    public final Function0<InterfaceC688630Qt0> LJ;
    public final C0R8G LJFF;
    public final Function0<BeautyMetadata> LJI;
    public final Function0<FilterBean> LJII;
    public final Function0<InterfaceC690940Qwj> LJIIIIZZ;
    public final InterfaceC692890Qzs LJIIIZ;
    public final Function0<AlbumPreMusicComponent> LJIIJ;
    public final RecordRatioApiComponent LJIIJJI;
    public final Function1<Boolean, Unit> LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C698140RJx(FragmentActivity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, String localPath, Function0<? extends InterfaceC688630Qt0> stickerModule, C0R8G photoResult, Function0<BeautyMetadata> function0, Function0<? extends FilterBean> function02, Function0<? extends InterfaceC690940Qwj> function03, InterfaceC692890Qzs interfaceC692890Qzs, Function0<AlbumPreMusicComponent> function04, RecordRatioApiComponent recordRatioApiComponent, Function1<? super Boolean, Unit> endAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = localPath;
        this.LJ = stickerModule;
        this.LJFF = photoResult;
        this.LJI = function0;
        this.LJII = function02;
        this.LJIIIIZZ = function03;
        this.LJIIIZ = interfaceC692890Qzs;
        this.LJIIJ = function04;
        this.LJIIJJI = recordRatioApiComponent;
        this.LJIIL = endAction;
    }
}
