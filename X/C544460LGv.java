package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544460LGv implements InterfaceC544500LGz {
    public final List<InterfaceC544500LGz> LIZ = new ArrayList();

    @Override // X.InterfaceC544500LGz
    public final void LIZIZ(OpenShareResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC544500LGz) it.next()).LIZIZ(result);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LIZJ(ShareDataWrapService wrapService) {
        Intrinsics.checkNotNullParameter(wrapService, "wrapService");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(wrapService);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJFF(OpenShareResult shareResult) {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC544500LGz) it.next()).LJFF(shareResult);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(shareData);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(shareData);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(shareData);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJ(Activity activity, OpenShareResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(activity, result);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LIZ(C0LFF shareData, String stageName) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC544500LGz) it.next()).LIZ(shareData, stageName);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LIZLLL(C0LFF shareData, String stageName, StageType type) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC544500LGz) it.next()).LIZLLL(shareData, stageName, type);
        }
    }

    @Override // X.InterfaceC544500LGz
    public final void LJIIIZ(C0LFF shareData, boolean z, String msg) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Iterator<InterfaceC544500LGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(shareData, z, msg);
        }
    }
}
