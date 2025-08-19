package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXP extends C0RXR<Intent> {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ShortVideoContext LIZJ;
    public final ArrayList<MediaModel> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final AlbumPreMusicComponent LJII;
    public final Function1<Integer, Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Boolean> LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0RXP(FragmentActivity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, ArrayList<MediaModel> selectedMediaData, boolean z, boolean z2, boolean z3, AlbumPreMusicComponent albumPreMusicComponent, Function1<? super Integer, Unit> success, Function0<Unit> failure, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(selectedMediaData, "selectedMediaData");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failure, "failure");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = selectedMediaData;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = albumPreMusicComponent;
        this.LJIIIIZZ = success;
        this.LJIIIZ = failure;
        this.LJIIJ = function0;
    }
}
