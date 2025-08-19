package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGZ, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LGZ implements InterfaceC544500LGz {
    @Override // X.InterfaceC544500LGz
    public void LIZ(C0LFF shareData, String stageName) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
    }

    @Override // X.InterfaceC544500LGz
    public void LIZIZ(OpenShareResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC544500LGz
    public void LIZJ(ShareDataWrapService wrapService) {
        Intrinsics.checkNotNullParameter(wrapService, "wrapService");
    }

    @Override // X.InterfaceC544500LGz
    public void LIZLLL(C0LFF shareData, String stageName, StageType type) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC544500LGz
    public void LJ(Activity activity, OpenShareResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC544500LGz
    public void LJFF(OpenShareResult shareResult) {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
    }

    @Override // X.InterfaceC544500LGz
    public void LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
    }

    @Override // X.InterfaceC544500LGz
    public void LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
    }

    @Override // X.InterfaceC544500LGz
    public void LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
    }

    @Override // X.InterfaceC544500LGz
    public void LJIIIZ(C0LFF shareData, boolean z, String msg) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
