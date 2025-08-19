package X;

import Y.AActionS597S0100000_37;
import Y.AOSubscribeS375S0200000_37;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VETimelineParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900580zRt {
    public final Context LIZ;
    public final C1900620zRx LIZIZ;
    public final InterfaceC1900510zRm LIZJ;
    public final C1900570zRs LIZLLL;
    public InterfaceC1900590zRu LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C567980M9h LJIIJ;
    public C0SAV LJIIJJI;
    public C0S1H LJIIL;
    public VETimelineParams LJIILIIL;
    public String LJIILJJIL;
    public final List<VideoSegment> LJIILL;
    public boolean LJIILLIIL;

    public final Observable<String> LIZIZ() {
        C567980M9h c567980M9h = new C567980M9h();
        Observable<String> observableDoOnDispose = Observable.create(new AOSubscribeS375S0200000_37(c567980M9h, this, 1)).doOnDispose(new AActionS597S0100000_37(c567980M9h, 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    public C1900580zRt(Context context, C1900620zRx synthesisSettings) {
        C1900820zSH musicService = C1900820zSH.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(synthesisSettings, "synthesisSettings");
        Intrinsics.checkNotNullParameter(musicService, "musicService");
        this.LIZ = context;
        this.LIZIZ = synthesisSettings;
        this.LIZJ = musicService;
        this.LIZLLL = new C1900570zRs();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 73));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 74));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 76));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 77));
        this.LJIIJ = new C567980M9h();
        this.LJIILL = new ArrayList();
    }

    public final void LIZ(Context context, C706730Rh6 c706730Rh6, boolean z) {
        VEVideoEditor vEVideoEditor;
        if (z) {
            final VideoEditorConfigure videoEditorConfigure = new VideoEditorConfigure();
            vEVideoEditor = new VEVideoEditor(videoEditorConfigure) { // from class: X.0Ry4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(videoEditorConfigure, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
                    Intrinsics.checkNotNullParameter(videoEditorConfigure, "configure");
                }

                @Override // dmt.av.video.editorfactory.VEVideoEditor
                public final int LJJII(Context context2, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    super.LJJII(context2, params, surfaceView, lifecycleOwner);
                    return LJIJI().LJZL(new C717260Ry5(params.getVideoPaths(), VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL));
                }
            };
        } else {
            final VideoEditorConfigure videoEditorConfigure2 = new VideoEditorConfigure();
            vEVideoEditor = new VEVideoEditor(videoEditorConfigure2) { // from class: X.0Ry3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(videoEditorConfigure2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
                    Intrinsics.checkNotNullParameter(videoEditorConfigure2, "configure");
                }

                @Override // dmt.av.video.editorfactory.VEVideoEditor
                public final int LJJII(Context context2, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    super.LJJII(context2, params, surfaceView, lifecycleOwner);
                    return LJIJI().LJZL(new C717080Rxn(params.getVideoPaths()));
                }
            };
        }
        vEVideoEditor.LJJII(context, c706730Rh6, null, null);
        this.LJIIL = vEVideoEditor.LJJ();
    }
}
