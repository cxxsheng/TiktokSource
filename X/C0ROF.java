package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.common.base.Supplier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROF {
    public final FragmentActivity LIZ;
    public final ObjectContainer LIZIZ;
    public final InterfaceC700130RRo LIZJ;
    public final String LIZLLL;
    public final C0GX3 LJ;
    public final Supplier<InterfaceC699540RPh> LJFF;
    public final C1FDK LJI;
    public final C1FDD LJII;
    public final C1FD7 LJIIIIZZ;
    public final C1FD9 LJIIIZ;
    public final C1FDA LJIIJ;
    public final C1FDG LJIIJJI;

    public C0ROF(AppCompatActivity activity, ObjectContainer diContainer, InterfaceC700130RRo interfaceC700130RRo, String str, InterfaceC688550Qss interfaceC688550Qss, C699300ROj bgvProcessorSupplier, C0RGW uploadPicStickerListener, C0RPV mobHelper, C678080Qbz mediaLoader, C0RL8 choosePhotoPackager, C0RL7 cutVideoPackager, C0RL4 c0rl4) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bgvProcessorSupplier, "bgvProcessorSupplier");
        Intrinsics.checkNotNullParameter(uploadPicStickerListener, "uploadPicStickerListener");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(mediaLoader, "mediaLoader");
        Intrinsics.checkNotNullParameter(choosePhotoPackager, "choosePhotoPackager");
        Intrinsics.checkNotNullParameter(cutVideoPackager, "cutVideoPackager");
        this.LIZ = activity;
        this.LIZIZ = diContainer;
        this.LIZJ = interfaceC700130RRo;
        this.LIZLLL = str;
        this.LJ = interfaceC688550Qss;
        this.LJFF = bgvProcessorSupplier;
        this.LJI = uploadPicStickerListener;
        this.LJII = mobHelper;
        this.LJIIIIZZ = mediaLoader;
        this.LJIIIZ = choosePhotoPackager;
        this.LJIIJ = cutVideoPackager;
        this.LJIIJJI = c0rl4;
    }
}
