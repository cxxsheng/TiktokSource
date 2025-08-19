package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RX0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RX0 {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ShortVideoContext LIZJ;
    public final boolean LIZLLL;
    public final FaceStickerBean LJ;
    public final List<AVChallenge> LJFF;
    public final BeautyMetadata LJI;
    public final FilterBean LJII;
    public final InterfaceC690940Qwj LJIIIIZZ;
    public final InterfaceC692890Qzs LJIIIZ;
    public final RecordRatioApiComponent LJIIJ;
    public final List<AVChallenge> LJIIJJI;
    public MusicModel LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public List<String> LJIILLIIL;
    public int LJIIZILJ;

    public C0RX0(FragmentActivity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, boolean z, FaceStickerBean faceStickerBean, List list, BeautyMetadata beautyMetadata, FilterBean filterBean, InterfaceC690940Qwj interfaceC690940Qwj, InterfaceC692890Qzs interfaceC692890Qzs, RecordRatioApiComponent recordRatioApiComponent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = z;
        this.LJ = faceStickerBean;
        this.LJFF = list;
        this.LJI = beautyMetadata;
        this.LJII = filterBean;
        this.LJIIIIZZ = interfaceC690940Qwj;
        this.LJIIIZ = interfaceC692890Qzs;
        this.LJIIJ = recordRatioApiComponent;
        this.LJIIJJI = new ArrayList();
        this.LJIIZILJ = 1;
    }
}
