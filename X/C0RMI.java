package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RMI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RMI {
    public final FragmentActivity LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final Function0<InterfaceC692890Qzs> LIZJ;
    public final C0RGR LIZLLL;
    public final Function0<InterfaceC688630Qt0> LJ;
    public final ShortVideoContext LJFF;
    public final ObjectContainer LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final C0RMJ LIZ() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Object objLJII = this.LJI.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) ((InterfaceC419010GOi) objLJII).B41(InterfaceC730710Seg.class);
        if (interfaceC730710Seg == null || (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) == null) {
            return null;
        }
        return interfaceC737140Sp3Hf0.getMusicStickerApi();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult r19) {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RMI.LIZIZ(com.ss.android.ugc.aweme.music.model.AVChooseMusicResult):void");
    }

    public C0RMI(FragmentActivity activity, InterfaceC690560Qw7 cameraApi, Function0 recordControlApi, StoryBaseRecordChooseMusicComponent chooseMusicApi, Function0 stickerRootApi, ShortVideoContext shortVideoContext, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(chooseMusicApi, "chooseMusicApi");
        Intrinsics.checkNotNullParameter(stickerRootApi, "stickerRootApi");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = cameraApi;
        this.LIZJ = recordControlApi;
        this.LIZLLL = chooseMusicApi;
        this.LJ = stickerRootApi;
        this.LJFF = shortVideoContext;
        this.LJI = diContainer;
    }
}
