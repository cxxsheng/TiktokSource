package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320471Fla implements InterfaceC1710806gB<Object> {
    public final /* synthetic */ SPILoadTask<Object> LIZ;

    @Override // X.C0Q7O
    public final C0Q7O LIZ() {
        this.LIZ.LIZ();
        return this;
    }

    @Override // X.C0Q7O
    public final C0Q7O LIZIZ() {
        this.LIZ.LIZIZ(true);
        return this;
    }

    @Override // X.C0Q7O
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    public final C2320471Fla LJI() {
        this.LIZ.LIZIZ(true);
        return this;
    }

    public C2320471Fla(SPILoadTask<Object> sPILoadTask) {
        this.LIZ = sPILoadTask;
    }

    @Override // X.C0Q7O
    public final C0Q7O LIZLLL(final InterfaceC2320491Flc iPluginLoadFailCallback) {
        Intrinsics.checkNotNullParameter(iPluginLoadFailCallback, "iPluginLoadFailCallback");
        this.LIZ.addOnFail(new PluginLoadFailCallback() { // from class: X.1Flb
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                InterfaceC2320491Flc interfaceC2320491Flc = iPluginLoadFailCallback;
                Intrinsics.checkNotNull(str);
                interfaceC2320491Flc.onFail(str);
            }
        });
        return this;
    }

    public final C2320471Fla LJ(final C04QC iServiceLoadSuccessCallback) {
        Intrinsics.checkNotNullParameter(iServiceLoadSuccessCallback, "iServiceLoadSuccessCallback");
        this.LIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.12b6
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(T t2, String str) {
                C04QC<T> c04qc = iServiceLoadSuccessCallback;
                Intrinsics.checkNotNull(str);
                c04qc.onSuccess(t2, str);
            }
        });
        return this;
    }

    public final void LJFF(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ.justPrepare(track);
    }

    @Override // X.C0Q7O
    public final void requireByUser(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ.requireByUser(track);
    }
}
