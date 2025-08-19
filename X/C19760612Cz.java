package X;

import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi;
import com.bytedance.android.livehostapi.business.depend.xplay.XplayEnvParams;
import com.ss.android.ugc.aweme.live.livehostimpl.xplay.XplayInstanceApiImpl;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19760612Cz implements IXplayApi {
    public static final C19760612Cz LIZ = new C19760612Cz();
    public static XGroundPlayerService LIZIZ;

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi
    public final IXplayInstanceApi createInstance(XplayEnvParams envParams) {
        Intrinsics.checkNotNullParameter(envParams, "envParams");
        XGroundPlayerService xGroundPlayerService = LIZIZ;
        if (xGroundPlayerService != null) {
            return new XplayInstanceApiImpl(envParams, xGroundPlayerService);
        }
        "Xplay API is not initialized".toString();
        throw new IllegalArgumentException("Xplay API is not initialized");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi
    public final void initializeAsync(final IXplayApi.IXplayInitCallback iXplayInitCallback, boolean z) {
        XGroundPlayerDepend xGroundPlayerDependLJ = XGroundPlayerDependImpl.LJ();
        if (xGroundPlayerDependLJ.isPluginInstalled()) {
            if (LIZIZ == null) {
                LIZIZ = XGroundPlayerService.Companion.getValidInstance();
            }
            if (iXplayInitCallback != null) {
                iXplayInitCallback.onSuccess();
                return;
            }
            return;
        }
        xGroundPlayerDependLJ.LIZ(z, new InterfaceC789150Uqk(iXplayInitCallback) { // from class: X.12D0
            public final IXplayApi.IXplayInitCallback LIZ;

            @Override // X.InterfaceC789150Uqk
            @Deprecated(message = "Deprecated in Java")
            public final void onFailed(String str, boolean z2) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                C789140Uqj.LIZ(this, str, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                C789140Uqj.LIZIZ(this, str, z2);
            }

            {
                this.LIZ = iXplayInitCallback;
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z2) {
                C19760612Cz.LIZIZ = XGroundPlayerService.Companion.getValidInstance();
                IXplayApi.IXplayInitCallback iXplayInitCallback2 = this.LIZ;
                if (iXplayInitCallback2 != null) {
                    iXplayInitCallback2.onSuccess();
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z2, int i) {
                IXplayApi.IXplayInitCallback iXplayInitCallback2 = this.LIZ;
                if (iXplayInitCallback2 != null) {
                    iXplayInitCallback2.onFailure(i);
                }
            }
        });
    }
}
