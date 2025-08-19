package X;

import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.simplayer.IVideoThumbInfo;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685750trO extends AbstractC1685710trK implements InterfaceC2316108vc {
    @Override // X.InterfaceC2316108vc
    public final void LJFF() {
        LLJILJILJ().getVideoInfoProvider().LJFF();
    }

    @Override // X.InterfaceC2316108vc
    public final C20081113aw LJIJ() {
        C20081113aw tag;
        IVideoThumbInfo iVideoThumbInfoLJIJ = LLJILJILJ().getVideoInfoProvider().LJIJ();
        if (iVideoThumbInfoLJIJ != null) {
            tag = iVideoThumbInfoLJIJ.getTag();
        } else {
            tag = null;
        }
        if (!(tag instanceof C20081113aw)) {
            return null;
        }
        return tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685750trO(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.InterfaceC2316108vc
    public final Callable<C1399070mP0> LJ(float f) {
        return LLJILJILJ().getVideoInfoProvider().LJ(f);
    }
}
