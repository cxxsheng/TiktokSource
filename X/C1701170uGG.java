package X;

import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701170uGG implements InterfaceC20053613Rr {
    public InterfaceC1701570uGu a;
    public boolean b = true;

    @Override // X.InterfaceC20053613Rr
    public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
        C1024360ced.LIZIZ(this, i, jSONObject);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
        C1024360ced.LIZJ(this, str, i, i2, str2);
    }

    public final void LIZ(InterfaceC1701570uGu observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a = null;
        this.b = false;
        IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
        if (iVideoPreloadManagerLIZ != null) {
            iVideoPreloadManagerLIZ.LJFF(this);
        }
    }

    @Override // X.InterfaceC20053613Rr
    public final void onDownloadProgress(String str, long j, long j2) {
        InterfaceC1701570uGu interfaceC1701570uGu;
        if (this.b && (interfaceC1701570uGu = this.a) != null) {
            interfaceC1701570uGu.LJI(str, j2);
        }
    }
}
