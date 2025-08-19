package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9T, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9T extends C0RK1<Unit> {
    public final FragmentActivity LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final String LIZJ;
    public final ShortVideoContext LIZLLL;
    public final Function0<C0R23> LJ;
    public final Function0<InterfaceC690940Qwj> LJFF;
    public final Function0<InterfaceC688630Qt0> LJI;
    public final long LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0R9T(FragmentActivity activity, InterfaceC687550QrG cameraApiComponent, String localPath, ShortVideoContext shortVideoContext, Function0<? extends C0R23> filterModule, Function0<? extends InterfaceC690940Qwj> beautyModule, Function0<? extends InterfaceC688630Qt0> stickerModule, long j, Function1<? super Boolean, Unit> endAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(filterModule, "filterModule");
        Intrinsics.checkNotNullParameter(beautyModule, "beautyModule");
        Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        this.LIZ = activity;
        this.LIZIZ = cameraApiComponent;
        this.LIZJ = localPath;
        this.LIZLLL = shortVideoContext;
        this.LJ = filterModule;
        this.LJFF = beautyModule;
        this.LJI = stickerModule;
        this.LJII = j;
        this.LJIIIIZZ = endAction;
    }
}
