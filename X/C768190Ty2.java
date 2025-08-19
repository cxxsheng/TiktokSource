package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniEraseConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ty2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768190Ty2 implements InterfaceC768300TyD {
    public final /* synthetic */ InfiniEraseConfig LIZ;

    public C768190Ty2(InfiniEraseConfig infiniEraseConfig) {
        this.LIZ = infiniEraseConfig;
    }

    @Override // X.InterfaceC768300TyD
    public final void onFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1186a6, C2268221DjV.LIZIZ());
    }

    @Override // X.InterfaceC768300TyD
    public final void LIZ(C1375930lng sourceInfo) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        if (!this.LIZ.LJI().isDestroyed() && !this.LIZ.LJI().isFinishing()) {
            InfiniEraseConfig infiniEraseConfig = this.LIZ;
            InterfaceC761990To2 interfaceC761990To2 = (InterfaceC761990To2) infiniEraseConfig.o.getValue(infiniEraseConfig, InfiniEraseConfig.E[0]);
            if (interfaceC761990To2 != null) {
                interfaceC761990To2.LJJLIIIJ();
            }
        }
    }
}
