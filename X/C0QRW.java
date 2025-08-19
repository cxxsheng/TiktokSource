package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.widget.FastScrollDispatcher;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRW {
    public final Function0<AvAlbumModel> LIZ;
    public final Function0<Scene> LIZIZ;
    public final Function0<C0QLK> LIZJ;
    public final Function0<InterfaceC672920QKx> LIZLLL;
    public final Function0<Integer> LJ;
    public final Function0<FastScrollDispatcher> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C0QRW(Function0<AvAlbumModel> avAlbumModel, Function0<? extends Scene> hostScene, Function0<? extends C0QLK> chooseAllListener, Function0<? extends InterfaceC672920QKx> videoImageMixedController, Function0<Integer> mediaTypes, Function0<FastScrollDispatcher> fastScrollDispatcher) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(hostScene, "hostScene");
        Intrinsics.checkNotNullParameter(chooseAllListener, "chooseAllListener");
        Intrinsics.checkNotNullParameter(videoImageMixedController, "videoImageMixedController");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        Intrinsics.checkNotNullParameter(fastScrollDispatcher, "fastScrollDispatcher");
        this.LIZ = avAlbumModel;
        this.LIZIZ = hostScene;
        this.LIZJ = chooseAllListener;
        this.LIZLLL = videoImageMixedController;
        this.LJ = mediaTypes;
        this.LJFF = fastScrollDispatcher;
    }
}
