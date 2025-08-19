package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.PicResDownManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708270Rja implements InterfaceC708530Rk0 {
    public final InterfaceC708180RjR LIZ;
    public final MvThemeData LIZIZ;
    public final /* synthetic */ PicResDownManager LIZJ;

    @Override // X.InterfaceC708530Rk0
    public final void onFailed() {
        InterfaceC708180RjR interfaceC708180RjR;
        if (!this.LIZJ.LIZJ && (interfaceC708180RjR = this.LIZ) != null) {
            interfaceC708180RjR.LIZ(this.LIZIZ, null, null, false, false);
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ.LIZIZ, null);
    }

    public C708270Rja(PicResDownManager picResDownManager, InterfaceC708180RjR interfaceC708180RjR, MvThemeData mvThemeData) {
        Intrinsics.checkNotNullParameter(mvThemeData, "mvThemeData");
        this.LIZJ = picResDownManager;
        this.LIZ = interfaceC708180RjR;
        this.LIZIZ = mvThemeData;
    }

    @Override // X.InterfaceC708530Rk0
    public final void LIZ(MusicModel musicModel, String musicFile, boolean z) {
        InterfaceC708180RjR interfaceC708180RjR;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        if (!this.LIZJ.LIZJ && (interfaceC708180RjR = this.LIZ) != null) {
            interfaceC708180RjR.LIZ(this.LIZIZ, musicModel, musicFile, z, false);
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ.LIZIZ, null);
    }
}
